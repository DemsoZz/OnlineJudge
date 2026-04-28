package com.fish.kexieOnlineJudge.service.rankingList

import com.fish.kexieOnlineJudge.entity.vo.LeaderboardStatsVO
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardVO
import com.fish.kexieOnlineJudge.entity.vo.UserRankVO
import com.mybatisflex.core.paginate.Page
import java.time.LocalDate
import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Leaderboard

interface LeaderboardService {
    fun getWeeklyLeaderboard(pageNo: Int, pageSize: Int,orderBy: String): Result<Page<LeaderboardVO>>
    fun getMonthlyLeaderboard(pageNo: Int, pageSize: Int,orderBy: String): Result<Page<LeaderboardVO>>
    fun getUserRank(periodType: String): Result<Leaderboard>
    fun refreshLeaderboard(periodType: String): Result<*>
    fun getLeaderboardStats(): Result<LeaderboardStatsVO>

}