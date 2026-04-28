package com.fish.kexieOnlineJudge.entity.dto.course

import java.io.Serializable

class StudentGradeDTO : Serializable{
    var userId: Long? = null
    var studentId:String? = null
    var userName:String? = null
    var courseName:String? = null
    var acSubmissions:Int? = null
    var totalSubmissions:Int? = null
    var acRate:Double? = null
}