package com.fish.kexieOnlineJudge.entity.vo

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import java.io.Serializable
import java.time.LocalDateTime
data class LikeVO(
    var nickname: String? = null,
    var avatar: String? = null,
    var userId:Long? =null,
    var solutionId: Long? = null,
    var commentId: Long? = null,
    var title:String?=null,
    var commentContent:String?=null,
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val createTime: LocalDateTime? = null
)