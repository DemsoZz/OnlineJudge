package com.fish.kexieOnlineJudge.mapper.label

import com.fish.kexieOnlineJudge.entity.pojo.label.Label
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicLabel
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Param

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface LabelMapper : BaseMapper<Label> {

    @Insert("insert into oj_topic_label (labelId, topicId) values (#{labelId}, #{topicId})")
    fun insertTL(@Param("topicId") topicId: Long,@Param("labelId") labelIds: Long): Int;
    }

