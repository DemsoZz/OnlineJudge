package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.message.Message
import com.fish.kexieOnlineJudge.entity.vo.Announcement
import com.fish.kexieOnlineJudge.entity.vo.Notification
import com.fish.kexieOnlineJudge.entity.vo.TopicReview
import com.fish.kexieOnlineJudge.service.message.MessageAccountService
import com.fish.kexieOnlineJudge.service.message.MessageService
import com.mybatisflex.core.paginate.Page
import org.springframework.web.bind.annotation.*

@RestController
class MessageController(val messageService: MessageService,val messageAccountService: MessageAccountService) {

    // 获取公告，所有人可见
    @GetMapping("/message/announcement")
    fun getAnnouncement(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "20") pageSize: Int
    ): Result<Page<Announcement>> = messageService.getAnnouncement(pageNo, pageSize)

    // 全部已读
    @PutMapping("/user/message/allRead")
    fun allRead():Result<*> = messageAccountService.allRead()

    // 获取个人的信息
    @GetMapping("/user/message/notification")
    fun getNotification(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "20") pageSize: Int
    ): Result<Page<Notification>> = messageService.getNotification(pageNo, pageSize)

    //管理员审核题目
    @GetMapping("/admin/message/notification")
    fun getAdminNotification(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "20") pageSize: Int
    ):Result<Page<TopicReview>> = messageService.getAdminNotification(pageNo, pageSize)

    // 获取个人没有读的通知条数
    @GetMapping("/user/message/notificationNumber")
    fun getNotificationNumber(): Result<Int> = messageService.getNotificationNumber()
    // 获取个人没有读的系统信息通知条数
    @GetMapping("/user/system/message/notificationNumber")
    fun getSystemNotificationNumber(): Result<Int> = messageService.getSystemNotificationNumber()

    // 管理员发送信息(管理员用来提醒普通用户，以及发送公告)
    @PostMapping("/send/message")
    fun addMessage(@RequestBody message: Message): Result<*> = messageService.addMessage(message)



    // 用户读信息
    @PutMapping("/user/message/{messageId}")
    fun changeMessageStatus(@PathVariable messageId: String): Result<*> = messageService.changeMessageStatus(messageId)

    // 读公告(一次性读完)
    @PutMapping("/user/systemMessage")
    fun duSystemMessage(): Result<*> = messageAccountService.duSystemMessage()

}