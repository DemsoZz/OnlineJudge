package com.fish.kexieOnlineJudge.entity.pojo.rankingList

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.mybatisflex.annotation.Id
import com.mybatisflex.annotation.KeyType
import com.mybatisflex.annotation.Table
import java.io.Serializable
import java.time.LocalDateTime

@Table(value = "oj_submission")
open class Submission: Serializable {
    @Id(keyType = KeyType.Auto)
    val submissionId: Long? = null
    val userId: Long? = null
    val topicId: Long? = null
    val code: String? = null
    val language: String? = null
    val result: String? = null
    val executionTime: Int? = null
    val memoryUsage: Int? = null
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val submitTime: LocalDateTime? = null
}