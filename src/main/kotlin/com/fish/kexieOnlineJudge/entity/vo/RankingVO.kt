package com.fish.kexieOnlineJudge.entity.vo

import java.io.Serializable

data class RankingVO (
    val userId: String,
    val rankingId: String,
    val userName: String,
    val avatar: String,
    val totalSubmission: Int,
    val acCounts:Int,
    val acceptanceRate : Double,
): Serializable