package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.like.LikeDTO
import com.fish.kexieOnlineJudge.service.like.LikeService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * @author BridgeFish
 * <br/>
 * 点赞相关的控制器
 */

@RestController
class LikeController(val likeService: LikeService) {
    // 点赞
    @PostMapping("/user/like")
    fun like(@RequestBody @Valid likeDTO: LikeDTO): Result<*> {
        return likeService.like(likeDTO)
    }

    // 获取用户点赞了的题解
    @GetMapping("/user/solution/gets")
    fun getsolutionlike():Result<*> = likeService.getsolutionlike()

    // 获取用户点赞了的评论
    @GetMapping("/user/comment/gets")
    fun getcommentlike():Result<*> = likeService.getcommentlike()

    // 获取点赞信息通知
    @PostMapping("/user/like/gets")
    fun getlikes():Result<*> = likeService.getlikes()

    // 删除点赞信息
    @PutMapping("/user/like/enable")
    fun delete(
        @RequestParam commentId: Long?,
        @RequestParam solutionId: Long?,
        @RequestParam userId:Long?

    ):Result<*> = likeService.delete(commentId,solutionId,userId)

    // 未读的点赞信息条数
    @GetMapping("/user/like/count")
    fun countread():Result<Int> = likeService.countread()

    // 一键读完点赞信息
    @PutMapping("/user/like/allread")
    fun allread():Result<*> = likeService.allread()
}