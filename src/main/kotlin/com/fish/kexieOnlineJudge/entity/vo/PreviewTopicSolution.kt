package com.fish.kexieOnlineJudge.entity.vo

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import java.io.Serializable
import java.time.LocalDateTime

class PreviewTopicSolution: Serializable {
    val userId:Long? = null
    val solutionId: Long? = null
    val avatar: String? =null
    val nickname: String? = null

    val title: String? = null
    val solutionContent: String? = null
    val pined: Boolean? = null
    var likeNumber: Int? = null
    var commentNumber: Int? = null
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val createTime: LocalDateTime? = null
    var isLiked: Boolean = true
}