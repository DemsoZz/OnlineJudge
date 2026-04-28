package com.fish.kexieOnlineJudge.service.topic

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionCommentDTO
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicSolutionComment
import com.fish.kexieOnlineJudge.entity.vo.AccountVO
import com.fish.kexieOnlineJudge.entity.vo.FirstCommentVO
import com.fish.kexieOnlineJudge.entity.vo.SecondCommentVO
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.service.IService
import org.springframework.web.multipart.MultipartFile

interface TopicSolutionCommentService: IService<TopicSolutionComment> {
    fun addComment(insertTopicSolutionCommentDTO: InsertTopicSolutionCommentDTO): Result<*>
    fun deleteComment(commentId: Long): Result<*>
    fun getCommentNumber(solutionId: Long): Int
    fun getSolutionLikeNumber(solutionId: Long): Int
    fun getCommentLikeNumber(commentId: Long): Int
    fun getFirstComment(topicId: Long, pageNo: Int, pageSize: Int): Result<Page<FirstCommentVO>>
    fun getSecondCommentNumber(commentId: Long): Int
    fun getSecondComment(topicId: Long,parentId: Long, pageNo: Int, pageSize: Int): Result<Page<SecondCommentVO>>

    fun getfuId(parentId:Long): AccountVO
    fun addCommentPhoto(file: MultipartFile, upId: Long?, solutionId: Long, parentId: Long?): Result<*>
    fun countread(): Result<Int>
    fun allread(): Result<*>
    fun getcomment(): Result<*>
//    fun getfuName(parentId: Long):String?

}