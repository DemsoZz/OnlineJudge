package com.fish.kexieOnlineJudge.entity.vo

import java.io.Serializable

class TopicStatsVO: Serializable {
    var topicId:Long?=null
    var examId:Long?=null
    var acSubmissions: Int?=null
    var totalSubmissions: Int?=null
}