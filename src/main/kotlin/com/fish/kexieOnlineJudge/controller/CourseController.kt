package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.course.InsertCourseDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.pojo.course.Course
import com.fish.kexieOnlineJudge.entity.vo.AccountVO
import com.fish.kexieOnlineJudge.entity.vo.ExamCompletionStatsVO
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.fish.kexieOnlineJudge.service.course.CourseService
import jakarta.validation.Valid
import org.springframework.core.io.ByteArrayResource
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class CourseController (
    val courseService: CourseService
){
    //创建班级
    @PostMapping("/course/add")
    fun addCourse(@RequestBody @Valid insertCourseDTO: InsertCourseDTO?): Result<*> {
        return courseService.addCourse(insertCourseDTO!!)
    }

    //加入班级
    @PutMapping("/course/update/{courseId}")
    fun updateCourseInAccount(
        @PathVariable courseId: Long
    ): Result<*> {
        return courseService.updateCourseInAccount(courseId)
    }

    //退出班级
    @PutMapping("/course/delete/{userId}")
    fun deleteCourseInAccount(
        @PathVariable userId: Long
    ): Result<*> {
        return courseService.deleteCourseInAccount(userId)
    }

    //创建习题集/考试
    @PostMapping("/assignments/add/{courseId}")
    fun addAssignments(
        @PathVariable courseId:Long,
        @RequestBody @Valid insertExamDTO: InsertExamDTO?
    ): Result<*> {
        return courseService.addWorkbook(courseId,insertExamDTO!!)
    }

    // 获取教师班级列表
    @GetMapping("/teacher/list")
    fun getTeacherCourses(
        @RequestParam(defaultValue = "1") teacherId: Long,
    ): Result<List<Course>> {
        return courseService.getTeacherCourses(teacherId)
    }

    // 获取学生加入的班级
    @GetMapping("/student/course")
    fun getStudentCourses(
        @RequestParam(defaultValue = "1") studentId: Long,
    ): Result<List<Course>> {
        return courseService.getStudentCourses(studentId)
    }

    // 获取班级学生列表
    @GetMapping("/students/{courseId}")
    fun getCourseStudents(
        @PathVariable courseId: Long,
    ): Result<List<String>> {
        return courseService.getCourseStudents(courseId)
    }

    // 获取班级作业列表
    @GetMapping("/assignments/{courseId}")
    fun getCourseAssignments(
        @PathVariable courseId: Long,
    ): Result<List<ExamVO>> {
        return courseService.getCourseAssignments(courseId)
    }

    // 导出班级完成情况
    @GetMapping("/assignment/export/{examId}")
    fun exportAssignmentStats(
        @PathVariable examId: Long,
        @RequestParam(defaultValue = "1") courseId: Long,
    ): ResponseEntity<ByteArrayResource> {
        return courseService.exportExamStats(examId,courseId)
    }

    // 获取考试统计数据
    @GetMapping("/stats/{examId}")
    fun getExamStats(@PathVariable examId: Long): Result<ExamCompletionStatsVO> {
        return courseService.getCourseStats(examId)
    }
}