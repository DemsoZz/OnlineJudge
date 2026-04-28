package com.fish.kexieOnlineJudge.service.course

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.course.InsertCourseDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import com.fish.kexieOnlineJudge.entity.pojo.course.Course
import com.fish.kexieOnlineJudge.entity.vo.ExamCompletionStatsVO
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.mybatisflex.core.service.IService
import org.springframework.core.io.ByteArrayResource
import org.springframework.http.ResponseEntity

interface CourseService: IService<Course> {
    fun addCourse(insertCourseDTO: InsertCourseDTO): Result<*>
    fun updateCourseInAccount(courseId:Long): Result<*>
    fun deleteCourseInAccount(userId:Long): Result<*>
    fun addWorkbook(courseId: Long,insertExamDTO: InsertExamDTO): Result<*>
    fun getTeacherCourses(teacherId: Long): Result<List<Course>>
    fun getStudentCourses(studentId: Long): Result<List<Course>>
    fun getCourseStudents(courseId: Long): Result<List<String>>
    fun getCourseAssignments(courseId: Long): Result<List<ExamVO>>
    fun exportExamStats(examId: Long,courseId: Long): ResponseEntity<ByteArrayResource>
    fun getCourseStats(examId: Long): Result<ExamCompletionStatsVO>
}