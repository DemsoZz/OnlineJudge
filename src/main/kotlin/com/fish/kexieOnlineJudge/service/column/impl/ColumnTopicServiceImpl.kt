package com.fish.kexieOnlineJudge.service.column.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.pojo.column.ColumnTopic
import com.fish.kexieOnlineJudge.entity.pojo.column.table.ColumnTopicTableDef.COLUMN_TOPIC
import com.fish.kexieOnlineJudge.entity.pojo.label.table.LabelTableDef.LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicLabelTableDef.TOPIC_LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicTableDef.TOPIC
import com.fish.kexieOnlineJudge.entity.vo.ColumnVO
import com.fish.kexieOnlineJudge.entity.vo.TopicVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.column.ColumnTopicMapper
import com.fish.kexieOnlineJudge.mapper.topic.TopicMapper
import com.fish.kexieOnlineJudge.service.column.ColumnTopicService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.kotlin.extensions.sql.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ColumnTopicServiceImpl(private val topicMapper: TopicMapper): ServiceImpl<ColumnTopicMapper, ColumnTopic>(), ColumnTopicService {
    override fun getOptionalTopic(columnId: Long, pageNo: Int, pageSize: Int): Result<Page<TopicVO>> {
//        val wrapper = QueryWrapper.create()
//            .select()
//            .from(TOPIC)
//            .innerJoin<QueryWrapper>(TOPIC_LABEL).on(TOPIC_LABEL.TOPIC_ID.eq(TOPIC.TOPIC_ID))
//            .innerJoin<QueryWrapper>(LABEL).on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
//            .where(
//                TOPIC.TOPIC_ID.notIn(
//                    QueryWrapper.create()
//                        .select(TOPIC.TOPIC_ID)
//                        .from(TOPIC)
//                        .innerJoin<QueryWrapper>(COLUMN_TOPIC)
//                        .on(COLUMN_TOPIC.COLUMN_ID.eq(TOPIC.TOPIC_ID))
//                        .and(COLUMN_TOPIC.COLUMN_ID.eq(columnId))
//                )
//            )
//        val paginateAs = mapper!!.paginateAs(Page.of(pageNo, pageSize), wrapper, TopicVO::class.java)

        require(pageNo > 0) { "页码必须大于0" }
        require(pageSize in 1..100) { "每页条数必须在1-100之间" }

        // 计算偏移量
        val offset = (pageNo - 1) * pageSize

        // 查询数据
        val items = topicMapper.selectOptionalTopics(columnId, offset, pageSize)

        // 查询总数
        val total = topicMapper.countOptionalTopics(columnId)

        val paginateAs = Page<TopicVO>().apply {
            this.records = items
            this.totalRow = total.toLong()
            this.pageNumber = pageNo.toLong()
            this.pageSize = pageSize.toLong()
            this.totalPage= (total/pageSize).toLong()
        }

        return success(paginateAs)
    }

    @Transactional
    override fun getKexuanTopic(columnId: Long, pageNo: Int, pageSize: Int): Result<Page<TopicVO>> {
        val wrapper = QueryWrapper.create()
            .select()
            .from(TOPIC)
            .innerJoin<QueryWrapper>(TOPIC_LABEL).on(TOPIC_LABEL.TOPIC_ID.eq(TOPIC.TOPIC_ID))
            .innerJoin<QueryWrapper>(LABEL).on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
            .where(
                TOPIC.TOPIC_ID.notIn(
                    QueryWrapper.create()
                        .select(COLUMN_TOPIC.TOPIC_ID)
                        .from(COLUMN_TOPIC)
                        .where(COLUMN_TOPIC.COLUMN_ID.eq(columnId))
                )
            )
        val paginateAs = mapper!!.paginateAs(Page.of(pageNo, pageSize), wrapper, TopicVO::class.java)
        return success(paginateAs)
    }
    @Transactional
    override fun addTopicToColumn(columnId: Long, topicIds: ArrayList<Long>): Result<*> {
        val columnTopics = ArrayList<ColumnTopic>()
        for(i in 0 until topicIds.size) {
            val columnTopic = ColumnTopic()
            columnTopic.columnId = columnId
            columnTopic.topicId = topicIds[i]
            columnTopics.add(columnTopic)
        }
        val i = mapper!!.insertBatch(columnTopics)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }
    @Transactional

    override fun addTopic(columnId: Long, topicIds: ArrayList<Long>): Result<*> {
        val columnTopics = ArrayList<ColumnTopic>()
        for(i in 0 until topicIds.size) {
            val columnTopic = ColumnTopic()
            columnTopic.columnId = columnId
            columnTopic.topicId = topicIds[i]
            columnTopics.add(columnTopic)
        }
        val i = mapper!!.insertBatch(columnTopics)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun shanTopic(columnId: Long, topicId: Long): Result<*> {
        val wrapper = QueryWrapper.create()
            .select().from(COLUMN_TOPIC)
            .where(COLUMN_TOPIC.COLUMN_ID.eq(columnId))
            .and(COLUMN_TOPIC.TOPIC_ID.eq(topicId))
        val i = mapper!!.deleteByQuery(wrapper)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }



    @Transactional
    override fun removeTopic(columnId: Long, topicIds: ArrayList<Long>): Result<*> {
        val wrapper = QueryWrapper.create()
            .select().from(COLUMN_TOPIC)
            .where(COLUMN_TOPIC.COLUMN_ID.eq(columnId))
            .and(COLUMN_TOPIC.TOPIC_ID.`in`(topicIds))
        val i = mapper!!.deleteByQuery(wrapper)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


}
