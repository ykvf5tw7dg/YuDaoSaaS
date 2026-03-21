package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.UserCompanyResponse;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;

/**
 * 用户-公司关联 Service 接口
 */
public interface UserCompanyService {

    /**
     * 获取公司成员列表（分页）
     *
     * @param companyId 公司ID
     * @param request   分页请求
     * @return 成员列表
     */
    PageResult<UserCompanyResponse> getMembersByCompanyId(Integer companyId, UserCompanyPageRequest request);

    /**
     * 添加成员
     *
     * @param request 创建请求
     */
    void addMember(UserCompanyCreateRequest request);

    /**
     * 解除成员绑定
     *
     * @param userId    用户ID
     * @param companyId 公司ID
     */
    void removeMember(Integer userId, Integer companyId);

    /**
     * 搜索可添加的用户（排除已关联的用户）
     *
     * @param keyword   搜索关键词（用户名/手机号/邮箱）
     * @param companyId 公司ID
     * @param pageNo    页码
     * @param pageSize  每页大小
     * @return 用户列表
     */
    PageResult<JobSeekerDO> searchUsers(String keyword, Integer companyId, Integer pageNo, Integer pageSize);
}