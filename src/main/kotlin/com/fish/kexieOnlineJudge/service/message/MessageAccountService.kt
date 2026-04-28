package com.fish.kexieOnlineJudge.service.message

import com.fish.kexieOnlineJudge.entity.pojo.message.MessageAccount
import com.mybatisflex.core.service.IService
import com.fish.kexieOnlineJudge.common.Result

interface MessageAccountService: IService<MessageAccount> {
    fun duSystemMessage(): Result<*>
    fun allRead(): Result<*>
}