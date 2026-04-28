package com.fish.kexieOnlineJudge.mapper.ranking

import com.fish.kexieOnlineJudge.entity.dto.rankingList.LeaderboardDTO
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Leaderboard
import com.fish.kexieOnlineJudge.entity.vo.LeaderboardVO
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Select
import org.springframework.data.repository.query.Param
import java.time.LocalDate

interface LeaderboardMapper : BaseMapper<Leaderboard> {
    //根据Id查询排行榜数据
    @Select("SELECT * FROM oj_leaderboard WHERE user_id=#{userId} AND period_type=#{periodType} AND period_date = #{periodDate}")
    fun selectLeaderboardById(
        @Param("periodType") periodType: String,
        @Param("periodDate") periodDate: LocalDate,
        @Param("userId") userId: String
    ): Leaderboard

    // 列表查询完整排行榜数据
    fun selectLeaderboards(
        @Param("offset") offset: Long,
        @Param("pageSize") pageSize: Int,
        @Param("periodType") periodType: String,
        @Param("periodDate") periodDate: LocalDate,
        @Param("orderBy") orderBy: String
    ): List<LeaderboardVO>

    // 统计排行榜总数
    @Select("SELECT count(*) FROM oj_leaderboard WHERE period_type = #{periodType} AND period_date = #{periodDate}")
    fun selectLeaderboardCount(
        @Param("periodType") periodType: String,
        @Param("periodDate") periodDate: LocalDate
    ): Long

    // 删除过期排行榜数据
    fun deleteExpiredLeaderboards(@Param("expireDate") expireDate: LocalDate): Int

    // 获取用户排名
    @Select("SELECT `ranking` FROM oj_leaderboard WHERE period_type = #{periodType} AND user_id = #{userId} AND period_date = #{periodDate}")
    fun selectUserRank(
        @Param("userId") userId: String,
        @Param("periodType") periodType: String,
        @Param("periodDate") periodDate: LocalDate
    ): Int

    // 批量更新排行榜
    fun batchUpdateLeaderboards(@Param("list") list: List<LeaderboardDTO>): Int
}