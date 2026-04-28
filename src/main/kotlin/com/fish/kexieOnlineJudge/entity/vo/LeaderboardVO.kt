package com.fish.kexieOnlineJudge.entity.vo

import com.fish.kexieOnlineJudge.entity.pojo.account.Account

class LeaderboardVO (
    var ranking: Int? = null,
    var userId: Long? = null,
    var totalSubmissions: Int = 0,
    var acSubmissions: Int = 0,
    var acceptanceRate: Double = 0.0,
    var userInfo: Account? = null
)