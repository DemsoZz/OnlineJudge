package com.fish.kexieOnlineJudge.service.column.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.column.InsertColumnDTO
import com.fish.kexieOnlineJudge.entity.dto.column.UpdateColumnDTO
import com.fish.kexieOnlineJudge.entity.pojo.column.Column
import com.fish.kexieOnlineJudge.entity.pojo.column.table.ColumnTableDef.COLUMN
import com.fish.kexieOnlineJudge.entity.pojo.column.table.ColumnTopicTableDef.COLUMN_TOPIC
import com.fish.kexieOnlineJudge.entity.pojo.label.table.LabelTableDef.LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicLabelTableDef.TOPIC_LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicTableDef.TOPIC
import com.fish.kexieOnlineJudge.entity.vo.ColumnVO
import com.fish.kexieOnlineJudge.entity.vo.TopicVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.column.ColumnMapper
import com.fish.kexieOnlineJudge.service.column.ColumnService
import com.fish.kexieOnlineJudge.service.column.ColumnTopicService
import com.fish.kexieOnlineJudge.utils.ResultUtil.failure
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class ColumnServiceImpl(
    val columnTopicService: ColumnTopicService,
    val columnMapper: ColumnMapper
) : ServiceImpl<ColumnMapper, Column>(), ColumnService {

    @Transactional
    override fun addWithTopic(insertColumnDTO: InsertColumnDTO): Result<*> {
        val columnId = addColumn(insertColumnDTO)
        insertColumnDTO.topicIds?.let {
            val queryWrapper = QueryWrapper.create().select().from(TOPIC).where(TOPIC.TOPIC_ID.`in`(insertColumnDTO.topicIds))
            val size = mapper.selectCountByQuery(queryWrapper)
            if (size != insertColumnDTO.topicIds.size.toLong())
                throw ServiceException(ServiceExceptionEnum.NOT_FOUND)
            return columnTopicService.addTopicToColumn(columnId, insertColumnDTO.topicIds)
        }
        return success<Any>()
    }

    @Transactional
    fun addColumn(insertColumnDTO: InsertColumnDTO): Long {
        val i = mapper.insertColumn(insertColumnDTO)
        if (i > 0)
            return insertColumnDTO.columnId!!
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun getColumns(pageNo: Int, pageSize: Long,userRole: Int): Result<Page<ColumnVO>> {
//        val wrapper = QueryWrapper.create()
//            .select(COLUMN.ALL_COLUMNS, TOPIC.ALL_COLUMNS, LABEL.ALL_COLUMNS)
//            .from(COLUMN)
//            .leftJoin<QueryWrapper>(COLUMN_TOPIC)
//            .on(COLUMN_TOPIC.COLUMN_ID.eq(COLUMN.COLUMN_ID))
//            .and(COLUMN.ENABLED.eq(true))
//            .leftJoin<QueryWrapper>(TOPIC)
//            .on(TOPIC.TOPIC_ID.eq(COLUMN_TOPIC.TOPIC_ID))
//            .and(TOPIC.ENABLED.eq(true))
//            .leftJoin<QueryWrapper>(TOPIC_LABEL)
//            .on(TOPIC.TOPIC_ID.eq(TOPIC_LABEL.TOPIC_ID))
//            .leftJoin<QueryWrapper>(LABEL)
//            .on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
//        val columnVOPage = mapper!!.paginateAs(Page.of(pageNo, pageSize), wrapper, ColumnVO::class.java)

        // 1. 计算偏移量
        val offset = (pageNo - 1) * pageSize.toLong()

        // 2. 分页查询主表ID
        val columnIds = columnMapper.selectColumnIds(
            offset = offset,
            pageSize = pageSize.toInt(),
            orderBy = "column_id DESC",
            userRole = userRole
        )

        // 3. 查询完整数据
        val records = if (columnIds.isEmpty()) {
            emptyList()
        } else {
            columnMapper.selectColumnsWithAssociations(
                ids = columnIds,
                orderBy = "c.column_id DESC",
                userRole = userRole
            )
        }

        // 4. 查询总数
        val total = columnMapper.selectEnabledColumnCount(userRole)

        // 5. 构造分页结果
        val columnVOPage = Page<ColumnVO>().apply {
            this.records = records
            this.totalRow = total
            this.pageNumber = pageNo.toLong()
            this.pageSize = pageSize
            this.totalPage= total/pageSize
        }
        return success(columnVOPage)
    }

    override fun getColumn(columnId: Long): Result<ColumnVO> {
        val records = if (columnId <= 0) {
            null
        }else  {
            columnMapper.selectColumnsWithAssociations(
                ids = listOf(columnId),
                orderBy = "c.column_id DESC",
                userRole = 2
            )
        }

        if (records != null) {
            return success(records.first())
        }else{
            return failure(ServiceExceptionEnum.NOT_FOUND)
        }

    }
    override fun getTopicIdColumn(columnId: Long): Result<Page<ColumnVO>> {
        val wrapper = QueryWrapper.create()
            .select(COLUMN.ALL_COLUMNS, TOPIC.ALL_COLUMNS, LABEL.ALL_COLUMNS)
            .from(COLUMN)
            .leftJoin<QueryWrapper>(COLUMN_TOPIC)
            .on(COLUMN_TOPIC.COLUMN_ID.eq(COLUMN.COLUMN_ID))
            .leftJoin<QueryWrapper>(TOPIC)
            .on(TOPIC.TOPIC_ID.eq(COLUMN_TOPIC.TOPIC_ID))
            .and(TOPIC.TOPIC_ENABLED.eq(true))
            .leftJoin<QueryWrapper>(TOPIC_LABEL)
            .on(TOPIC.TOPIC_ID.eq(TOPIC_LABEL.TOPIC_ID))
            .leftJoin<QueryWrapper>(LABEL)
            .on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
            .where(COLUMN.COLUMN_ID.eq(columnId))
        val columnVOPage = mapper!!.paginateAs(Page.of(1, 10), wrapper, ColumnVO::class.java)
        return success(columnVOPage)
    }

    @Transactional
    override fun updateColumn(column: UpdateColumnDTO): Result<*> {
        if (Objects.isNull(column.columnId))
            throw ServiceException(ServiceExceptionEnum.KEY_ARGUMENT_NOT_INPUT)
        val i = mapper!!.updateInfo(column)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun changeStatus(columnId: Long, action: Boolean): Result<*> {
        val update = UpdateChain.of(Column::class.java)
            .set(Column::enabled.column, action)
            .where(Column::columnId eq columnId)
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun deleteColumn(columnId: Long): Result<*> {
        val wrapper1 = QueryWrapper.create()
            .from(COLUMN_TOPIC).where(COLUMN_TOPIC.COLUMN_ID.eq(columnId))
        val i = mapper!!.deleteByQuery(wrapper1)
        val wrapper2 = QueryWrapper.create()
            .from(COLUMN).where(COLUMN.COLUMN_ID.eq(columnId))
        val j = mapper.deleteByQuery(wrapper2)
        if ((i and j) > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun search(keyword: String, pageNo: Int, pageSize: Int,userRole: Int): Result<Page<ColumnVO>> {
//        val wrapper = QueryWrapper.create()
//            .select(COLUMN.ALL_COLUMNS, TOPIC.ALL_COLUMNS, LABEL.ALL_COLUMNS)
//            .from(COLUMN)
//            .leftJoin<QueryWrapper>(COLUMN_TOPIC)
//            .on(COLUMN_TOPIC.COLUMN_ID.eq(COLUMN.COLUMN_ID))
//            .and(COLUMN.ENABLED.eq(true))
//            .leftJoin<QueryWrapper>(TOPIC)
//            .on(TOPIC.TOPIC_ID.eq(COLUMN_TOPIC.TOPIC_ID))
//            .and(TOPIC.ENABLED.eq(true))
//            .leftJoin<QueryWrapper>(TOPIC_LABEL)
//            .on(TOPIC.TOPIC_ID.eq(TOPIC_LABEL.TOPIC_ID))
//            .leftJoin<QueryWrapper>(LABEL)
//            .on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
//            .where(COLUMN.COLUMN_NAME.like(keyword))
//            .and(COLUMN.ENABLED.eq(true))
//            .or(COLUMN.COLUMN_DESCRIBE.like(keyword))
//        val paginateAs = mapper!!.paginateAs(Page.of(pageNo, pageSize), wrapper, ColumnVO::class.java)

        // 1. 计算偏移量
        val offset = (pageNo - 1) * pageSize.toLong()

        // 2. 分页查询匹配关键字的 Column ID
        val columnIds = columnMapper.selectColumnIdsByKeyword(
            keyword = keyword,
            offset = offset,
            pageSize = pageSize,
            orderBy = "column_id DESC"  // 按ID倒序
        )

        // 3. 查询完整数据
        val records = if (columnIds.isEmpty()) {
            emptyList()
        } else {
            columnMapper.selectColumnsWithAssociations(
                ids = columnIds,
                orderBy = "c.column_id DESC",
                userRole = userRole

            )
        }

        // 4. 查询总数
        val total = columnMapper.selectCountByKeyword(keyword)

        // 5. 构造分页结果
        val paginateAs = Page<ColumnVO>().apply {
            this.records = records
            this.totalRow = total
            this.pageNumber = pageNo.toLong()
            this.pageSize = pageSize.toLong()
            this.totalPage = if (pageSize == 0) 0 else (total + pageSize - 1) / pageSize
        }
        return success(paginateAs)
    }


}
