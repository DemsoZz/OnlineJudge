package com.fish.kexieOnlineJudge.config

import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.filter.JwtLoginFilter
import com.fish.kexieOnlineJudge.utils.ResultUtil.failure
import jakarta.servlet.http.HttpServletResponse
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer
import org.springframework.security.config.annotation.web.configurers.ExceptionHandlingConfigurer
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

@Configuration
@EnableWebSecurity
class SecurityConfiguration(val jwtLoginFilter: JwtLoginFilter) {

    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration()
        configuration.allowedOriginPatterns = listOf("*") // 或指定具体域名
        configuration.allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS")
        configuration.allowedHeaders = listOf("*")
        configuration.allowCredentials = true
        configuration.exposedHeaders = listOf("Authorization", "Content-Disposition")
        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        return source
    }
    @Bean
    @Throws(Exception::class)
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .cors { it.configurationSource(corsConfigurationSource()) }
            .authorizeHttpRequests { registry ->
             registry.requestMatchers("/login", "/register","/upload").permitAll()
//                     .requestMatchers("/v3/api-docs").permitAll()
                     .requestMatchers("/label/**").permitAll()
                     .requestMatchers("/column/**").permitAll()
                     .requestMatchers("/topic/**").permitAll()
                     .requestMatchers("/message/**").permitAll()
                     .requestMatchers("/topicSolution/**").permitAll()
                     .requestMatchers("/exam/**").permitAll()
                     .requestMatchers("/ws/**").permitAll()
                     .requestMatchers("/topic/**").permitAll()
                     .requestMatchers("/queue/**").permitAll()
                     .requestMatchers("/file/avatar/**","/file/comment/**").permitAll()
                     .requestMatchers("/user/**").hasAnyRole("ROOT", "ADMIN", "USER")
                     .requestMatchers("/admin/**").hasAnyRole("ROOT", "ADMIN")
                     .requestMatchers("/root/**").hasRole("ROOT")
                     .anyRequest().authenticated()

        }
        // 将自定义的 JwtLoginFilter 添加到 Spring Security 过滤器链中，在用户名密码认证之前执行 JWT 认证。
        http.addFilterBefore(jwtLoginFilter, UsernamePasswordAuthenticationFilter::class.java)
        // 禁用 CSRF（跨站请求伪造）保护，因为通常与 JWT 和无状态身份验证不兼容
        http.csrf { obj: CsrfConfigurer<HttpSecurity> -> obj.disable() }
        // 配置异常处理，定义了访问被拒绝和身份验证失败时的处理方式，使用 failure 方法处理异常响应
        http.exceptionHandling { configurer: ExceptionHandlingConfigurer<HttpSecurity?> ->
            configurer.accessDeniedHandler { _, response: HttpServletResponse, _ ->
                failure(response, ServiceExceptionEnum.INSUFFICIENT_PERMISSIONS)
            }
            configurer.authenticationEntryPoint { _, response: HttpServletResponse, _ ->
                failure(response, ServiceExceptionEnum.AUTHENTICATION_FAILURE)
            }
        }
        return http.build()
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }

    @Bean
    @Throws(Exception::class)
    // 用于处理认证请求
    fun authenticationManager(configuration: AuthenticationConfiguration): AuthenticationManager {
        return configuration.authenticationManager
    }
}
