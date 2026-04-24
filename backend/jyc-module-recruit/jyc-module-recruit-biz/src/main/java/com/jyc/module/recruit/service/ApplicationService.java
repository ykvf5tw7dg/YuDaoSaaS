package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ApplicationResponse;
import com.jyc.module.recruit.dal.dataobject.ApplicationDO;

/**
 * 招聘申请 Service
 */
public interface ApplicationService {

    /**
     * 分页查询招聘申请
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResult<ApplicationResponse> getApplicationPage(ApplicationPageRequest request);

    /**
     * 创建招聘申请（推荐简历到职位）
     *
     * @param request 创建请求
     * @return 申请ID
     */
    Integer createApplication(ApplicationCreateRequest request);

    /**
     * 根据ID获取招聘申请详情
     *
     * @param id 申请ID
     * @return 申请详情
     */
    ApplicationResponse getApplicationById(Integer id);

    /**
     * 根据简历ID查询已推荐的职位ID列表
     *
     * @param resumeId 简历ID
     * @return 已推荐的职位ID列表
     */
    java.util.List<Integer> getRecommendedJobIds(Integer resumeId);

    /**
     * 审核通过
     *
     * @param id 申请ID
     * @param remark 备注
     * @return 是否成功
     */
    boolean approve(Integer id, String remark);

    /**
     * 审核拒绝
     *
     * @param id 申请ID
     * @param remark 备注
     * @return 是否成功
     */
    boolean reject(Integer id, String remark);

    /**
     * 撤销申请
     *
     * @param id 申请ID
     * @return 是否成功
     */
    boolean cancel(Integer id);

    /**
     * 删除申请
     *
     * @param id 申请ID
     * @return 是否成功
     */
    boolean delete(Integer id);
}