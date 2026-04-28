package com.fish.kexieOnlineJudge.entity.vo

import java.io.Serializable

class ExamCompletionStatsVO: Serializable {
    var examId: String? = null
    var participateCont: Int? = 0
    var totalTopics: Int? = null //题目数量
    var acAvgCount: Double? = null //平均AC数
    var highestAc: Int? = null //最高分
    var lowestAc: Int? = null //最低分
    var topicDistribution: List<TopicDistributionVO>? = null //每题详细数据
}