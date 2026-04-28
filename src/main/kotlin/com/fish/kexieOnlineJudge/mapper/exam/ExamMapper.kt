package com.fish.kexieOnlineJudge.mapper.exam

import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.UpdateExamDTO
import com.fish.kexieOnlineJudge.entity.pojo.exam.Exam
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Select
import org.springframework.data.repository.query.Param

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface ExamMapper : BaseMapper<Exam> {
    fun insertExamDTO(insertExamDTO: InsertExamDTO): Long
    fun updateExamDTO(updateExamDTO: UpdateExamDTO): Int

    //分页查询 Exam ID（带分页参数）
    fun selectExamIds(
        @Param("offset") offset: Long,
        @Param("pageSize") pageSize: Int,
        @Param("orderBy") orderBy: String,
        @Param("pageSize") userRole: Int,
    ): List<Long>

    //根据 ID 列表查询完整数据（关联 Topic 和 Label）
    fun selectExamsWithAssociations(
        @Param("ids") ids: List<Long>,
        @Param("orderBy") orderBy: String,
        @Param("userRole") userRole: Int
    ): List<ExamVO>

    //统计 Exam 总数
    fun selectExamCount(@Param("userRole") userRole: Int): Long

    fun deleteByExamId(@Param("examId") examId: Long): Int

    //查询考试下题目Id
    @Select("select topic_id from oj_exam_topic where exam_id = #{examId}")
    fun selectTopicsByExamId(@Param("examId") examId: Long): List<Long>
}
