package com.fish.kexieOnlineJudge.mapper.course

import com.fish.kexieOnlineJudge.entity.dto.course.InsertCourseDTO
import com.fish.kexieOnlineJudge.entity.dto.course.StudentGradeDTO
import com.fish.kexieOnlineJudge.entity.pojo.course.Course
import com.fish.kexieOnlineJudge.entity.vo.TopicDistributionVO
import com.fish.kexieOnlineJudge.entity.vo.TopicStatsVO
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Select

interface CourseMapper: BaseMapper<Course> {
    fun insertCourse(insertCourseDTO: InsertCourseDTO): Int

    @Insert("INSERT INTO oj_course_exam (course_id, exam_id) VALUES (#{courseId}, #{examId})")
    fun insertWorkbook(courseId: Long, examId: Long): Int

    @Select("SELECT exam_id FROM oj_course_exam WHERE course_id=#{courseId}")
    fun selectCourseExams(courseId: Long): List<Long>

    fun getTopicInfo(topicIds: List<Long>): List<TopicDistributionVO>

    fun getStudentStats(courseId: Long):List<StudentGradeDTO>
}