package com.fish.kexieOnlineJudge.entity.dto.rankingList

import java.time.LocalDate

class LeaderboardDTO(
    val leaderboardId: Long? = null,
    val userId: Long? = null,
    val periodType: String? = null,
    val periodDate: LocalDate? = null,
    val totalSubmissions: Int = 0,
    val acSubmissions: Int = 0,
    val acceptanceRate: Double = 0.0,
    val ranking:Int? = null
)