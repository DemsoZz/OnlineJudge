package com.fish.kexieOnlineJudge.entity.pojo.message

import com.mybatisflex.annotation.Id
import com.mybatisflex.annotation.Table
import java.io.Serializable

@Table(value = "oj_message_account")
open class MessageAccount:Serializable {
    @Id
    var messageId: Long? = null
    @Id
    var userId: Long? = null
    var allRead: String? =null
}