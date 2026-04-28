package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.entity.vo.LeaderboardStatsVO
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardVO
import com.fish.kexieOnlineJudge.entity.vo.UserRankVO
import com.fish.kexieOnlineJudge.service.rankingList.LeaderboardService
import com.mybatisflex.core.paginate.Page
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate
import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Leaderboard

@RestController
class LeaderboardController(
    val leaderboardService: LeaderboardService,
) {

    // 获取周榜
    @GetMapping("/leaderboard/weekly")
    fun getWeeklyLeaderboard(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
        @RequestParam orderBy: String
    ): Result<Page<LeaderboardVO>> = leaderboardService.getWeeklyLeaderboard(pageNo, pageSize, orderBy)

    // 获取月榜
    @GetMapping("/leaderboard/monthly")
    fun getMonthlyLeaderboard(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
        @RequestParam orderBy: String
    ): Result<Page<LeaderboardVO>> = leaderboardService.getMonthlyLeaderboard(pageNo, pageSize,orderBy)


    // 获取用户个人排名
    @GetMapping("/user/rank")
    fun getUserRank(
        @RequestParam periodType: String
    ): Result<Leaderboard> = leaderboardService.getUserRank(periodType)

    // 刷新排行榜
    @PostMapping("/refresh")
    fun refreshLeaderboard(
        @RequestParam periodType: String
    ): Result<*> = leaderboardService.refreshLeaderboard(periodType)

    // 获取排行榜统计
    @GetMapping("/stats")
    fun getLeaderboardStats(): Result<LeaderboardStatsVO> = leaderboardService.getLeaderboardStats()

    @Scheduled(cron = "0 0 0 * * MON") // 每周一00:00:00
    fun refreshWeeklyLeaderboard() {
        try {

            leaderboardService.refreshLeaderboard("weekly")

        } catch (e: Exception) {
            throw e
        }
    }
}