package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.UserCompanyDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户-公司关联 Mapper
 */
@Mapper
public interface UserCompanyMapper extends BaseMapper<UserCompanyDO> {

    /**
     * 根据公司ID查询成员列表
     *
     * @param companyId 公司ID
     * @return 成员列表
     */
    List<UserCompanyDO> selectByCompanyId(@Param("companyId") Integer companyId);

    /**
     * 根据用户ID查询关联公司列表
     *
     * @param userId 用户ID
     * @return 关联公司列表
     */
    List<UserCompanyDO> selectByUserId(@Param("userId") Integer userId);

    /**
     * 根据用户ID和公司ID查询关联记录
     *
     * @param userId    用户ID
     * @param companyId 公司ID
     * @return 关联记录
     */
    UserCompanyDO selectByUserIdAndCompanyId(@Param("userId") Integer userId, @Param("companyId") Integer companyId);

    /**
     * 软删除用户-公司关联记录
     *
     * @param userId    用户ID
     * @param companyId 公司ID
     * @return 影响行数
     */
    int deleteByUserIdAndCompanyId(@Param("userId") Integer userId, @Param("companyId") Integer companyId);

    /**
     * 检查用户是否已关联公司
     *
     * @param userId    用户ID
     * @param companyId 公司ID
     * @return 是否存在关联
     */
    boolean existsByUserIdAndCompanyId(@Param("userId") Integer userId, @Param("companyId") Integer companyId);
}