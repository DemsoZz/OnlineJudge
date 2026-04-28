package com.fish.kexieOnlineJudge.mapper.topic

import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.UpdateTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicSolution
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Update

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface TopicSolutionMapper : BaseMapper<TopicSolution> {
    @Insert("insert into oj_topic_solution(`topic_id`, `title`, `solution_content`,`user_id`) values (#{topicId}, #{title}, #{solutionContent},#{userId})")
    fun addSolution(solution: InsertTopicSolutionDTO) : Int
    @Update("UPDATE oj_topic_solution SET `title` = #{title}, `solution_content` = #{solutionContent} WHERE `topic_id` = #{topicId} and `user_id` = #{userId} and `solution_id` = #{solutionId}")
    fun updateSolution(updateTopicSolutionDTO: UpdateTopicSolutionDTO):Int
}
