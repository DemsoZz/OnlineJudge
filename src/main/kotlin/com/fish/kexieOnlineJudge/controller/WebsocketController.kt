package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.message.Message
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import org.springframework.messaging.handler.annotation.MessageMapping
import org.springframework.messaging.handler.annotation.SendTo
import org.springframework.messaging.simp.annotation.SendToUser
import org.springframework.stereotype.Controller
import java.security.Principal

@Controller
class WebsocketController{
    @MessageMapping("/chat") //处理发送到/app/chat的消息
    @SendTo("/topic/message") //广播消息
    fun handleChatMessage(message: Message): Result<*> {

        return success<Any>(
            mapOf(
                "sender" to message.userId,
                "title" to message.title,
                "content" to message.content,
                "timestamp" to message.sendTime,
                "type" to "broadcast"
            )
        )
    }

    @MessageMapping("/notify")
    @SendToUser("/queue/notifications") // 发送给特定用户
    fun handleNotification(message: Message, principal: Principal): Result<Any> {

        return success(
            mapOf(
                "sender" to message.userId,
                "title" to message.title,
                "content" to message.content,
                "timestamp" to message.sendTime,
                "type" to "notification"
            )
        )
    }

    @MessageMapping("/join")
    @SendTo("/topic/users")
    fun handleUserJoin(message: Message): Result<Any> {
        return success(
            mapOf(
                "sender" to "System",
                "content" to "user${message.userId} joined the chat",
                "timestamp" to System.currentTimeMillis(),
                "type" to "system",
                "user" to message.userId
            )
        )

    }
}