package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementSaveReqVO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;

import java.util.List;

/**
 * 职位要求 Service 接口
 */
public interface JobRequirementService {

    /**
     * 获取所有职位要求
     */
    List<JobRequirementDO> getAllJobRequirements();

    /**
     * 分页查询职位要求（包含完整公司信息）
     */
    PageResult<JobRequirementWithCompanyDTO> getJobRequirementsWithFullCompanyPaginated(JobRequirementPageReqVO reqVO);

    /**
     * 根据ID获取职位要求（包含完整公司信息）
     */
    JobRequirementWithCompanyDTO getJobRequirementWithCompanyById(Integer jobId);

    /**
     * 根据公司ID获取职位要求
     */
    List<JobRequirementDO> getJobRequirementsByCompany(Integer companyId);

    /**
     * 创建职位要求
     */
    JobRequirementDO createJobRequirement(JobRequirementSaveReqVO reqVO);

    /**
     * 更新职位要求
     */
    JobRequirementDO updateJobRequirement(Integer jobId, JobRequirementSaveReqVO reqVO);

    /**
     * 删除职位要求
     */
    boolean deleteJobRequirement(Integer jobId);

    /**
     * 发布职位到WordPress
     */
    JobPublishResultDTO publishJobToWordpress(Integer jobId);
}
