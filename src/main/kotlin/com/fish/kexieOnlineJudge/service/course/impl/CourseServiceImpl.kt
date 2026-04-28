package com.fish.kexieOnlineJudge.service.course.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.course.InsertCourseDTO
import com.fish.kexieOnlineJudge.entity.dto.course.StudentGradeDTO
import com.fish.kexieOnlineJudge.entity.dto.exam.InsertExamDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import com.fish.kexieOnlineJudge.entity.pojo.account.table.AccountTableDef.ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.course.Course
import com.fish.kexieOnlineJudge.entity.pojo.course.table.CourseTableDef.COURSE
import com.fish.kexieOnlineJudge.entity.vo.ExamCompletionStatsVO
import com.fish.kexieOnlineJudge.entity.vo.ExamVO
import com.fish.kexieOnlineJudge.entity.vo.TopicDistributionVO
import com.fish.kexieOnlineJudge.entity.vo.TopicStatsVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.account.AccountMapper
import com.fish.kexieOnlineJudge.mapper.course.CourseMapper
import com.fish.kexieOnlineJudge.mapper.exam.ExamMapper
import com.fish.kexieOnlineJudge.mapper.ranking.SubmissionMapper
import com.fish.kexieOnlineJudge.service.course.CourseService
import com.fish.kexieOnlineJudge.service.exam.ExamTopicService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.springframework.core.io.ByteArrayResource
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import java.io.ByteArrayOutputStream

