package com.fish.kexieOnlineJudge.service.message.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.message.Message
import com.fish.kexieOnlineJudge.entity.pojo.message.MessageAccount
import com.fish.kexieOnlineJudge.entity.pojo.message.table.MessageAccountTableDef.MESSAGE_ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.message.table.MessageTableDef.MESSAGE
import com.fish.kexieOnlineJudge.entity.vo.Announcement
import com.fish.kexieOnlineJudge.entity.vo.Notification
import com.fish.kexieOnlineJudge.entity.vo.TopicReview
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.message.MessageMapper
import com.fish.kexieOnlineJudge.mapper.topic.TopicMapper
import com.fish.kexieOnlineJudge.service.message.MessageService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class MessageServiceImpl: ServiceImpl<MessageMapper, Message>(), MessageService {

    @Autowired
    private lateinit var topicMapper: TopicMapper

    override fun addMessage(message: Message): Result<*> {
        // isLogical用来判断id是否合理
        if (isLogical(message)) {
            val i = mapper.addMessage(message)
            if (i > 0)
                return success<Any>()
        }
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


    /**
     * typeId为1或2或3时有效
     *
     * 其他则为无效情况
     */
    private fun isLogical(message: Message): Boolean{
        val typeId = message.typeId?.toInt()
        when (typeId) {
            1, 2, 3 -> return true
            else -> throw ServiceException(ServiceExceptionEnum.SELECT_NOT_IN)
        }
    }
    /**
     * 公告
     */
    override fun getAnnouncement(pageNo: Int, pageSize: Int): Result<Page<Announcement>> {
        val wrapper = QueryWrapper.create()
            .select(MESSAGE.TITLE, MESSAGE.CONTENT, MESSAGE.SEND_TIME).from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(1))
            .orderBy(MESSAGE.SEND_TIME.desc())

        val messageVOPage = mapper.paginateAs(Page(pageNo, pageSize), wrapper, Announcement::class.java)
        return success(messageVOPage)
    }
    /**
     * 个人通知
     */
    override fun getNotification(pageNo: Int, pageSize: Int): Result<Page<Notification>> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(MESSAGE.MESSAGE_ID, MESSAGE.TITLE, MESSAGE.CONTENT, MESSAGE.SEND_TIME, MESSAGE.IS_READ).from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(2))
            .and(MESSAGE.SEND_TO_USER_ID.eq(id))
            .orderBy(MESSAGE.SEND_TIME.desc())
        val messageVOPage = mapper.paginateAs(Page(pageNo, pageSize), wrapper, Notification::class.java)
        return success(messageVOPage)
    }

    //管理员审核题目信息
    override fun getAdminNotification(pageNo: Int, pageSize: Int): Result<Page<TopicReview>> {
        val wrapper = QueryWrapper.create()
            .select(MESSAGE.MESSAGE_ID, MESSAGE.TITLE, MESSAGE.CONTENT, MESSAGE.SEND_TIME,MESSAGE.IS_READ,MESSAGE.SEND_TO_USER_ID,MESSAGE.SEND_TO_USER_ID).from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(3))
            .orderBy(MESSAGE.SEND_TIME.desc())
        val messageVOPage = mapper.paginateAs(Page(pageNo, pageSize), wrapper, TopicReview::class.java)

        for(record in messageVOPage.records){
            record.topic = topicMapper.getTopicById(record.content)
            record.examples = topicMapper.getExamplesById(record.content)
        }

        return success(messageVOPage)
    }

    override fun addAdminMessage(topicId: Long): Int {
        val message = Message().apply {
            typeId = 3
            title = "题目待审核"
            content = topicId.toString()
            sendTime = LocalDateTime.now()
            sendToUserId = null
        }
        val i = mapper.addMessage(message)

        if(i > 0) return i

        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    /**
     * 个人通知条数
     */
    override fun getNotificationNumber(): Result<Int> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select().from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(2))
            .and(MESSAGE.SEND_TO_USER_ID.eq(id))
            .and(MESSAGE.IS_READ.eq(false))
        val number = mapper.selectCountByQuery(wrapper)
        return success(number.toInt())
    }
    // 未读系统通知条数
    override fun getSystemNotificationNumber(): Result<Int> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select().from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(1))
            .and(MESSAGE.IS_READ.eq(false))
        // 总共的公告数目
        val number = mapper.selectCountByQuery(wrapper)
        println("总共的公告数目"+number)
        val wrappero =QueryWrapper.create()
            .select().from(MESSAGE_ACCOUNT)
            .where(MESSAGE_ACCOUNT.USER_ID.eq(id))
        val numbert = mapper.selectCountByQuery(wrappero)
        println("读完的公告数目"+numbert)
        val wrappers =QueryWrapper.create()
            .select().from(MESSAGE_ACCOUNT)
            .where(MESSAGE_ACCOUNT.ALL_READ.eq(1))
            .and(MESSAGE_ACCOUNT.USER_ID.eq(id))
        val numbers = mapper.selectCountByQuery(wrappers)
        // 个人公告
        val wrapperf = QueryWrapper.create()
            .select()
            .from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(2))
            .and(MESSAGE.IS_READ.eq(false))
            .and(MESSAGE.SEND_TO_USER_ID.eq(id))
        val numberf = mapper.selectCountByQuery(wrapperf)
        var unread = number-numbert+numberf

        if (numbers != 0.toLong()){
            unread=0
        }else{
            unread=unread
        }

        return success(unread.toInt())

    }



    /**
     * 通知设置已读
     */
    override fun changeMessageStatus(messageId: String): Result<*> {
        val update = UpdateChain.of(Message::class.java)
            .set(Message::isRead.column, true)
            .where(Message::messageId.eq(messageId))
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


}