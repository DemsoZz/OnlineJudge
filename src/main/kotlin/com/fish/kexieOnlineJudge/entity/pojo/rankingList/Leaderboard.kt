package com.fish.kexieOnlineJudge.entity.pojo.rankingList

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import com.fish.kexieOnlineJudge.entity.dto.rankingList.LeaderboardDTO
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardVO
import com.mybatisflex.annotation.Id
import com.mybatisflex.annotation.KeyType
import com.mybatisflex.annotation.Table
import java.io.Serializable
import java.time.LocalDate
import java.time.LocalDateTime

@Table(value = "oj_leaderboard")
open class Leaderboard: Serializable {
    @Id(keyType = KeyType.Auto)
    val leaderboardId: Long? = null
    var userId: Long? = null
    var periodType: String? = null
    var periodDate: LocalDate? = null
    var totalSubmissions: Int = 0
    var acSubmissions: Int = 0
    var acceptanceRate: Double = 0.0
    var ranking:Int? = null


    fun toDTO(): LeaderboardDTO {
        return LeaderboardDTO(
            leaderboardId = this.leaderboardId,
            userId = this.userId,
            periodType = this.periodType,
            periodDate = this.periodDate,
            totalSubmissions = this.totalSubmissions,
            acSubmissions = this.acSubmissions,
            acceptanceRate = this.acceptanceRate,
            ranking = this.ranking
        )
    }

    fun toVO(): LeaderboardVO {
        return LeaderboardVO(
            userId = this.userId,
            acSubmissions = this.acSubmissions,
            acceptanceRate = if (this.totalSubmissions > 0) {
                (this.acSubmissions.toDouble() / this.totalSubmissions * 100)
            } else {
                0.0
            },
            ranking = this.ranking
        )
    }

}
