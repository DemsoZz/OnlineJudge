package com.fish.kexieOnlineJudge.service.rankingList.impl

import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Leaderboard
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.UserStats
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.table.LeaderboardTableDef.LEADERBOARD
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardStatsVO
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardVO
import com.fish.kexieOnlineJudge.entity.vo.UserRankVO
import com.fish.kexieOnlineJudge.mapper.account.AccountMapper
import com.fish.kexieOnlineJudge.mapper.ranking.LeaderboardMapper
import com.fish.kexieOnlineJudge.mapper.ranking.SubmissionMapper
import com.fish.kexieOnlineJudge.service.rankingList.LeaderboardService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.spring.service.impl.ServiceImpl
import jakarta.annotation.Resource
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service
import java.time.DayOfWeek
import java.time.Duration
import java.time.LocalDate
import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum

@Service
class LeaderboardServiceImpl : ServiceImpl<LeaderboardMapper, Leaderboard>(), LeaderboardService {

    @Autowired
    private lateinit var accountMapper: AccountMapper

    @Resource
    private lateinit var submissionMapper: SubmissionMapper

    @Resource
    private lateinit var redisTemplate: RedisTemplate<String, Any>

    // 获取周榜
    override fun getWeeklyLeaderboard(pageNo: Int, pageSize: Int,orderBy: String): Result<Page<LeaderboardVO>> {
        val currentDate = LocalDate.now()
        val weekStartDate = currentDate.with(DayOfWeek.MONDAY)

        return getPeriodLeaderboard("weekly", weekStartDate, orderBy, pageNo, pageSize)
    }

    // 获取月榜
    override fun getMonthlyLeaderboard(pageNo: Int, pageSize: Int,orderBy: String): Result<Page<LeaderboardVO>> {
        val currentDate = LocalDate.now()
        val monthStartDate = currentDate.withDayOfMonth(1)

        return getPeriodLeaderboard("monthly", monthStartDate,orderBy, pageNo, pageSize)
    }

    // 获取用户排名
    override fun getUserRank(periodType: String): Result<Leaderboard> {
        val userId = SecurityUtil.getId()
        val currentDate = LocalDate.now()
        var periodDate = currentDate.with(DayOfWeek.MONDAY)
        if(periodType == "monthly") {
            periodDate = currentDate.withDayOfMonth(1)
        }
        val leaderboardById = mapper.selectLeaderboardById(periodType, periodDate,userId)
        if(leaderboardById != null) {
            return success(leaderboardById)
        }
        throw ServiceException(ServiceExceptionEnum.NO_DATA)
    }

    // 刷新排行榜
     override fun refreshLeaderboard(periodType: String): Result<*> {
        val currentDate = LocalDate.now()
        var periodDate = currentDate.with(DayOfWeek.MONDAY)
        var lastPeriodDate = periodDate.minusWeeks(1)
         if(periodType == "monthly") {
             periodDate = currentDate.withDayOfMonth(1)
             lastPeriodDate = periodDate.minusWeeks(1)
         }

        // 清除旧数据
        val deleteWrapper = QueryWrapper.create()
            .where(LEADERBOARD.PERIOD_TYPE.eq(periodType))
            .and(LEADERBOARD.PERIOD_DATE.eq(lastPeriodDate))
        mapper.deleteByQuery(deleteWrapper)

        // 计算新排行榜
        val leaderboardData = calculateLeaderboardData(periodType, periodDate)
        val leaderboardDTOs = leaderboardData.map { it.toDTO() }

        // 批量插入
        if(leaderboardDTOs.isEmpty()) {
            return success("none")
        }
        mapper.batchUpdateLeaderboards(leaderboardDTOs)

        // 清除缓存
        redisTemplate.delete("leaderboard:$periodType:$periodDate")

        return success("success")
    }

    // 获取排行榜统计
    override fun getLeaderboardStats(): Result<LeaderboardStatsVO> {
        val weeklyCount = mapper.selectLeaderboardCount("weekly", LocalDate.now().with(DayOfWeek.MONDAY))
        val monthlyCount = mapper.selectLeaderboardCount("monthly", LocalDate.now().withDayOfMonth(1))

        return success(LeaderboardStatsVO( weeklyCount, monthlyCount))
    }

    private fun getPeriodLeaderboard(
        periodType: String,
        periodDate: LocalDate,
        orderBy: String,
        pageNo: Int,
        pageSize: Int
    ): Result<Page<LeaderboardVO>> {
        val cacheKey = "leaderboard:$periodType:$periodDate:page$pageNo:size$pageSize"
        val cachedData = redisTemplate.opsForValue().get(cacheKey) as? Page<LeaderboardVO>

        if (cachedData != null) {
            return success(cachedData)
        }

        val total = mapper.selectLeaderboardCount(periodType,periodDate)
        val offset = (pageNo - 1) * pageSize.toLong()

        val leaderboards = mapper.selectLeaderboards(offset, pageSize, periodType,periodDate,orderBy)

        val page = Page<LeaderboardVO>(pageNo, pageSize, total)
        page.records = leaderboards

        page.records.forEach { leaderboard ->
            leaderboard.userId?.let { userId ->
                leaderboard.userInfo = accountMapper.getAccount(userId.toString())
            }
        }

        redisTemplate.opsForValue().set(cacheKey, page, Duration.ofMinutes(30))

        return success(page)
    }

    private fun calculateLeaderboardData(periodType: String, periodDate: LocalDate): List<Leaderboard> {
        // 实现排行榜数据计算逻辑
        val userStats = calculateUserStats(periodType, periodDate)

        return userStats.sortedByDescending { it.acSubmissions }
            .mapIndexed { index, stats ->
                Leaderboard().apply {
                    userId = stats.userId
                    this.periodType = periodType
                    this.periodDate = periodDate
                    totalSubmissions = stats.totalSubmissions
                    acSubmissions = stats.acSubmissions
                    acceptanceRate = stats.acceptanceRate
                    ranking = index+1
                }
            }
    }

    private fun calculateUserStats(periodType: String, periodDate: LocalDate): List<UserStats> {
        // 实现用户统计数据计算
        val startTime = when (periodType) {
            "weekly" -> periodDate.atStartOfDay()
            "monthly" -> periodDate.atStartOfDay()
            else -> throw IllegalArgumentException("不支持的周期类型: $periodType")
        }

        val endTime = when (periodType) {
            "weekly" -> periodDate.plusWeeks(1).atStartOfDay()
            "monthly" -> periodDate.plusMonths(1).atStartOfDay()
            else -> throw IllegalArgumentException("不支持的周期类型: $periodType")
        }

        // 查询用户提交统计数据
        val userStats = submissionMapper.selectUserStatsByPeriod(
            startTime.toLocalDate(),
            endTime.toLocalDate()
        )

        return userStats.map { stats ->
            UserStats(
                userId = stats.userId,
                totalSubmissions = stats.totalSubmissions,
                acSubmissions = stats.acSubmissions,
                acceptanceRate = if (stats.totalSubmissions > 0) {
                    stats.acSubmissions.toDouble() / stats.totalSubmissions
                } else 0.0
            )
        }
    }


}