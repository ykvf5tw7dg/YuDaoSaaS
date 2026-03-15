package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dto.OperationResultDTO;

import java.util.List;

/**
 * 简历 Service 接口
 */
public interface ResumeService {

    /**
     * 获取所有简历
     */
    List<ResumeDO> getAllResumes();

    /**
     * 分页查询简历
     */
    PageResult<ResumeDO> getResumesPaginated(ResumePageRequest request);

    /**
     * 根据ID获取简历
     */
    ResumeDO getResumeById(Integer resumeId);

    /**
     * 更新简历
     */
    ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request);

    /**
     * 删除简历
     * @param resumeId 简历ID
     * @return 操作结果，包含成功/失败状态和错误信息
     */
    OperationResultDTO deleteResume(Integer resumeId);

    /**
     * 根据求职者ID列表查询关联的简历
     *
     * @param recruitUserIds 求职者ID列表
     * @return 简历列表
     */
    List<ResumeDO> getResumesByRecruitUserIds(List<Integer> recruitUserIds);
}
