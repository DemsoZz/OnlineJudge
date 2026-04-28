package com.fish.kexieOnlineJudge.entity.dto.topic

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.springframework.web.multipart.MultipartFile
import java.io.Serializable

class InsertTopicSolutionCommentDTO: Serializable {
    @NotBlank(message = "用户id不能为空")
    var userId: String? = null
    var upId:Long? = null
    var atId:Long? = null
    @NotNull(message = "题解id不能为空")
    var solutionId: Long? = null
    var filePath: String? = null
    var parentId: Long? = null
    @NotBlank(message = "评论内容不能为空")
    val commentContent: String? = null
}