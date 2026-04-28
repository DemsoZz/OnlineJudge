package com.fish.kexieOnlineJudge.service.topic.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.topic.InsertTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.dto.topic.UpdateTopicSolutionDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.table.AccountTableDef.ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.topic.TopicSolution
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicSolutionTableDef.TOPIC_SOLUTION
import com.fish.kexieOnlineJudge.entity.vo.PreviewTopicSolution
import com.fish.kexieOnlineJudge.entity.vo.TopicSolutionVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.account.AccountMapper
import com.fish.kexieOnlineJudge.mapper.topic.TopicSolutionMapper
import com.fish.kexieOnlineJudge.service.like.LikeService
import com.fish.kexieOnlineJudge.service.topic.TopicSolutionCommentService
import com.fish.kexieOnlineJudge.service.topic.TopicSolutionService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.itextpdf.text.Chunk
import com.itextpdf.text.Document
import com.itextpdf.text.Element
import com.itextpdf.text.Font
import com.itextpdf.text.PageSize
import com.itextpdf.text.Paragraph
import com.itextpdf.text.Phrase
import com.itextpdf.text.Rectangle
import com.itextpdf.text.pdf.BaseFont
import com.itextpdf.text.pdf.PdfPCell
import com.itextpdf.text.pdf.PdfPTable
import com.itextpdf.text.pdf.PdfWriter
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.apache.commons.io.output.ByteArrayOutputStream
import org.springframework.core.io.ByteArrayResource
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.text.SimpleDateFormat
import java.util.Date

