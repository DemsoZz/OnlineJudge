package com.fish.kexieOnlineJudge.controller

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.account.LoginAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.account.PasswordDTO
import com.fish.kexieOnlineJudge.entity.dto.account.RegisterAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.account.UpdateAccountDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.service.account.AccountService
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.mybatisflex.core.paginate.Page
import io.lettuce.core.dynamic.annotation.Param
import jakarta.validation.Valid
import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Paths
import java.util.*
import kotlin.collections.HashMap
import kotlin.jvm.Throws
import kotlin.math.log

/**
 * @author BridgeFish
 * <div>用户相关的控制器</div>
 */
@RestController
class AccountController(val accountService: AccountService) {
    /**
     * 登陆接口
     * @param loginAccountDTO 专用于登录的用户传输对象，特点在于内部只有且只校验邮箱和密码是否有效
     * @return 用户基本信息(不包含敏感信息)和token,后续访问接口需要携带token
     */
    @PostMapping("/login")
    fun login(@RequestBody @Valid loginAccountDTO: LoginAccountDTO?): Result<HashMap<String, Any>> {
        return accountService.login(loginAccountDTO!!)
    }

    /**
     * 注册接口
     * @param registerAccountDTO 必填email、password和nickname(并且校验是否为空),其他作为选填。
     * @return 响应code为200表示注册成功，否则响应其他信息
     */
    @PostMapping("/register")
    fun register(@RequestBody @Valid registerAccountDTO: RegisterAccountDTO?): Result<*> {
        return accountService.register(registerAccountDTO!!)
    }

    //根据用户名查信息
    @PostMapping("/getAccount")
    fun getAccount(@RequestBody request: Account): Result<*> {
        val nickname = request.nickname
        return accountService.getAccount(nickname!!);

    }

//    // 本地存储图片
//    @PostMapping("/upload")
//    @Throws
//    fun avatar (@RequestParam("file") file:MultipartFile):Result<*>{
//        val originalFilename = file.getOriginalFilename()
//        val filename= UUID.randomUUID().toString()+ originalFilename?.let { originalFilename.substring(it.lastIndexOf(".")) }
//        file.transferTo( File("D:\\koj_like\\avatar\\"+filename))
//        val avatarPath="D:\\koj_like\\avatar\\"+filename
//        return accountService.avatar(avatarPath!!)
//    }

    @Value("\${app.file.avatar-dir}")
    lateinit var avatarDir: String

    @Value("\${app.file.base-url}")
    lateinit var baseUrl: String

    @PostMapping("/upload")
    @Throws
    fun avatar(@RequestParam("file") file: MultipartFile): Result<*> {
        // 确保目录存在
        val uploadPath = Paths.get(avatarDir)
        Files.createDirectories(uploadPath)

        val originalFilename = file.originalFilename
        val extension = originalFilename?.substringAfterLast(".", "")
        val filename = "${UUID.randomUUID()}.${extension ?: "png"}"

        val filePath = uploadPath.resolve(filename)
        file.transferTo(filePath.toFile())

        // 返回可访问的URL而不是服务器路径
        val avatarUrl = "$baseUrl$filename"
        return accountService.avatar(avatarUrl)
    }

    /**
     * 更新用户信息,由用户自己发出才有效
     * @return 响应code为200表示请求成功
     */
    @PutMapping("/user/update")
    fun updateAccountInformation(@RequestBody @Valid updateAccountDTO: UpdateAccountDTO?): Result<*> {
        return accountService.updateAccountInformation(updateAccountDTO!!)
    }

    @PutMapping("/user/changePassword")
    fun changePassword(@RequestBody @Valid passwordDTO: PasswordDTO): Result<*> {

        return accountService.changePassword(passwordDTO)
    }

    /**
     * 改变用户状态（禁用或启用）
     * @param userId 要删除的用户id
     * @return 响应code为200表示请求成功
     */
    @PutMapping("/admin/changeStatus")
    fun changeStatus(
        @RequestParam userId: String?,
        @RequestParam(defaultValue = "false", required = false) action: Boolean?
    ): Result<*> {
        return accountService.changeStatus(userId!!, action!!)
    }

    /**
     *
     * 获取所用用户
     * @param operate 获取普通用户或管理员通过该字段值决定
     * @return 用户信息,含敏感信息。仅开放给管理员
     */
    @GetMapping("/admin/gets")
    fun getAccounts(
        @RequestParam(defaultValue = "0") operate: String,
        @RequestParam(defaultValue = "1", required = false) pageNo: Int?,
        @RequestParam(defaultValue = "20", required = false) pageSize: Int?
    ): Result<Page<Account>> {
        if ("0" == operate)
            return accountService.getAccounts(pageNo!!, pageSize!!)
        else if ("1" == operate)
            return accountService.getAdmins(pageNo!!, pageSize!!)
        throw ServiceException(ServiceExceptionEnum.SELECT_NOT_IN)
    }

    // 获取所有用户以及id(用于@用户)
    @GetMapping("/user/allgets")
    fun allgets():Result<*> =accountService.allgets()

    /**
     *
     * 切换用户身份
     * @param userId 要切换的用户id
     * @param roleId 预期的身份id
     * @return 响应code为200表示请求成功
     */
    @PutMapping("/admin/changeRole/{userId}/{roleId}")
    fun changeAccountRole(
        @PathVariable userId: String?,
        @PathVariable roleId: Long?
    ): Result<*> {
        return accountService.changeAccountRole(userId!!, roleId!!)
    }

    //获取一些数据
    @GetMapping("/card/get")
    fun getCards():Result<*> {
        return accountService.getCards()
    }
}
