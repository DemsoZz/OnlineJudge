package com.fish.kexieOnlineJudge.entity.pojo.course

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.mybatisflex.annotation.Id
import com.mybatisflex.annotation.KeyType
import com.mybatisflex.annotation.Table
import java.io.Serializable
import java.time.LocalDateTime

@Table(value = "oj_course")
open class Course: Serializable {
    @Id(keyType = KeyType.Auto)
    val courseId: Long? = null
    val creatorId: Long? = null
    val courseName: String? = null
}