package com.fish.kexieOnlineJudge.mapper.ranking

import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Leaderboard
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.Submission
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.UserStats
import com.fish.kexieOnlineJudge.entity.vo.TopicStatsVO
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Select
import org.springframework.data.repository.query.Param
import java.time.LocalDate

interface SubmissionMapper : BaseMapper<Submission> {

    fun selectUserStatsByPeriod(startTime: LocalDate, endTime: LocalDate?): List<UserStats>

    fun selectUserStatsByExamId(examId: Long): List<UserStats>

    fun selectUserStatsByTopicIds(examId: Long, topicIds: List<Long>): List<TopicStatsVO>
}