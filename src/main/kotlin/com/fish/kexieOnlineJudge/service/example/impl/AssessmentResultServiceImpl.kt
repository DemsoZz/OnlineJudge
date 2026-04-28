package com.fish.kexieOnlineJudge.service.example.impl

import com.fish.kexieOnlineJudge.entity.pojo.example.AssessmentResult
import com.fish.kexieOnlineJudge.mapper.example.AssessmentResultMapper
import com.fish.kexieOnlineJudge.service.example.AssessmentResultService
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AssessmentResultServiceImpl: ServiceImpl<AssessmentResultMapper, AssessmentResult>(), AssessmentResultService {
    @Transactional
//    Assessment 评估
    override fun addAssessmentResult(assessmentResult: AssessmentResult): Boolean {
        val i = mapper.insert(assessmentResult)
        return i > 0
    }

    /**
     * 通过存在数据库表中hash字段来查找测评结果
     *
     * 使用的是SHA1算法，直接用 = 判断
     * SHA-1（Secure Hash Algorithm 1）是一种哈希算法，用于将任意长度的数据映射为一个固定长度（160 位）的哈希值
     * 若存在hash值相同的代码，则返回测评的结果
     *
     */
    override fun matchHashByTopicId(topicId: Long, hash: String): AssessmentResult? {
        val hashList = mapper.getHashList(topicId)
        hashList.forEach {
            if (it.hash == hash)
                return it
        }
        return null
    }
}