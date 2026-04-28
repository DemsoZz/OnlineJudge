package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.UpdateExamDTO
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.fish.kexieOnlineJudge.service.exam.ExamService
import com.fish.kexieOnlineJudge.service.exam.ExamTopicService
import com.fish.kexieOnlineJudge.utils.ResultUtil
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.mybatisflex.core.paginate.Page
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

/**
 * @author BridgeFish
 * <br/>
 * 考试相关的控制器
 */
@RestController
class ExamController(val examService: ExamService,val examTopicService: ExamTopicService) {
    @GetMapping("/exam/gets")
    fun getExams(
        @RequestParam(defaultValue = "1") pageNo: Int,
        @RequestParam(defaultValue = "5") pageSize: Int,
        @RequestParam(defaultValue = "2") userRole: Int
    ): Result<Page<ExamVO>> {
        return examService.getExams(pageNo, pageSize,userRole)
    }

    @GetMapping("/exam/get/{examId}")
    fun getExam(@PathVariable examId: Long): Result<ExamVO> {
        return examService.getExamById(examId)
    }

    @PostMapping("/admin/exam/add")
    fun addExam(@RequestBody @Valid insertExamDTO: InsertExamDTO): Result<*> {
        return examService.addExam(insertExamDTO)
    }

    @PutMapping("/admin/exam/update")
    fun updateExam(@RequestBody @Valid updateExamDTO: UpdateExamDTO): Result<Any> {
        val examTopicResult =  examTopicService.updateTopicsToExam(updateExamDTO.examId!!, updateExamDTO.topicVOS)
        val examUpdateResult = examService.updateExam(updateExamDTO)
        return if(examTopicResult.code==200&&examUpdateResult.code==200){
            success()
        }else{
            Result(-2001,"未知异常")
        }

    }

    @PutMapping("/admin/exam/changeStatus/{examId}")
    fun changeStatus(
        @PathVariable examId: Long,
        @RequestParam(defaultValue = "false") action: Boolean
    ): Result<*> {
        return examService.changeStatus(examId, action)
    }
}