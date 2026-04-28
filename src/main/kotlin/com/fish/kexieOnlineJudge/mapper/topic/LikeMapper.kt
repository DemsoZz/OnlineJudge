package com.fish.kexieOnlineJudge.mapper.topic

import com.fish.kexieOnlineJudge.entity.pojo.topic.Like
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Update

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface LikeMapper : BaseMapper<Like?>{

    @Update("UPDATE oj_like SET `enable` = false WHERE `solution_id` = #{solutionId} and `user_id` = #{userId}")
    fun updates(solutionId:Long?,userId:Long?)

    @Update("UPDATE oj_like SET `enable` = false WHERE `comment_id` = #{commentId} and `user_id` = #{userId}")
    fun updatec(commentId:Long?,userId:Long?)

    @Insert("insert into oj_like(`solution_id`, `comment_id`, `user_id`) value (#{solutionId}, #{commentId}, #{userId})")
    fun addlike(like:Like?)
}
