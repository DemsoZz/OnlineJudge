package com.fish.kexieOnlineJudge.service.account.impl

import com.fish.kexieOnlineJudge.common.Result
import com.fish.kexieOnlineJudge.entity.dto.account.LoginAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.account.PasswordDTO
import com.fish.kexieOnlineJudge.entity.dto.account.RegisterAccountDTO
import com.fish.kexieOnlineJudge.entity.dto.account.UpdateAccountDTO
import com.fish.kexieOnlineJudge.entity.pojo.account.Account
import com.fish.kexieOnlineJudge.entity.pojo.account.table.AccountTableDef.ACCOUNT
import com.fish.kexieOnlineJudge.entity.pojo.exam.table.ExamTableDef.EXAM
import com.fish.kexieOnlineJudge.entity.pojo.rankingList.table.SubmissionTableDef.SUBMISSION
import com.fish.kexieOnlineJudge.entity.pojo.topic.table.TopicTableDef.TOPIC
import com.fish.kexieOnlineJudge.entity.vo.AccountVO
import com.fish.kexieOnlineJudge.exception.ServiceException
import com.fish.kexieOnlineJudge.exception.ServiceExceptionEnum
import com.fish.kexieOnlineJudge.mapper.account.AccountMapper
import com.fish.kexieOnlineJudge.security.LoginAccount
import com.fish.kexieOnlineJudge.service.account.AccountService
import com.fish.kexieOnlineJudge.utils.RedisUtil
import com.fish.kexieOnlineJudge.utils.ResultUtil.success
import com.fish.kexieOnlineJudge.utils.SecurityUtil
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import com.mybatisflex.core.update.UpdateChain
import com.mybatisflex.kotlin.extensions.kproperty.column
import com.mybatisflex.kotlin.extensions.kproperty.eq
import com.mybatisflex.spring.service.impl.ServiceImpl
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
 class AccountServiceImpl(
    val authenticationManager: AuthenticationManager,
    val passwordEncoder: PasswordEncoder,
    val jwtUtil: com.fish.kexieOnlineJudge.utils.JwtUtil,
    val redisUtil: RedisUtil
) : ServiceImpl<AccountMapper, Account>(), AccountService {
    @Value("\${jwt.year}")
    private val year: String? = null
    override fun login(loginAccountDTO: LoginAccountDTO): Result<HashMap<String, Any>> {
        //通过UsernamePasswordAuthenticationToken获取用户名和密码
        val authenticationToken = UsernamePasswordAuthenticationToken(loginAccountDTO.email, loginAccountDTO.password)
        //AuthenticationManager委托机制对authenticationToken 进行用户认证
        val authentication = authenticationManager.authenticate(authenticationToken)
        authentication?.let {
            //如果认证通过，拿到这个当前登录用户信息
            val principal = authentication.principal as LoginAccount
            val redisKey = makeKey(principal.account.userId!!, principal.account.nickname!!)
            val token = jwtUtil.createToken(redisKey)
            val map = HashMap<String, Any>()
            map["Authorization"] = token
            map["account"] = AccountVO(principal.account)
            redisUtil.set(redisKey, principal)
            return success(map)
        }
        throw ServiceException(ServiceExceptionEnum.ACCOUNT_NOT_FOUND)
    }

    @Transactional
    override fun register(registerAccountDTO: RegisterAccountDTO): Result<*> {
        registerAccountDTO.password = passwordEncoder.encode(registerAccountDTO.password)
        mapper!!.addAccount(registerAccountDTO)
        return success<Any>()
    }

    @Transactional
    override fun getAccount(nickname: String): Result<*> {
        val wrapper= QueryWrapper.create().select(ACCOUNT.USER_ID, ACCOUNT.ROLE_ID, ACCOUNT.AVATAR, ACCOUNT.USERNAME,
            ACCOUNT.STUDENT_ID, ACCOUNT.GENDER, ACCOUNT.SPECIALTY, ACCOUNT.NICKNAME,
            ACCOUNT.EMAIL, ACCOUNT.QQ, ACCOUNT.GITHUB_ADDRESS, ACCOUNT.BLOG_ADDRESS)
            .from(ACCOUNT)
            .where(ACCOUNT.NICKNAME.eq(nickname))
        val account =mapper!!.selectOneByQuery(wrapper)

        account?.let {
            return success(account)
        }
        throw ServiceException(ServiceExceptionEnum.NOT_FOUND)



    }

    @Transactional
    override fun updateAccountInformation(updateAccountDTO: UpdateAccountDTO): Result<*> {
        val id = SecurityUtil.getId()
        updateAccountDTO.userId = id
        val i = mapper!!.updateAccount(updateAccountDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun avatar(avatarPath: String): Result<*> {
        val id = SecurityUtil.getId()
        val updateAccountDTO=UpdateAccountDTO(avatarPath)
        updateAccountDTO.userId = id
        val i = mapper!!.updateAccount(updateAccountDTO)
        if (i > 0)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)


    }

    override fun allgets(): Result<*> {
        val wrapper = QueryWrapper.create()
            .select(ACCOUNT.USER_ID, ACCOUNT.NICKNAME)
            .from(ACCOUNT)
        val result = mapper.selectListByQuery(wrapper)
        return  success(result)
    }


    override fun getAccounts(pageNo: Int, pageSize: Int): Result<Page<Account>> {
        val wrapper = QueryWrapper.create().select(ACCOUNT.USER_ID, ACCOUNT.ROLE_ID, ACCOUNT.AVATAR, ACCOUNT.USERNAME,
                ACCOUNT.STUDENT_ID, ACCOUNT.GENDER, ACCOUNT.SPECIALTY, ACCOUNT.NICKNAME,
                ACCOUNT.EMAIL, ACCOUNT.QQ, ACCOUNT.GITHUB_ADDRESS, ACCOUNT.BLOG_ADDRESS, ACCOUNT.ENABLED)
            .from(ACCOUNT)
            .where(ACCOUNT.ROLE_ID.eq(2))
        val accountPage = mapper.paginate(Page.of(pageNo, pageSize), wrapper)
        return success(accountPage)
    }
    override fun getAdmins(pageNo: Int, pageSize: Int): Result<Page<Account>> {
        val wrapper = QueryWrapper.create().select(ACCOUNT.USER_ID, ACCOUNT.ROLE_ID, ACCOUNT.AVATAR, ACCOUNT.USERNAME,
                ACCOUNT.STUDENT_ID, ACCOUNT.GENDER, ACCOUNT.SPECIALTY, ACCOUNT.NICKNAME,
                ACCOUNT.EMAIL, ACCOUNT.QQ, ACCOUNT.GITHUB_ADDRESS, ACCOUNT.BLOG_ADDRESS, ACCOUNT.ENABLED)
            .from(ACCOUNT)
            .where(ACCOUNT.ROLE_ID.eq(1))
        val accountPage = mapper.paginate(Page.of(pageNo, pageSize), wrapper)
        return success(accountPage)
    }

    @Transactional
    override fun changeAccountRole(userId: String, roleId: Long): Result<*> {
        if (roleId == 1L)
            throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
        if (checkRole(userId, roleId))
            throw ServiceException(ServiceExceptionEnum.INSUFFICIENT_PERMISSIONS)
        val i = mapper!!.changeAccountRole(userId, roleId)
        return if (i > 0) success<Any>() else throw ServiceException(
            ServiceExceptionEnum.OPERATE_ERROR
        )
    }

    @Transactional
    override fun changeStatus(userId: String, action: Boolean): Result<*> {
        val account = mapper.selectOneById(userId)
        val loginAccount = SecurityContextHolder.getContext().authentication.principal as LoginAccount
        if (loginAccount.account.roleId!! > account.roleId!!)
            throw ServiceException(ServiceExceptionEnum.INSUFFICIENT_PERMISSIONS)
        val update = UpdateChain.of(Account::class.java)
            .set(Account::enabled.column, action)
            .where(Account::userId eq userId)
            .update()
        if (update)
            return success<Any>()
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }

    @Transactional
    override fun changePassword(passwordDTO: PasswordDTO): Result<*> {
        val id = SecurityUtil.getId()
        val account = mapper.getAccount(id)
        val matches = passwordEncoder.matches(passwordDTO.oldPwd!!, account.password)
        if (matches) {
            val update = UpdateChain.of(Account::class.java)
                .set(Account::password.column, passwordEncoder.encode(passwordDTO.newPwd)).where(Account::userId eq id).update()
            if (update) {
                redisUtil.remove(makeKey(id, account.nickname!!))
                return success<Any>()
            }
        }
        throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
    }


    protected fun makeKey(userId: String, nickname: String): String {
        return nickname + "_" + userId + "_" + year
    }

    /**
     * <div>判断当前用户是否有足够权限</div>
     * @param userId 用户id
     * @param roleId 角色id
     * @return 是否有足够权限
     */
    protected fun checkRole(userId: String, roleId: Long?): Boolean {
        val authentication = SecurityContextHolder.getContext().authentication
        val id = authentication.credentials as String
        val loginAccount = authentication.principal as LoginAccount
        if (id == userId)
            throw ServiceException(ServiceExceptionEnum.OPERATE_ERROR)
        val loginAccountRoleId = loginAccount.account.roleId!!
        val account = mapper!!.getAccount(userId)
        return if (Objects.isNull(roleId) && !Objects.isNull(account.roleId!!))
            loginAccountRoleId > account.roleId
        else loginAccountRoleId > roleId!!
    }

    override fun getCards(): Result<*> {
        val userCount = mapper.selectCountByQuery( QueryWrapper.create()
            .select(ACCOUNT.USER_ID)
            .from(ACCOUNT))
        val topicCount = mapper.selectCountByQuery(QueryWrapper.create()
            .select(TOPIC.TOPIC_ID)
            .from(TOPIC))
        val examCount = mapper.selectCountByQuery(QueryWrapper.create()
            .select(EXAM.EXAM_ID)
            .from(EXAM))
        val submissionCount = mapper.selectCountByQuery(QueryWrapper.create()
            .select(SUBMISSION.SUBMISSION_ID)
            .from(SUBMISSION))
        val data = mapOf(
            "userCount" to userCount,
            "topicCount" to topicCount,
            "examCount" to examCount,
            "submissionCount" to submissionCount
        )
        return success (data)
    }
}
