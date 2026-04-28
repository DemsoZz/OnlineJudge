package com.fish.kexieOnlineJudge.entity.vo

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import java.io.Serializable
import java.time.LocalDateTime

class FirstCommentVO: Serializable {
    val commentId: Long? = null
    val solutionId: Long? =null
    val commentContent: String? = null
    val filePath: String? =null
    var secondNumber: Int? = null
    var upId:Long? = null
    val parentId: Long? = null

    var likeNumber: Int? = null
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val createTime: LocalDateTime? = null
    val accountInfo: AccountVO? = null
}