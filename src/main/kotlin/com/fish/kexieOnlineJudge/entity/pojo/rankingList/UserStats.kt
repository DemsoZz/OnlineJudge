package com.fish.kexieOnlineJudge.entity.pojo.rankingList

data class UserStats(
    val userId: Long,
    val totalSubmissions: Int,
    val acSubmissions: Int,
    var acceptanceRate: Double = 0.0

){
    constructor(
        userId: Long,
        totalSubmissions: Int,
        acSubmissions: Int
    ) : this(userId, totalSubmissions, acSubmissions, 0.0)
}