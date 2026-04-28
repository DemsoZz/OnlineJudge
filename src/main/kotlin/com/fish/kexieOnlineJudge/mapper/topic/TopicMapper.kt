package com.fish.kexieOnlineJudge.mapper.topic

import com.fish.kexieOnlineJudge.entity.dto.topic.InsertSubmissionDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.UpdateTopicDTO
import com.fish.kexieOnlineJudge.entity.pojo.example.Example
import com.fish.kexieOnlineJudge.entity.pojo.topic.Topic
import com.fish.kexieOnlineJudge.entity.vo.TopicVO
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Param
import org.apache.ibatis.annotations.Select

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface TopicMapper : BaseMapper<Topic> {

    fun selectOptionalTopics(
        @Param("columnId") columnId: Long?,
        @Param("offset") offset: Int,
        @Param("pageSize") pageSize: Int
    ): MutableList<TopicVO?>?

    // 查询总数（用于分页）
    fun countOptionalTopics(@Param("columnId") columnId: Long?): Int

    fun addTopic(insertTopicDTO: InsertTopicDTO): Int
    fun updateTopic(@Param("topicId")topicId: Long, @Param("updateTopic")updateTopicDTO: UpdateTopicDTO): Int

    @Insert("INSERT INTO oj_column_topic (topic_id,column_id) VALUES (#{topicId},#{columnId})")
    fun addTopicToColumn(topicId: Long, columnId: Long?): Int

    @Select("SELECT * FROM oj_topic WHERE topic_id = #{topicId}")
    fun getTopicById(topicId: String): Topic

    @Select("SELECT * FROM oj_example WHERE topic_id = #{topicId}")
    fun getExamplesById(topicId: String): List<Example>

    @Insert("INSERT INTO  oj_submission (topic_id,user_id, exam_id, status, submit_time) VALUES (#{topicId},#{userId},#{examId},#{status},#{submitTime})")
    fun insertSubmission(insertSubmissionDTO: InsertSubmissionDTO): Int
}
