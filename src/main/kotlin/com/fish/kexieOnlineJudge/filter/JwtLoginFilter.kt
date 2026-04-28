package com.fish.kexieOnlineJudge.filter

import com.fasterxml.jackson.databind.ObjectMapper
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.security.LoginAccount
import com.fish.kexieOnlineJudge.utils.RedisUtil
import com.fish.kexieOnlineJudge.utils.ResultUtil.failure
import io.jsonwebtoken.JwtException
import jakarta.servlet.FilterChain
import jakarta.servlet.ServletException
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.util.StringUtils
import org.springframework.web.filter.OncePerRequestFilter
import java.io.IOException
import kotlin.math.log


// 认证过滤器
@Component
class JwtLoginFilter(
    val jwtUtil: com.fish.kexieOnlineJudge.utils.JwtUtil,
    val redisUtil: RedisUtil
) : OncePerRequestFilter() {
    @Value("\${jwt.header}")
    val header: String? = null
    @Throws(ServletException::class, IOException::class)
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val token = request.getHeader(header)
        // toke为空
        if (!StringUtils.hasLength(token)) {
            //放行
            filterChain.doFilter(request, response)
            return
        }
        val redisKey = try {

            jwtUtil.getRedisKey(token)
        } catch (exception: JwtException) {
            failure(response, ServiceExceptionEnum.TOKEN_ERROR)
            return
        }
        val json = try {
            // 将 Redis 中获取的值转换为 JSON 字符串
            mapper.writeValueAsString(redisUtil.get(redisKey))
        } catch (exception :NullPointerException) {
            failure(response, ServiceExceptionEnum.UN_LOGIN)
            return
        }
        val account = mapper.readValue(json, LoginAccount::class.java)
        account?.let {
            // 创建认证令牌
            //封装Authentication对象存入SecurityContextHolder
            val authenticationToken =
                UsernamePasswordAuthenticationToken(account, account.account.userId, account.authorities)
            // 将经过认证的用户信息设置到当前的安全上下文
            SecurityContextHolder.getContext().authentication = authenticationToken
            filterChain.doFilter(request, response)
            return
        }
        failure(response, ServiceExceptionEnum.UN_LOGIN)
        return

    }
    companion object {
        private val mapper = ObjectMapper()
    }
}
