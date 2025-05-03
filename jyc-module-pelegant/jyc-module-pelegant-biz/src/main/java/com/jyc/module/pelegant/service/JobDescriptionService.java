package com.jyc.module.pelegant.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.dto.request.JobDescriptionPageRequest;
import com.jyc.module.pelegant.controller.admin.dto.request.JobSearchRequest;
import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import java.util.List;

/**
 * 岗位要求 Service 接口
 */
public interface JobDescriptionService {

    /**
     * 创建岗位要求
     * @param jobDescription 岗位要求
     * @return 创建数量
     */
    int createJobDescription(JobDescriptionDO jobDescription);

    /**
     * 根据岗位ID查询岗位要求
     * @param positionId 岗位ID
     * @return 岗位要求列表
     */
    List<JobDescriptionDO> getJobDescriptionsByPositionId(Long positionId);

    /**
     * 根据岗位ID删除岗位要求
     * @param positionId 岗位ID
     * @return 删除数量
     */
    int deleteJobDescriptionsByPositionId(Long positionId);

    PageResult<JobDescriptionDO> list(JobDescriptionPageRequest request);

    /**
     * 根据ID获取岗位详情
     * @param id 岗位ID
     * @return 岗位详情
     */
    JobDescriptionDO getJobDescription(Integer id);

    /**
     * 更新岗位要求
     * @param jobDescription 岗位要求DO
     * @return 更新数量
     */
    int updateJobDescription(JobDescriptionDO jobDescription);

    /**
     *
     * @param request
     * @return
     */
    PageResult<JobSearchResponse> search(JobSearchRequest request);
}
