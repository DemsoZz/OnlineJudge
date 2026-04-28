package com.fish.kexieOnlineJudge.security

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.security.core.GrantedAuthority

// 赋予用户的权限
// GrantedAuthority里边存放的就是Authority 权限对象
data class SystemAuthority @JsonCreator constructor(
    @param:JsonProperty("authority") val role: String
) : GrantedAuthority {
    override fun getAuthority(): String {
        return role
    }
}
