package com.fish.kexieOnlineJudge.entity.pojo.topic

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.mybatisflex.annotation.Id
import com.mybatisflex.annotation.KeyType
import com.mybatisflex.annotation.Table
import java.io.Serializable
import java.time.LocalDateTime

/**
 * 实体类。
 *
 * @author fish
 * @since 2023-11-14
 */
@Table(value = "oj_like")
open class Like(): Serializable {
    @Id(keyType = KeyType.Auto)
    val likeId: Long? = null
    /**
     * 题解id
     */
    var solutionId: Long? = null
    /**
     * 评论id
     */
    var commentId: Long? = null
    /**
     * 点赞的用户
     */
    var userId: String? = null

    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val createTime: LocalDateTime? = null
    val enable: Boolean = true
    var isRead: Boolean = false

    constructor(solutionId: Long?, commentId: Long?, userId: String): this() {
        this.solutionId = solutionId
        this.commentId = commentId
        this.userId = userId
    }
}