@Service
class TopicSolutionServiceImpl(
    val topicSolutionCommentService: TopicSolutionCommentService,
    val likeService: LikeService,
    private val accountMapper: AccountMapper
): ServiceImpl<TopicSolutionMapper, TopicSolution>(), TopicSolutionService {
    @Transactional
    override fun addSolution(solution: InsertTopicSolutionDTO): Result<*> {
        val id = SecurityUtil.getId()
        solution.userId = id
        val i = mapper.addSolution(solution)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


//    @Transactional
//    override fun updateSolution(updateTopicSolutionDTO: UpdateTopicSolutionDTO: Result<*> {
//        val id = SecurityUtil.getId()
//        updateTopicSolutionDTO.userId = id
//
//        val i = mapper!!.updateSolution(insertTopicSolutionDTO)
//        if (i > 0)
//            return success<Any>()
//        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
//    }

    @Transactional
    override fun updateSolution(updateTopicSolutionDTO: UpdateTopicSolutionDTO): Result<*> {
        val id = SecurityUtil.getId()
        updateTopicSolutionDTO.userId = id
        val i = mapper!!.updateSolution(updateTopicSolutionDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)

    }


    override fun getSolution(solutionId: Long?, pageNo: Int, pageSize: Int): Result<TopicSolutionVO> {
        solutionId?.let {
            val wrapper = QueryWrapper.create()
                .select(TOPIC_SOLUTION.SOLUTION_ID, TOPIC_SOLUTION.TITLE, TOPIC_SOLUTION.SOLUTION_CONTENT)
                .from(TOPIC_SOLUTION)
                .where(TOPIC_SOLUTION.SOLUTION_ID.eq(solutionId)).and(TOPIC_SOLUTION.ENABLED.eq(true))
            val topicSolution = mapper.selectOneByQuery(wrapper)
            // VO 多了个一级评论
            val topicSolutionVO = TopicSolutionVO()
            val data = topicSolutionCommentService.getFirstComment(solutionId, pageNo, pageSize)
            topicSolutionVO.comments?.let {
                topicSolutionVO.solutionId = topicSolution.solutionId
                topicSolutionVO.solutionContent = topicSolution.solutionContent
                topicSolutionVO.title = topicSolution.title
                topicSolutionVO.comments = data.data
                return success(topicSolutionVO)
            }
            throw ServiceException(ServiceExceptionEnum.NOT_FOUND)
        }
        throw ServiceException(ServiceExceptionEnum.KEY_ARGUMENT_NOT_INPUT)
    }

    override fun getAllSolutions(topicId: Long?, pageNo: Int, pageSize: Int, userId: Long, sortBy: String?): Result<Page<PreviewTopicSolution>> {
        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION.ALL_COLUMNS,ACCOUNT.AVATAR, ACCOUNT.NICKNAME)
            .from(TOPIC_SOLUTION)
            .leftJoin<QueryWrapper>(ACCOUNT)
            .on(TOPIC_SOLUTION.USER_ID.eq(ACCOUNT.USER_ID))
            .where(TOPIC_SOLUTION.TOPIC_ID.eq(topicId))
            .and(TOPIC_SOLUTION.ENABLED.eq(true))
        val solutions = mapper.paginateAs(Page.of(pageNo, pageSize), wrapper, PreviewTopicSolution::class.java)
        for ((_, previewTopicSolution) in solutions.records.withIndex()) {
            previewTopicSolution.likeNumber = topicSolutionCommentService.getSolutionLikeNumber(previewTopicSolution.solutionId!!)
            previewTopicSolution.commentNumber = topicSolutionCommentService.getCommentNumber(previewTopicSolution.solutionId)
            previewTopicSolution.isLiked = likeService.getSolutionIsLiked(previewTopicSolution.solutionId,userId)
        }

        // 根据排序需求对解决方案列表进行排序
        when (sortBy) {
            "like" -> solutions.records.sortByDescending { it.likeNumber }
            "comment" -> solutions.records.sortByDescending { it.commentNumber }
            else -> { } // 默认不排序，保持数据库查询顺序
        }

        solutions.records.sortByDescending { it.pined }

        // 构建分页对象并返回
        val sortedPage = Page(solutions.records,pageNo, pageSize, solutions.totalRow )

        return success(sortedPage)
    }

    @Transactional
    override fun getcount(topicId: Long): Result<*> {
        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION.ALL_COLUMNS)
            .from(TOPIC_SOLUTION)
            .where(TOPIC_SOLUTION.TOPIC_ID.eq(topicId))
            .and(TOPIC_SOLUTION.ENABLED.eq(true))

        val number = mapper.selectCountByQuery(wrapper)
        return success(number)

    }


    @Transactional
    override fun changeStatus(topicId: Long?, solutionId: Long?, action: Boolean): Result<*> {
        if (action) {
            val wrapper = QueryWrapper.create().select(TOPIC_SOLUTION.ALL_COLUMNS).from(TOPIC_SOLUTION)
                .where(TOPIC_SOLUTION.TOPIC_ID.eq(topicId)).and(TOPIC_SOLUTION.PINED.eq(true)).and(TOPIC_SOLUTION.ENABLED.eq(true))
            val i = mapper.selectCountByQuery(wrapper)
            if (i.toInt() != 0)
                throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
        }
        val update = UpdateChain.of(TopicSolution::class.java)
            .set(TopicSolution::enabled.column, action)
            .where(TopicSolution::solutionId eq solutionId)
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }




    override fun changePined(topicId: Long?, solutionId: Long?, action: Boolean): Result<*> {
        // 有置顶的情况下就不能置顶了
        if (action) {
            val wrapper = QueryWrapper.create().select(TOPIC_SOLUTION.ALL_COLUMNS).from(TOPIC_SOLUTION)
                .where(TOPIC_SOLUTION.TOPIC_ID.eq(topicId)).and(TOPIC_SOLUTION.PINED.eq(true)).and(TOPIC_SOLUTION.ENABLED.eq(true))
            // i是pin住的题目数量,只许为1
            val i = mapper.selectCountByQuery(wrapper)
            if (i.toInt() != 0)
                throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
        }
        val update = UpdateChain.of(TopicSolution::class.java)
            .set(TopicSolution::pined.column, action)
            .where(TopicSolution::solutionId eq solutionId)
            .and(TopicSolution::topicId eq topicId)
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    override fun exportSolutionPdf(solutionId: Long): ResponseEntity<ByteArrayResource> {
        try {
            // 1. 获取解决方案数据
            val solutionData = getSolutionDataById(solutionId)

            // 2. 生成PDF字节数组
            val pdfBytes = generatePdfContent(solutionData)

            // 3. 创建文件名
            val fileName = "solution-${solutionId}.pdf"

            // 4. 构建响应
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=$fileName")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(pdfBytes.size.toLong()) // 添加内容长度
                .body(ByteArrayResource(pdfBytes))

        } catch (e: Exception) {
            // 处理异常情况
            throw RuntimeException("导出解决方案PDF失败: ${e.message}", e)
        }
    }

    private fun getSolutionDataById(solutionId: Long): TopicSolution {
        val wrapper = QueryWrapper.create()
            .select(TOPIC_SOLUTION.SOLUTION_ID, TOPIC_SOLUTION.TITLE, TOPIC_SOLUTION.SOLUTION_CONTENT, TOPIC_SOLUTION.USER_ID, TOPIC_SOLUTION.CREATE_TIME)
            .from(TOPIC_SOLUTION)
            .where(TOPIC_SOLUTION.SOLUTION_ID.eq(solutionId)).and(TOPIC_SOLUTION.ENABLED.eq(true))
        val topicSolution = mapper.selectOneByQuery(wrapper)
        return topicSolution ?: throw RuntimeException("未找到解决方案: $solutionId")
    }

    private fun generatePdfContent(solutionData: TopicSolution): ByteArray {
        val byteArrayOutputStream = ByteArrayOutputStream()
        val document = Document(PageSize.A4, 50f, 50f, 50f, 50f)

        try {
            val writer = PdfWriter.getInstance(document, byteArrayOutputStream)
            document.open()

            val fontPath = "/app/fonts/simhei.ttf" // 容器内字体的绝对路径
            val baseFont = try {
                BaseFont.createFont(
                    fontPath,
                    BaseFont.IDENTITY_H,  // 必须：支持Unicode中文
                    BaseFont.EMBEDDED     // 必须：嵌入字体到PDF
                ).also {
                    println("中文字体加载成功：$fontPath")
                }
            } catch (e: Exception) {
                // 打印详细错误信息，包含路径和异常详情
                throw RuntimeException(
                    "无法加载中文字体，路径：$fontPath，错误原因：${e.message}",
                    e
                )
            }

            // 创建不同样式的字体（全部基于加载的中文字体）
            val normalFont = Font(baseFont, 12f)         // 正文
            val boldFont = Font(baseFont, 12f, Font.BOLD) // 粗体（表头、标题）
            val titleFont = Font(baseFont, 18f, Font.BOLD)

            // 添加标题（强制使用中文字体）
            val title = Paragraph("解决方案报告", titleFont)
            title.alignment = Element.ALIGN_CENTER
            title.spacingAfter = 20f
            document.add(title)

            // 添加信息表格（所有单元格强制使用中文字体）
            val infoTable = PdfPTable(2)
            infoTable.widthPercentage = 100f
            infoTable.setWidths(floatArrayOf(1f, 3f))

            // 表格内容（使用粗体和常规字体）
            addStyledTableRow(infoTable, "ID:", solutionData.solutionId.toString(), boldFont, normalFont)
            addStyledTableRow(infoTable, "标题:", solutionData.title ?: "无标题", boldFont, normalFont)
            addStyledTableRow(infoTable, "创建时间:", solutionData.createTime?.toString() ?: "未知", boldFont, normalFont)
            document.add(infoTable)
            document.add(Paragraph(" ", normalFont)) // 空行也用中文字体

            // 添加正文内容（强制使用中文字体）
            val content = solutionData.solutionContent ?: "无内容"
            val contentPara = Paragraph(content, normalFont)
            document.add(contentPara)

        } finally {
            if (document.isOpen) document.close()
        }

        val pdfBytes = byteArrayOutputStream.toByteArray()
        if (pdfBytes.isEmpty()) throw RuntimeException("生成的PDF为空")
        return pdfBytes
    }

    // 辅助方法：添加带样式的表格行（确保字体应用）
    private fun addStyledTableRow(table: PdfPTable, label: String, value: String, labelFont: Font, valueFont: Font) {
        val labelCell = PdfPCell(Phrase(label, labelFont))
        labelCell.border = Rectangle.NO_BORDER

        val valueCell = PdfPCell(Phrase(value, valueFont))
        valueCell.border = Rectangle.NO_BORDER

        table.addCell(labelCell)
        table.addCell(valueCell)
    }


    // 辅助方法：添加表格行
    private fun addTableRow(table: PdfPTable, label: String, value: String, labelFont: Font, valueFont: Font) {
        val labelCell = PdfPCell(Phrase(label, labelFont))
        labelCell.border = Rectangle.NO_BORDER
        labelCell.horizontalAlignment = Element.ALIGN_RIGHT
        labelCell.paddingRight = 10f

        val valueCell = PdfPCell(Phrase(value, valueFont))
        valueCell.border = Rectangle.NO_BORDER
        valueCell.horizontalAlignment = Element.ALIGN_LEFT

        table.addCell(labelCell)
        table.addCell(valueCell)
    }
}
