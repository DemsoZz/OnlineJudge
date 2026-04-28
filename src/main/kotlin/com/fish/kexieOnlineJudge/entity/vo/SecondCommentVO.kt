package com.fish.kexieOnlineJudge.entity.vo

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import java.io.Serializable
import java.time.LocalDateTime

class SecondCommentVO: Serializable {
    val commentId: Long? = null
    // 被评论人的信息
    var fuId:String? = null
    var fuName:String?=null
    val commentContent: String? = null
    val filePath: String? =null

    val parentId: Long? = null
    var likeNumber: Int? = null
    var upId:Long? = null
    @JsonSerialize(using = LocalDateTimeSerializer::class)
    @JsonDeserialize(using = LocalDateTimeDeserializer::class)
    val createTime: LocalDateTime? = null
    val accountInfo: AccountVO? = null
    public fun fuzhi(account: AccountVO){
        this.fuId = account.userId
        this.fuName = account.nickname
    }
}