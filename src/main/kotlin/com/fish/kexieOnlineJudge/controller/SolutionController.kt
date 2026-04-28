package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.account.UpdateAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionCommentDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.UpdateTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.vo.PreviewTopicSolution
import com.fish.kexieOnlineJudge.entity.vo.SecondCommentVO
import com.fish.kexieOnlineJudge.entity.vo.TopicSolutionVO
import com.fish.kexieOnlineJudge.service.topic.TopicSolutionCommentService
import com.fish.kexieOnlineJudge.service.topic.TopicSolutionService
import com.mybatisflex.core.paginate.Page
import jakarta.validation.Valid
import org.springframework.core.io.ByteArrayResource
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.util.*

/**
 * @author BridgeFish
 * <br/>
 * 题目中题解（包含题解评论）相关的控制器
 */
@RestController
class SolutionController(val topicSolutionService: TopicSolutionService, val topicSolutionCommentService: TopicSolutionCommentService) {
    @PostMapping("/user/topicSolution/add")
    // 添加题目、标题、内容
    fun addSolution(@RequestBody @Valid insertTopicSolutionDTO: InsertTopicSolutionDTO): Result<*> {
        return topicSolutionService.addSolution(insertTopicSolutionDTO)
    }



    // 更新题解
    @PutMapping("/user/topicSolution/update")
    fun updateAccountInformation(@RequestBody @Valid updateTopicSolutionDTO: UpdateTopicSolutionDTO): Result<*> {
        return topicSolutionService.updateSolution(updateTopicSolutionDTO)
    }

    // 获取某个题解的信息(包括一级评论)
//    @GetMapping("/topicSolution/get")
//    fun getSolution(
//        @RequestParam(required = true) solutionId: Long,
//        @RequestParam(defaultValue = "1") pageNo: Int,
//        @RequestParam(defaultValue = "10") pageSize: Int
//    ): Result<TopicSolutionVO> {
//        return topicSolutionService.getSolution(solutionId, pageNo, pageSize)
//    }

    // 获取一个题目下所有一级评论
    @GetMapping("/firstcomment/gets")
    fun getfirstcomment(
        @RequestParam(required = true) topicId: Long,
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "10") pageSize: Int):Result<*> = topicSolutionCommentService.getFirstComment(topicId, pageNo, pageSize)

    // 获取一级评论下所有的二级评论
    @GetMapping("/topicSolution/secondComment/get")
    fun getSecondComment(
        @RequestParam(required = true) topicId: Long,
        @RequestParam(required = true) parentId: Long,
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "10") pageSize: Int
    ): Result<Page<SecondCommentVO>> {
        return topicSolutionCommentService.getSecondComment(topicId,parentId, pageNo, pageSize)
    }

    //   添加评论
    @PostMapping("/user/topicSolution/comment/add")
    fun addComment(@RequestBody @Valid insertTopicSolutionCommentDTO: InsertTopicSolutionCommentDTO
    ): Result<*> {

        return topicSolutionCommentService.addComment(insertTopicSolutionCommentDTO)

    }


    @PostMapping("/user/topicSolution/comment/addphoto")
    @CrossOrigin(origins = ["http://localhost:5173"], allowedHeaders = ["*"], allowCredentials = "true")

    fun addComment(
        @RequestParam("file") file:MultipartFile,
        @RequestParam("upId", required = false) upId: Long?,
        @RequestParam("solutionId", required = true) solutionId: Long,
        @RequestParam("parentId", required = false) parentId: Long?,
        ): Result<*> {

        return topicSolutionCommentService.addCommentPhoto(file,upId,solutionId,parentId)

    }

    // 获取一个题目下所有题解
    @GetMapping("/topicSolution/gets")
    fun getAllSolutions(
        @RequestParam(required = true) topicId: Long,
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
        @RequestParam(required = true) userId: Long,
        @RequestParam(defaultValue = "like") sortBy: String,

        ): Result<*> {
        return topicSolutionService.getAllSolutions(topicId, pageNo, pageSize,userId,sortBy)
    }



    // 获取一个题目下有多少个题解
    @GetMapping("/topicSolution/get/count")
    fun getcount(
        @RequestParam(required = true) topicId: Long,
):Result<*> = topicSolutionService.getcount(topicId)



    // 置顶题解
    @PutMapping("/admin/topicSolution/changePined/{topicId}/{solutionId}")
    fun changePined(
        @PathVariable topicId: Long,
        @PathVariable solutionId: Long,
        @RequestParam(defaultValue = "true") action: Boolean
    ): Result<*> {
        return topicSolutionService.changePined(topicId, solutionId, action)
    }

    // 是否删除题解
    @PutMapping("/user/topicSolution/changeStatus/{topicId}/{solutionId}")
    fun changeStatus(
        @PathVariable topicId: Long,
        @PathVariable solutionId: Long,
        @RequestParam(defaultValue = "false") action: Boolean
    ): Result<*> {
        return topicSolutionService.changeStatus(topicId, solutionId, action)
    }

    // 删除评论
    @PutMapping("/user/topicSolution/comment/delete/{commentId}")
    fun removeComment(@PathVariable commentId: Long): Result<*> {
        return topicSolutionCommentService.deleteComment(commentId)
    }

    // 获取个人未读评论个数
    @GetMapping("/user/comment/unread")
    fun countRead():Result<Int> = topicSolutionCommentService.countread()

    // 一键已读评论
    @PutMapping("/user/comment/allread")
    fun allRead():Result<*> = topicSolutionCommentService.allread()

    // 获取发给我的信息
    @GetMapping("/user/comment/allgets")
    fun getComment():Result<*> = topicSolutionCommentService.getcomment()

    // 导出题解PDF
    @GetMapping("/solution/export/{solutionId}")
    fun exportSolution(
        @PathVariable solutionId: Long,
    ): ResponseEntity<ByteArrayResource> = topicSolutionService.exportSolutionPdf(solutionId)

}