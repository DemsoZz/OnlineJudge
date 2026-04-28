package com.fish.kexieOnlineJudge.service.exam.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.UpdateExamDTO
import com.fish.kexieOnlineJudge.entity.pojo.exam.Exam
import com.fish.kexieOnlineJudge.entity.pojo.exam.table.ExamParticipateTableDef.EXAM_PARTICIPATE
import com.fish.kexieOnlineJudge.entity.pojo.exam.table.ExamTableDef.EXAM
import com.fish.kexieOnlineJudge.entity.pojo.exam.table.ExamTopicTableDef.EXAM_TOPIC
import com.fish.kexieOnlineJudge.entity.pojo.label.table.LabelTableDef.LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicLabelTableDef.TOPIC_LABEL
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicTableDef.TOPIC
import com.fish.kexieOnlineJudge.entity.vo.ExamTopicVO
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.fish.kexieOnlineJudge.entity.vo.TopicVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.exam.ExamMapper
import com.fish.kexieOnlineJudge.mapper.exam.ExamParticipateMapper
import com.fish.kexieOnlineJudge.service.exam.ExamService
import com.fish.kexieOnlineJudge.service.exam.ExamTopicService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ExamServiceImpl(val examParticipateMapper: ExamParticipateMapper, val examTopicService: ExamTopicService,val examMapper: ExamMapper): ServiceImpl<ExamMapper, Exam>(), ExamService {
    override fun getExams(pageNo: Int, pageSize: Int,userRole: Int): Result<Page<ExamVO>> {
        //计算偏移量
        val offset = (pageNo - 1) * pageSize.toLong()
        //分页查询 Exam ID
        val examIds = examMapper.selectExamIds(
            offset = offset,
            pageSize = pageSize,
            orderBy = "exam_id DESC",
            userRole = userRole
        )
        //查询完整数据
        val records = if (examIds.isEmpty()) {
            emptyList()
        } else {
            examMapper.selectExamsWithAssociations(
                ids = examIds,
                orderBy = "e.exam_id DESC",
                userRole = userRole
            ).also { exams ->
                //为每个 Exam 统计参与者数量
                exams.forEach { exam ->
                    val count = examParticipateMapper.selectCountByQuery(
                        QueryWrapper.create()
                            .from(EXAM_PARTICIPATE)
                            .where(EXAM_PARTICIPATE.EXAM_ID.eq(exam.examId)))

                    exam.participantNumber = count
                }
            }
        }

        //查询总数
        val total = examMapper.selectExamCount(userRole)

        //构造分页结果
        val examVOList = Page<ExamVO>().apply {
            this.records = records
            this.totalRow = total
            this.pageNumber = pageNo.toLong()
            this.pageSize = pageSize.toLong()
            this.totalPage = if (pageSize == 0) 0 else (total + pageSize - 1) / pageSize
        }

        return success(examVOList)
    }

    override fun getExamById(examId: Long): Result<ExamVO> {
        val wrapper = QueryWrapper.create()
            .select(EXAM.ALL_COLUMNS, TOPIC.ALL_COLUMNS, LABEL.ALL_COLUMNS)
            .from(EXAM)
            .leftJoin<QueryWrapper>(EXAM_TOPIC)
            .on(EXAM.EXAM_ID.eq(EXAM_TOPIC.EXAM_ID))
            .leftJoin<QueryWrapper>(TOPIC)
            .on(TOPIC.TOPIC_ID.eq(EXAM_TOPIC.TOPIC_ID))
            .leftJoin<QueryWrapper>(TOPIC_LABEL)
            .on(TOPIC_LABEL.TOPIC_ID.eq(TOPIC.TOPIC_ID))
            .leftJoin<QueryWrapper>(LABEL)
            .on(LABEL.LABEL_ID.eq(TOPIC_LABEL.LABEL_ID))
            .where(EXAM.EXAM_ID.eq(examId))
        val examVO = mapper.selectOneWithRelationsByQueryAs(wrapper, ExamVO::class.java)
        val queryWrapper = QueryWrapper.create().from(EXAM_PARTICIPATE).where(EXAM_PARTICIPATE.EXAM_ID.eq(examId))
        examVO?.let {
            examVO.topicVOS = examVO.topicVOS?.filter { it.topicEnabled != 0 } as ArrayList<TopicVO>?
            examVO.participantNumber = examParticipateMapper.selectCountByQuery(queryWrapper)
            val topicIds = examVO.topicVOS?.map { it.topicId } ?: emptyList()
            if (topicIds.isNotEmpty()) {
                val scoreMap = mapper.selectListWithRelationsByQueryAs(
                    QueryWrapper.create()
                        .select(EXAM_TOPIC.TOPIC_ID, EXAM_TOPIC.SCORE,EXAM_TOPIC.EXAM_ID)
                        .from(EXAM_TOPIC)
                        .where(EXAM_TOPIC.TOPIC_ID.`in`(topicIds)),
                    ExamTopicVO::class.java
                ).associate{it.topicId to it.score }

                examVO.topicVOS?.forEach { topicVO ->
                    topicVO.score = scoreMap[topicVO.topicId] ?:0
                }
            }

            return success(examVO)
        }
        throw ServiceException(ServiceExceptionEnum.NOT_FOUND)
    }

    @Transactional
    override fun addExam(insertExamDTO: InsertExamDTO): Result<*> {
        val i = mapper.insertExamDTO(insertExamDTO)
        val (code, _, _) = examTopicService.addTopicsToExam(insertExamDTO.examId!!, insertExamDTO.topicVOS!!)
        if ((i >0) and (code == 200))
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun updateExam(updateExamDTO: UpdateExamDTO): Result<*> {
        val i = mapper.updateExamDTO(updateExamDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun changeStatus(examId: Long, action: Boolean): Result<*> {
        val update = UpdateChain.of(Exam::class.java)
            .set(Exam::enabled.column, action)
            .where(Exam::examId.eq(examId))
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

}