@Service
class CourseServiceImpl(
    val examMapper: ExamMapper,
    private val accountMapper: AccountMapper,
    private val submissionMapper: SubmissionMapper,
    private val courseMapper: CourseMapper,
    private val examTopicService: ExamTopicService,
): ServiceImpl<CourseMapper, Course>(), CourseService {

    override fun addCourse(insertCourseDTO: InsertCourseDTO): Result<*> {
        val i = mapper.insertCourse(insertCourseDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun updateCourseInAccount(courseId: Long): Result<*> {
        val id = SecurityUtil.getId()
        val update = UpdateChain.of(Account::class.java)
            .set(Account::courseId.column, courseId)
            .where(Account::userId.eq(id))
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun deleteCourseInAccount(userId: Long): Result<*> {
        val i = accountMapper.deleteCourse(userId)
        if(i>0){
            return success<Any>()
        }
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun addWorkbook(courseId: Long, insertExamDTO: InsertExamDTO): Result<*> {
        val examId = examMapper.insertExamDTO(insertExamDTO)
        val res =  examTopicService.addTopicsToExam(insertExamDTO.examId!!,insertExamDTO.topicVOS!!)
        if(examId > 0&&res.code==200){
            val i = mapper.insertWorkbook(courseId, insertExamDTO.examId!!)
            if (i > 0){
                return success<Any>()
            }
        }
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun getTeacherCourses(teacherId: Long): Result<List<Course>> {
        val wrapper = QueryWrapper.create()
            .select(COURSE.COURSE_ID, COURSE.COURSE_NAME)
            .from(COURSE)
            .where (COURSE.CREATOR_ID.eq(teacherId))
        val courses =  mapper.selectListByQuery(wrapper)
        return success(courses)
    }

    override fun getStudentCourses(studentId: Long): Result<List<Course>> {
        val wrapperId = QueryWrapper.create()
            .select(ACCOUNT.COURSE_ID)
            .from(ACCOUNT)
            .where(ACCOUNT.USER_ID.eq(studentId))
        val courseId = mapper.selectOneByQuery(wrapperId)
        val wrapper = QueryWrapper.create()
            .select(COURSE.COURSE_ID, COURSE.COURSE_NAME,COURSE.CREATOR_ID)
            .from(COURSE)
            .where(COURSE.COURSE_ID.eq(courseId.courseId))
        val course = mapper.selectListByQuery(wrapper)
        return success(course)
    }

    override fun getCourseStudents(courseId: Long): Result<List<String>> {
        val students = accountMapper.getCourseStudents(courseId)
        return success(students)
    }

    override fun getCourseAssignments(courseId: Long): Result<List<ExamVO>> {
        val examIds = mapper.selectCourseExams(courseId)
        if(examIds.isEmpty()){
            throw ServiceException(ServiceExceptionEnum.NOT_FOUND)
        }
        val assignments = examMapper.selectExamsWithAssociations(examIds,"e.exam_id DESC", userRole = 2)
        return success(assignments)
    }

    override fun exportExamStats(
        examId: Long,
        courseId: Long
    ): ResponseEntity<ByteArrayResource> {

        val excelBytes=exportAssignmentGrades(courseId, examId)

        val fileName = "grades-exam-$examId-class$courseId.xlsx"

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=$fileName")
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(ByteArrayResource(excelBytes))
    }

    override fun getCourseStats(examId: Long): Result<ExamCompletionStatsVO> {
        val examSubmissionsStats = submissionMapper.selectUserStatsByExamId(examId)
        if(examSubmissionsStats.isEmpty()){
            throw ServiceException(ServiceExceptionEnum.NOT_FOUND)
        }
        val topicIds = examMapper.selectTopicsByExamId(examId)
        val topicStats = submissionMapper.selectUserStatsByTopicIds(examId, topicIds)

        val examCompletionStats = ExamCompletionStatsVO().apply {
            this.examId = examId.toString()
            this.acAvgCount = examSubmissionsStats.map { it.acSubmissions }.average()
            this.highestAc = examSubmissionsStats.maxOfOrNull { it.acSubmissions } ?: 0
            this.lowestAc = examSubmissionsStats.minOfOrNull { it.acSubmissions } ?: 0
            this.participateCont = examSubmissionsStats.size
            this.totalTopics = topicStats.size
            this.topicDistribution = getTopicDistribution(topicIds,topicStats)
        }
        return success(examCompletionStats)
    }

    private fun getTopicDistribution(topicIds: List<Long>, topicStats: List<TopicStatsVO>):List<TopicDistributionVO> {
        val topicDistribution = mapper.getTopicInfo(topicIds)
        return topicDistribution.map { stats ->
            val info = topicStats.find { it.topicId.toString() == stats.topicId }
            TopicDistributionVO().apply {
                this.topicId = stats.topicId
                this.topicName = stats.topicName
                this.topicDifficulty = stats.topicDifficulty
                this.acCount = info?.acSubmissions?:0
                this.totalSubmissions = info?.totalSubmissions?:0
                this.acRate = if(acCount==0)0.0 else acCount!!.toDouble()/totalSubmissions!!
            }
        }
    }

    private fun exportAssignmentGrades(courseId: Long, examId: Long): ByteArray {
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("成绩单")

            // 创建表头
            createHeaderRow(sheet)

            // 获取数据并填充
            val grades = getStudentGrades(courseId, examId)
            fillDataRows(sheet, grades)

            // 写入字节数组
            return convertWorkbookToBytes(workbook)
        }
    }

    private fun createHeaderRow(sheet: Sheet) {
        val headerRow = sheet.createRow(0)
        val headers = arrayOf("学号", "姓名", "班级", "完成题数", "总提交次数","解题效率")

        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)

            // 设置样式
            val style = sheet.workbook.createCellStyle()
            val font = sheet.workbook.createFont()
            font.bold = true
            style.setFont(font)
            cell.cellStyle = style
        }
    }

    private fun getStudentGrades(courseId: Long, examId: Long): List<StudentGradeDTO> {
        val examSubmissionsStats = submissionMapper.selectUserStatsByExamId(examId)
        val studentStats = courseMapper.getStudentStats(courseId)
        return studentStats.map { stats ->
            val score = examSubmissionsStats.find { it.userId == stats.userId }
            StudentGradeDTO().apply {
                this.userId = stats.userId
                this.studentId = stats.studentId
                this.courseName = stats.courseName
                this.acSubmissions = score?.acSubmissions?:0
                this.totalSubmissions = score?.totalSubmissions?:0
                this.acRate = if(acSubmissions==0)0.0 else acSubmissions!!.toDouble()/totalSubmissions!!
            }
        }
    }

    private fun fillDataRows(sheet: Sheet, grades: List<StudentGradeDTO>) {
        var rowNum = 1
        grades.forEach { grade ->
            val row = sheet.createRow(rowNum++)
            val account = accountMapper.selectOneByQuery(QueryWrapper.create()
                .select(ACCOUNT.NICKNAME)
                .from(ACCOUNT)
                .where(ACCOUNT.USER_ID.eq(grade.userId)))

            row.createCell(0).setCellValue(grade.studentId)
            row.createCell(1).setCellValue(account.nickname.toString())
            row.createCell(2).setCellValue(grade.courseName.toString())
            row.createCell(3).setCellValue(grade.acSubmissions.toString())
            row.createCell(4).setCellValue(grade.totalSubmissions.toString())
            row.createCell(5).setCellValue((String.format("%.2f",(grade.acRate?.times(100))) + "%"))
        }
        // 自动调整列宽
        setManualColumnWidths(sheet)
    }

    private fun setManualColumnWidths(sheet: Sheet) {
        // 设置合适的列宽（单位：字符数 * 256）
        sheet.setColumnWidth(0, 15 * 256)  // 学号
        sheet.setColumnWidth(1, 10 * 256)  // 姓名
        sheet.setColumnWidth(2, 15 * 256)  // 班级
        sheet.setColumnWidth(3, 12 * 256)  // 完成题数
        sheet.setColumnWidth(4, 12 * 256)  // 总提交次数
        sheet.setColumnWidth(5, 12 * 256)  // 解题效率
    }

    private fun convertWorkbookToBytes(workbook: XSSFWorkbook): ByteArray {
        ByteArrayOutputStream().use { bos ->
            workbook.write(bos)
            return bos.toByteArray()
        }
    }

}