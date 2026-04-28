package com.fish.kexieOnlineJudge.mapper.account

import com.fish.kexieOnlineJudge.entity.dto.account.RegisterAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.account.UpdateAccountDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import com.mybatisflex.core.BaseMapper
import org.apache.ibatis.annotations.Delete
import org.apache.ibatis.annotations.Param
import org.apache.ibatis.annotations.Select
import org.apache.ibatis.annotations.Update

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface AccountMapper : BaseMapper<Account> {
    @Select("select * from oj_account where enabled = true and email = #{email}")
    fun getAccountByEmail(@Param("email") email: String): Account?
    @Update("update oj_account set role_id = #{roleId} where user_id = #{userId}")
    fun changeAccountRole(@Param("userId") userId: String, @Param("roleId") roleId: Long): Int
    @Select("select * from oj_account where enabled =true and user_id = #{userId}")
    fun getAccount(@Param("userId") userId: String): Account
    fun addAccount(registerAccountDTO: RegisterAccountDTO): Int
    fun updateAccount(updateAccountDTO: UpdateAccountDTO): Int

    @Select("select student_id from oj_account where course_id = #{courseId}")
    fun getCourseStudents(courseId: Long):List<String>

    @Select("select nickname from oj_account where user_id = #{userId}")
    fun getName(@Param("userId") userId: String):String

    @Update("update oj_account set course_id = null where user_id = #{userId}")
    fun deleteCourse(userId: Long): Int
}
