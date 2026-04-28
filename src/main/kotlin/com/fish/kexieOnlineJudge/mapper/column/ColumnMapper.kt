package com.fish.kexieOnlineJudge.mapper.column

import com.fish.kexieOnlineJudge.entity.dto.column.InsertColumnDTO
import com.fish.kexieOnlineJudge.entity.dto.column.UpdateColumnDTO
import com.fish.kexieOnlineJudge.entity.pojo.column.Column
import com.fish.kexieOnlineJudge.entity.vo.ColumnVO
import com.mybatisflex.core.BaseMapper
import com.mybatisflex.core.paginate.Page
import com.mybatisflex.core.query.QueryWrapper
import org.springframework.data.repository.query.Param

/**
 * 映射层。
 *
 * @author fish
 * @since 2023-11-14
 */
interface ColumnMapper: BaseMapper<Column> {
    fun updateInfo(column: UpdateColumnDTO): Int
    fun insertColumn(insertColumnDTO: InsertColumnDTO): Int
    // 分页查询主表ID
    fun selectColumnIds(
        @Param("offset") offset: Long,
        @Param("pageSize") pageSize: Int,
        @Param("orderBy") orderBy: String,
        @Param("pageSize") userRole: Int,
    ): List<Long>

    // 分页查询匹配关键字的 Column ID
    fun selectColumnIdsByKeyword(
        @Param("keyword") keyword: String,
        @Param("offset") offset: Long,
        @Param("pageSize") pageSize: Int,
        @Param("orderBy") orderBy: String
    ): List<Long>

    // 联查完整数据
    fun selectColumnsWithAssociations(
        @Param("ids") ids: List<Long>,
        @Param("orderBy") orderBy: String,
        @Param("userRole") userRole: Int
    ): List<ColumnVO>

    // 查询总数
    fun selectEnabledColumnCount(userRole: Int): Long

    fun selectCountByKeyword(@Param("keyword") keyword: String): Long

}
