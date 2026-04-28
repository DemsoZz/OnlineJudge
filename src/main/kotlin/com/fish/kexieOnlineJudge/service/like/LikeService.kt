package com.fish.kexieOnlineJudge.service.like

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.like.LikeDTO
import com.fish.kexieOnlineJudge.entity.pojo.topic.Like
import com.mybatisflex.core.service.IService

interface LikeService: IService<Like> {
    fun like(likeDTO: LikeDTO): Result<*>
    fun getlikes(): Result<*>
    fun delete(commentId: Long?, solutionId: Long?,userId:Long?): Result<*>
    fun countread(): Result<Int>
    fun allread(): Result<*>
    fun getsolutionlike(): Result<*>
    fun getcommentlike(): Result<*>
    fun getSolutionIsLiked(solutionId: Long?,userId:Long?): Boolean
}