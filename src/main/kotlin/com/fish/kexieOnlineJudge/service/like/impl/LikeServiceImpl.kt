package com.fish.kexieOnlineJudge.service.like.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.like.LikeDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.table.AccountTableDef.ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.topic.Like
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.LikeTableDef.LIKE
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicSolutionCommentTableDef.TOPIC_SOLUTION_COMMENT
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicSolutionTableDef.TOPIC_SOLUTION
import com.fish.kexieOnlineJudge.entity.vo.LikeVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.topic.LikeMapper
import com.fish.kexieOnlineJudge.service.like.LikeService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class LikeServiceImpl: ServiceImpl<LikeMapper, Like>(), LikeService {
    override fun like(likeDTO: LikeDTO): Result<*> {
        likeDTO.beLikedId?.let {
           likeDTO.occasion?.let {
                val userId = SecurityUtil.getId()
                if (likeDTO.action == true)
                    return doTrue(userId, likeDTO.beLikedId, likeDTO.occasion)
                else
                    return doFalse(userId, likeDTO.beLikedId, likeDTO.occasion)
            }
        }
        throw ServiceException(ServiceExceptionEnum.KEY_ARGUMENT_NOT_INPUT)
    }

    override fun getlikes(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(LIKE.SOLUTION_ID, LIKE.COMMENT_ID, LIKE.CREATE_TIME, ACCOUNT.AVATAR, ACCOUNT.NICKNAME, ACCOUNT.USER_ID,
                TOPIC_SOLUTION.TITLE, TOPIC_SOLUTION_COMMENT.COMMENT_CONTENT)
            .from(LIKE)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(LIKE.USER_ID.eq(ACCOUNT.USER_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(LIKE.SOLUTION_ID.eq(TOPIC_SOLUTION.SOLUTION_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(LIKE.COMMENT_ID.eq(TOPIC_SOLUTION_COMMENT.COMMENT_ID))
            .where(TOPIC_SOLUTION.USER_ID.eq(id).or(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id)))
            .and(ACCOUNT.NICKNAME.notIn(
                QueryWrapper().select(ACCOUNT.NICKNAME)
                    .from(ACCOUNT)
                    .where(ACCOUNT.USER_ID.eq(id))
            ))
            .and(LIKE.ENABLE.eq(true))
            .orderBy(
                LIKE.CREATE_TIME.desc()
            )
        val result = mapper.selectListByQueryAs(wrapper,LikeVO::class.java)



        return success(result)
    }

    override fun countread(): Result<Int> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(LIKE.SOLUTION_ID, LIKE.COMMENT_ID, LIKE.CREATE_TIME, ACCOUNT.AVATAR, ACCOUNT.NICKNAME, ACCOUNT.USER_ID,
                TOPIC_SOLUTION.TITLE, TOPIC_SOLUTION_COMMENT.COMMENT_CONTENT)
            .from(LIKE)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(LIKE.USER_ID.eq(ACCOUNT.USER_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(LIKE.SOLUTION_ID.eq(TOPIC_SOLUTION.SOLUTION_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(LIKE.COMMENT_ID.eq(TOPIC_SOLUTION_COMMENT.COMMENT_ID))
            .where(TOPIC_SOLUTION.USER_ID.eq(id).or(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id)))
            .and(ACCOUNT.NICKNAME.notIn(
                QueryWrapper().select(ACCOUNT.NICKNAME)
                    .from(ACCOUNT)
                    .where(ACCOUNT.USER_ID.eq(id))
            ))
            .and(LIKE.ENABLE.eq(true))
            .and(LIKE.IS_READ.eq(false))
        val result = mapper.selectCountByQuery(wrapper)



        return success(result.toInt())
    }

    override fun allread(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(LIKE.ALL_COLUMNS, ACCOUNT.AVATAR, ACCOUNT.NICKNAME, ACCOUNT.USER_ID,
                TOPIC_SOLUTION.TITLE, TOPIC_SOLUTION_COMMENT.COMMENT_CONTENT)
            .from(LIKE)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(LIKE.USER_ID.eq(ACCOUNT.USER_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION)
            .on(LIKE.SOLUTION_ID.eq(TOPIC_SOLUTION.SOLUTION_ID))
            .leftJoin<QueryWrapper>(TOPIC_SOLUTION_COMMENT)
            .on(LIKE.COMMENT_ID.eq(TOPIC_SOLUTION_COMMENT.COMMENT_ID))
            .where(TOPIC_SOLUTION.USER_ID.eq(id).or(TOPIC_SOLUTION_COMMENT.USER_ID.eq(id)))
            .and(ACCOUNT.NICKNAME.notIn(
                QueryWrapper().select(ACCOUNT.NICKNAME)
                    .from(ACCOUNT)
                    .where(ACCOUNT.USER_ID.eq(id))
            ))
            .and(LIKE.ENABLE.eq(true))
            .and(LIKE.IS_READ.eq(false))
        val number = mapper.selectCountByQuery(wrapper)
        if(number!=0L){
            val likes = mapper.selectListByQuery(wrapper)
            for(like in likes){
                like?.isRead=true
                mapper.update(like)

            }
        }

      return success<Any>()
    }

    @Transactional
    override fun getsolutionlike(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(LIKE.SOLUTION_ID)
            .from(LIKE)
            .where(LIKE.USER_ID.eq(id))
        val i = mapper.selectListByQuery(wrapper)
        if (i != null)
        return success(i)
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)

    }

    @Transactional
    override fun getcommentlike(): Result<*> {
        val id = SecurityUtil.getId()
        val wrapper = QueryWrapper.create()
            .select(LIKE.COMMENT_ID)
            .from(LIKE)
            .where(LIKE.USER_ID.eq(id))
        val i = mapper.selectListByQuery(wrapper)
        if (i != null)
            return success(i)
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


    @Transactional
    override fun delete(commentId: Long?, solutionId: Long?,userId: Long?): Result<*> {
        if(commentId!=0L){
            mapper.updatec(commentId,userId)

        }
        if(solutionId!=0L){
           mapper.updates(solutionId,userId)

        }

        return success<Any>()
    }



    /**
     * 点赞操作
     */
    private fun doTrue(userId: String, beLikedId: Long?, occasion: String): Result<*> {
        val like = when (occasion) {
            Occasion.COMMENT -> Like(userId = userId, commentId = beLikedId, solutionId = null)
            Occasion.SOLUTION -> Like(userId = userId, solutionId = beLikedId, commentId = null)
            else -> throw ServiceException(ServiceExceptionEnum.SELECT_NOT_IN)
        }
        val i = mapper.addlike(like)
        return success<Any>()
    }
    /**
     * 取消点赞操作
     */
    private fun doFalse(userId: String, beLikedId: Long?, occasion: String): Result<*>{
        val wrapper = when(occasion) {
            Occasion.COMMENT -> QueryWrapper().from(LIKE).where(LIKE.USER_ID.eq(userId)).and(LIKE.COMMENT_ID.eq(beLikedId))
            Occasion.SOLUTION -> QueryWrapper().from(LIKE).where(LIKE.USER_ID.eq(userId)).and(LIKE.SOLUTION_ID.eq(beLikedId))
            else -> throw ServiceException(ServiceExceptionEnum.SELECT_NOT_IN)
        }
        val i = mapper.deleteByQuery(wrapper)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun getSolutionIsLiked(solutionId: Long?, userId: Long?): Boolean {
        val wrapper = QueryWrapper.create()
            .select(LIKE.SOLUTION_ID)
            .from(LIKE)
            .where(LIKE.USER_ID.eq(userId))
            .and ( LIKE.SOLUTION_ID.eq(solutionId) )
        val i = mapper.selectCountByQuery(wrapper)
        return i>0

    }
}
private object Occasion {
    const val COMMENT: String = "comment"
    const val SOLUTION: String = "solution"
}