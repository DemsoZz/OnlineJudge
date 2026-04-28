package com.fish.kexieOnlineJudge.entity.dto.course


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.io.Serializable
import java.time.LocalDateTime


class InsertCourseDTO: Serializable {
    var courseId: Long? = null
    @NotBlank(message = "班级名未填写")
    @Size(min = 1, max = 32, message = "班级名要求在1~32字符以内")
    val courseName:  String? = null
    @NotNull(message = "创建者ID未填写")
    val creatorId: Long? = null
}