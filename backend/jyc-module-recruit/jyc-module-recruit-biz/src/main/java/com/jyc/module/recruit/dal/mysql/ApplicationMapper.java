package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ApplicationResponse;
import com.jyc.module.recruit.dal.dataobject.ApplicationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 招聘申请 Mapper
 */
@Mapper
public interface ApplicationMapper extends BaseMapper<ApplicationDO> {

    /**
     * 分页查询招聘申请（带关联信息）
     * @param page 分页参数
     * @param req 查询条件
     * @return 分页结果
     */
    Page<ApplicationResponse> selectApplicationPage(Page<ApplicationResponse> page, @Param("req") ApplicationPageRequest req);

    /**
     * 根据ID查询招聘申请详情（带关联信息）
     * @param id 申请ID
     * @return 申请详情
     */
    ApplicationResponse selectByIdWithDetails(@Param("id") Integer id);

    /**
     * 根据简历ID查询已推荐的职位ID列表
     * @param resumeId 简历ID
     * @return 已推荐的职位ID列表
     */
    java.util.List<Integer> selectJobIdsByResumeId(@Param("resumeId") Integer resumeId);
}