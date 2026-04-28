package com.fish.kexieOnlineJudge.service.topic.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionCommentDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.table.AccountTableDef.ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicSolution
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicSolutionComment
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.LikeTableDef.LIKE
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicSolutionCommentTableDef.TOPIC_SOLUTION_COMMENT
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicSolutionTableDef.TOPIC_SOLUTION
import com.fish.kexieOnlineJudge.entity.vo.AccountVO
import com.fish.kexieOnlineJudge.entity.vo.FirstCommentVO
import com.fish.kexieOnlineJudge.entity.vo.SecondCommentVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.topic.LikeMapper
import com.fish.kexieOnlineJudge.mapper.topic.TopicSolutionCommentMapper
import com.fish.kexieOnlineJudge.service.topic.TopicSolutionCommentService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.kotlin.extensions.sql.eq
import com.mybatisflex.kotlin.extensions.sql.on
import com.mybatisflex.kotlin.extensions.wrapper.from
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.nio.file.Files
import java.nio.file.Paths
import java.util.*
import kotlin.jvm.Throws

@Service
class TopicSolutionCommentServiceImpl(
    val likeMapper: LikeMapper
): ServiceImpl<TopicSolutionCommentMapper, TopicSolutionComment>(), TopicSolutionCommentService{
    @Transactional
    override fun addComment(insertTopicSolutionCommentDTO: InsertTopicSolutionCommentDTO): Result<*> {

        val i = mapper.addComment(insertTopicSolutionCommentDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

//    @Transactional
//    override fun addCommentPhoto(file: MultipartFile, upId: Long?, solutionId: Long, parentId: Long?): Result<*> {
//        val id = SecurityUtil.getId()
//        val originalFilename = file.getOriginalFilename()
//        val filename= UUID.randomUUID().toString()+ originalFilename?.let { originalFilename.substring(it.lastIndexOf(".")) }
//        file.transferTo( File("D:\\kexie\\comment\\"+filename))
//        val filePath="D:\\kexie\\comment\\"+filename
//        val insertTopicSolutionCommentDTO = InsertTopicSolutionCommentDTO()
//        insertTopicSolutionCommentDTO.userId =id
//        insertTopicSolutionCommentDTO.solutionId =solutionId
//        insertTopicSolutionCommentDTO.parentId =parentId
//        if (upId!= null) {
//            insertTopicSolutionCommentDTO.upId = upId
//        }
//        insertTopicSolutionCommentDTO.filePath =filePath
//        val i = mapper.addComment(insertTopicSolutionCommentDTO)
//        if (i > 0)
//            return success<Any>()
//        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
//    }

    @Value("\${app.file.upload-dir:/app/uploads}")
    lateinit var uploadDir: String

    @Transactional
    override fun addCommentPhoto(file: MultipartFile, upId: Long?, solutionId: Long, parentId: Long?): Result<*> {
        val id = SecurityUtil.getId()

        // 创建评论专用的子目录
        val commentUploadDir = "$uploadDir/comment"
        val uploadPath = Paths.get(commentUploadDir)
        Files.createDirectories(uploadPath)

        val originalFilename = file.originalFilename
        val filename = UUID.randomUUID().toString() +
                originalFilename?.substringAfterLast(".")

        val filePath = uploadPath.resolve(filename).toString()
        file.transferTo(File(filePath))

        val insertTopicSolutionCommentDTO = InsertTopicSolutionCommentDTO().apply {
            userId = id
            this.solutionId = solutionId
            this.parentId = parentId
            if (upId != null) this.upId = upId
            this.filePath = "comment/$filename"  // 存储相对路径
        }

        val i = mapper.addComment(insertTopicSolutionCommentDTO)
        if (i > 0) return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun countread(): Result<Int> {
        val id = SecurityUtil.getId()
        val wrapperyi = QueryWrapper.create()
            .select()
            .from(TOPIC_SOLUTION_COMMENT)
            .where(TOPIC_SOLUTION_COMMENT.PARENT_ID.`in`(
                QueryWrapper().select(TOPIC_SOLUTION_COMMENT.COMMENT_ID)
                    .from(TOPIC_SOLUTION_COMMENT)
                    .where(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id))
            ))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.IS_READ.eq(false))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))

        val numyi = mapper.selectCountByQuery(wrapperyi).toInt()
        val wrapperer = QueryWrapper.create()
            .select()
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .where(TOPIC_SOLUTION_COMMENT.PARENT_ID.isNull)
            .and(TOPIC_SOLUTION.USER_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.IS_READ.eq(false))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))

        val numer = mapper.selectCountByQuery(wrapperer).toInt()
        val wrappersan = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.AT_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.IS_READ.eq(false))
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))

        val numsan = mapper.selectCountByQuery(wrappersan).toInt()
        return success(numyi+numer+numsan)
    }

    override fun allread(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapperyi = QueryWrapper.create()
            .select()
            .from(TOPIC_SOLUTION_COMMENT)
            .where(TOPIC_SOLUTION_COMMENT.PARENT_ID.`in`(
                QueryWrapper().select(TOPIC_SOLUTION_COMMENT.COMMENT_ID)
                    .from(TOPIC_SOLUTION_COMMENT)
                    .where(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id))
            ))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.IS_READ.eq(false))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))


        val numyi = mapper.selectCountByQuery(wrapperyi).toInt()
        val wrapperer = QueryWrapper.create()
            .select()
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .where(TOPIC_SOLUTION_COMMENT.PARENT_ID.isNull)
            .and(TOPIC_SOLUTION.USER_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.IS_READ.eq(false))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))

        val numer = mapper.selectCountByQuery(wrapperer).toInt()

        val wrappersan = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.AT_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))

        val numsan = mapper.selectCountByQuery(wrappersan).toInt()

        if(numyi+numer+numsan!=0){
            val pls = mapper.selectListByQuery(wrapperyi)
            val plls =mapper.selectListByQuery(wrapperer)
            val pllls =mapper.selectListByQuery(wrappersan)

            for(pl in pls){
                pl?.isRead = true
                mapper.update(pl)
            }
            for(pll in plls){
                pll?.isRead =true
                mapper.update(pll)
            }
            for(plll in pllls){
                plll?.isRead =true
                mapper.update(plll)
            }
        }
        return success<Any>()

    }

    override fun getcomment(): Result<*> {
        val id = SecurityUtil.getId()
        // parentId为空
        val wrapperyi = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.PARENT_ID.isNull)
            .and(TOPIC_SOLUTION.USER_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))
        // parentId不为空
        val wrapperer = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.PARENT_ID.`in`(
                QueryWrapper()
                    .select(TOPIC_SOLUTION_COMMENT.COMMENT_ID)
                    .from(TOPIC_SOLUTION_COMMENT)
                    .where(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id))
            ))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.AT_ID.isNull)
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))


        // @的消息
        val wrappersan = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.AT_ID.eq(id))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.USER_ID.ne(id))


        val resultyi = mapper.selectListByQueryAs(wrapperyi,FirstCommentVO::class.java)
        val resulter = mapper.selectListByQueryAs(wrapperer,FirstCommentVO::class.java)
        val resultsan = mapper.selectListByQueryAs(wrappersan,FirstCommentVO::class.java)

        val combinedResult = resultyi + resulter+resultsan
        combinedResult.sortedByDescending { it.createTime }

        combinedResult.forEach{
            it.secondNumber = this.getSecondCommentNumber(it.commentId!!)
            it.likeNumber = this.getCommentLikeNumber(it.commentId)
        }

        return success(combinedResult)
    }


    @Transactional
    override fun deleteComment(commentId: Long): Result<*> {
        val update = UpdateChain.of(TopicSolutionComment::class.java)
            .set(TopicSolutionComment::enabled.column, false)
            .where(TopicSolutionComment::commentId eq commentId)
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun getCommentNumber(solutionId: Long): Int {
        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS).from(TOPIC_SOLUTION_COMMENT)
            .where(TOPIC_SOLUTION_COMMENT.SOLUTION_ID.eq(solutionId))
            .and(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
        return mapper.selectCountByQuery(wrapper).toInt()
    }

    override fun getCommentLikeNumber(commentId: Long): Int {
        val wrapper = QueryWrapper.create()
            .select(LIKE.ALL_COLUMNS).from(LIKE)
            .where(LIKE.COMMENT_ID.eq(commentId))
            .and(LIKE.SOLUTION_ID.isNull)
        return likeMapper.selectCountByQuery(wrapper).toInt()
    }

    override fun getSolutionLikeNumber(solutionId: Long): Int {
        val wrapper = QueryWrapper.create()
            .select(LIKE.ALL_COLUMNS).from(LIKE)
            .where(LIKE.SOLUTION_ID.eq(solutionId))
            .and(LIKE.COMMENT_ID.isNull)
        return likeMapper.selectCountByQuery(wrapper).toInt()
    }

    @Throws
    override fun getFirstComment(topicId: Long, pageNo: Int, pageSize: Int): Result<Page<FirstCommentVO>> {

        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS).from(TOPIC_SOLUTION)

            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.PARENT_ID.isNull)
            .and(TOPIC_SOLUTION.TOPIC_ID.eq(topicId))
        val firstCommentVO = mapper.paginateAs(Page.of(pageNo, pageSize), wrapper, FirstCommentVO::class.java)
        firstCommentVO.records.forEach {
            it.secondNumber = this.getSecondCommentNumber(it.commentId!!)
            it.likeNumber = this.getCommentLikeNumber(it.commentId)
        }
        return success(firstCommentVO)
    }

    override fun getSecondComment(topicId: Long,parentId: Long, pageNo: Int, pageSize: Int): Result<Page<SecondCommentVO>> {

        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS, ACCOUNT.ALL_COLUMNS).from(TOPIC_SOLUTION)

            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(TOPIC_SOLUTION.SOLUTION_ID.eq(TOPIC_SOLUTION_COMMENT.SOLUTION_ID))
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION_COMMENT.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.PARENT_ID.eq(parentId))
            .and(TOPIC_SOLUTION.TOPIC_ID.eq(topicId))

        val secondCommentVO = mapper.paginateAs(Page.of(pageNo, pageSize), wrapper, SecondCommentVO::class.java)
        secondCommentVO.records.forEach {
            it.likeNumber = this.getCommentLikeNumber(it.commentId!!)
            if(it.parentId!=it.upId){
                val account = this.getfuId(it.parentId!!)
                it.fuzhi(account)
            }
        }

        return success(secondCommentVO)
    }

    // 获取id和昵称
    override fun getfuId(parentId: Long): AccountVO {
        val wrapper =QueryWrapper.create()
            .select(ACCOUNT.USER_ID,ACCOUNT.NICKNAME)
            .from(ACCOUNT)
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(ACCOUNT.USER_ID.eq(TOPIC_SOLUTION_COMMENT.USER_ID))
            .where(TOPIC_SOLUTION_COMMENT.COMMENT_ID.eq(parentId))
        return mapper.selectOneByQueryAs(wrapper,AccountVO::class.java)
    }




    // 父评论信息


    // 二级评论的数量
    override fun getSecondCommentNumber(commentId: Long): Int {
        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION_COMMENT.ALL_COLUMNS)
            .from(TOPIC_SOLUTION_COMMENT)
            .where(TOPIC_SOLUTION_COMMENT.ENABLED.eq(true))
            .and(TOPIC_SOLUTION_COMMENT.PARENT_ID.eq(commentId))
        return count(wrapper).toInt()
    }


}