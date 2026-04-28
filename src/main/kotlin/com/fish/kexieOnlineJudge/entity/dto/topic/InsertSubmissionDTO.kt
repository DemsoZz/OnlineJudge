package com.fish.kexieOnlineJudge.entity.dto.topic

import com.fish.kexieOnlineJudge.entity.dto.example.InsertExampleDTO
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import java.io.Serializable
import java.time.LocalDateTime

class InsertSubmissionDTO: Serializable {
    val topicId: Long? = null
    @NotBlank(message = "上传人id不能为空")
    val userId: String? = null
    val examId: Long? = null
    val status: String? = null
    val submitTime: LocalDateTime? = LocalDateTime.now()
}