package com.fish.kexieOnlineJudge.service.message.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.message.Message
import com.fish.kexieOnlineJudge.entity.pojo.message.MessageAccount
import com.fish.kexieOnlineJudge.entity.pojo.message.table.MessageAccountTableDef.MESSAGE_ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.message.table.MessageTableDef
import com.fish.kexieOnlineJudge.entity.pojo.message.table.MessageTableDef.MESSAGE
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.message.MessageAccountMapper
import com.fish.kexieOnlineJudge.service.message.MessageAccountService
import com.fish.kexieOnlineJudge.utils.ResultUtil
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class MessageAccountServiceImpl :ServiceImpl<MessageAccountMapper,MessageAccount>(),MessageAccountService {
    // 一键读完系统通知
    @Transactional
    override fun duSystemMessage(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(MESSAGE.MESSAGE_ID).from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(1))
            .and(MESSAGE.MESSAGE_ID.notIn(
                QueryWrapper().select(MESSAGE_ACCOUNT.MESSAGE_ID)
                    .from(MESSAGE_ACCOUNT)
                    .where(MESSAGE_ACCOUNT.USER_ID.eq(id))

            ))

        val numbers = mapper.selectListByQuery(wrapper)
        val haha = mapper.selectCountByQuery(wrapper)
        if(haha != 0.toLong()){
            val messageAccounts =ArrayList<MessageAccount>()

            for (i in 0 until numbers.size)
            {
                val messageAccount = MessageAccount()
                messageAccount.userId = id.toLong()
                messageAccount.messageId = numbers[i].messageId
                messageAccount.allRead = 0.toString()
                messageAccounts.add(messageAccount)
            }
            mapper.insertBatch(messageAccounts)
        }

            return ResultUtil.success<Any>()
    }

    // 一键已读(2种类型)
    @Transactional
    override fun allRead(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(MESSAGE.MESSAGE_ID).from(MESSAGE)
            .where(MESSAGE.TYPE_ID.eq(1))
            .and(MESSAGE.MESSAGE_ID.notIn(
                QueryWrapper().select(MESSAGE_ACCOUNT.MESSAGE_ID)
                    .from(MESSAGE_ACCOUNT)
                    .where(MESSAGE_ACCOUNT.USER_ID.eq(id))

            ))

        val numbers = mapper.selectListByQuery(wrapper)
        val haha = mapper.selectCountByQuery(wrapper)
        if(haha != 0.toLong()){
            val messageAccounts =ArrayList<MessageAccount>()

            for (i in 0 until numbers.size)
            {
                val messageAccount = MessageAccount()
                messageAccount.userId = id.toLong()
                messageAccount.messageId = numbers[i].messageId
                messageAccount.allRead = 0.toString()
                messageAccounts.add(messageAccount)
            }
            mapper.insertBatch(messageAccounts)
        }


        val updatet = UpdateChain.of(Message::class.java)
            .set(Message::isRead.column, true)
            .where(Message::sendToUserId.eq(id))
            .update()
        if (updatet)
            return ResultUtil.success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)

    }

}