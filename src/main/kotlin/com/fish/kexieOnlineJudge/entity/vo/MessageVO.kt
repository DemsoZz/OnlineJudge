package com.fish.kexieOnlineJudge.entity.vo

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.fish.kexieOnlineJudge.entity.pojo.example.Example
import com.fish.kexieOnlineJudge.entity.pojo.topic.Topic
import java.io.Serializable
import java.time.LocalDateTime

data class Announcement(
    val title: String,
    val content: String,
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val sendTime: LocalDateTime,
): Serializable

data class Notification(
    val messageId: String,
    val title: String,
    val content: String,
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val sendTime: LocalDateTime,
    val isRead: Boolean
): Serializable

data class TopicReview(
    val messageId: String,
    val title: String,
    val content: String,
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val sendTime: LocalDateTime,
    val isRead: Boolean,
    var topic: Topic?,
    var examples:List<Example>?
): Serializable

