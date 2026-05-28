package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementSaveReqVO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.controller.admin.dto.response.ImportJobResult;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.dto.OperationResultDTO;

import org.springframework.web.multipart.MultipartFile;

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
     * 根据ID获取职位要求
     * @param jobId 职位要求ID
     * @return 职位要求实体
     */
    JobRequirementDO getJobRequirementById(Integer jobId);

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
     * @param jobId 职位ID
     * @return 操作结果，包含成功/失败状态和错误信息
     */
    OperationResultDTO deleteJobRequirement(Integer jobId);

    /**
     * 修改发布状态
     * @param jobId 职位ID
     * @param publishStatus 发布状态：0-未发布，1-待审核，2-已发布
     * @return 是否成功
     */
    boolean updatePublishStatus(Integer jobId, Integer publishStatus);

    /**
     * 发布职位
     * @param jobId 职位ID
     * @param publishType 发布类型：1-修改发布状态为已发布，2-发布到WordPress
     * @return 发布结果
     */
    JobPublishResultDTO publish(Integer jobId, Integer publishType);

    /**
     * 取消发布职位
     * @param jobId 职位id
     * @return 取消结果
     */
    JobPublishResultDTO unpublish(Integer jobId);

    /**
     * 更新职位标签
     * @param jobId 职位ID
     * @param tagIds 标签ID列表（最多5个）
     */
    void updateJobTags(Integer jobId, List<Long> tagIds);

    /**
     * 获取职位的标签ID列表
     * @param jobId 职位ID
     * @return 标签ID列表
     */
    List<Long> getJobTagIds(Integer jobId);

    /**
     * 从Excel文件批量导入岗位
     * 每个Excel多行，每个文件并发处理，单行失败不阻塞其他行
     * @param files Excel文件列表
     * @param companyInfoId 公司信息ID
     * @return 导入结果列表，每条对应Excel中的一行
     */
    List<ImportJobResult> importJobsFromExcel(List<MultipartFile> files, Integer companyInfoId);
}
