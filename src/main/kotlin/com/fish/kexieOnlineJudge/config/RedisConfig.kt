package com.fish.kexieOnlineJudge.config

import com.fish.kexieOnlineJudge.utils.JsonUtil
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.data.redis.RedisProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.redis.cache.RedisCacheConfiguration
import org.springframework.data.redis.cache.RedisCacheManager
import org.springframework.data.redis.connection.RedisPassword
import org.springframework.data.redis.connection.RedisStandaloneConfiguration
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer
import org.springframework.data.redis.serializer.RedisSerializationContext
import org.springframework.data.redis.serializer.StringRedisSerializer
import java.time.Duration

@Configuration
class RedisConfig {

    // 注入 Spring Boot 自动绑定的 Redis 配置（读取 application.yml 或环境变量）
    @Autowired
    private lateinit var redisProperties: RedisProperties

    @Bean
    fun redisTemplate(factory: LettuceConnectionFactory): RedisTemplate<String, Any> {
        val template = RedisTemplate<String, Any>()
        val jsonRedisSerializer = Jackson2JsonRedisSerializer(JsonUtil.mapper, Any::class.java)
        val stringRedisSerializer = StringRedisSerializer()
        template.connectionFactory = factory
        template.keySerializer = stringRedisSerializer
        template.valueSerializer = jsonRedisSerializer
        template.hashKeySerializer = stringRedisSerializer
        template.hashValueSerializer = jsonRedisSerializer
        template.afterPropertiesSet()
        return template
    }

    @Bean
    fun redisConnectionFactory(): LettuceConnectionFactory {
        // 1. 创建 Redis 独立配置，从 redisProperties 读取主机、端口、密码
        val standaloneConfig = RedisStandaloneConfiguration()
        standaloneConfig.hostName = redisProperties.host // 自动获取 spring.data.redis.host=redis
        standaloneConfig.port = redisProperties.port     // 自动获取 spring.data.redis.port=6379
        // 2. 设置密码（若配置了密码，redisProperties.password 会自动获取）
        redisProperties.password?.let {
            standaloneConfig.password = RedisPassword.of(it)
        }
        // 3. 基于配置创建连接工厂
        return LettuceConnectionFactory(standaloneConfig)
    }

    @Bean
    fun leaderboardCacheManager(): RedisCacheManager {
        val config = RedisCacheConfiguration.defaultCacheConfig()
            .entryTtl(Duration.ofHours(1))
            .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(StringRedisSerializer()))
            .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(
                GenericJackson2JsonRedisSerializer()
            ))

        // 注意：这里也要用上面配置好的 redisConnectionFactory()，而非默认实例
        return RedisCacheManager.builder(redisConnectionFactory())
            .cacheDefaults(config)
            .build()
    }
}