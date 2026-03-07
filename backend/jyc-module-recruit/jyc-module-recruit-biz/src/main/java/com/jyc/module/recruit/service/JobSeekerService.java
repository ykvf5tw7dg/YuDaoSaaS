package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.UserPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserSendMessageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.JobSeekerWithResumeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.UserResponse;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;

import java.util.List;

/**
 * 求职者 Service 接口
 */
public interface JobSeekerService {

    /**
     * 获取所有求职者
     */
    List<JobSeekerDO> getAllUsers();

    /**
     * 分页查询求职者（包含简历信息）
     */
    PageResult<JobSeekerWithResumeResponse> getUsersPaginated(UserPageRequest request);

    /**
     * 根据ID获取求职者
     */
    JobSeekerDO getUserById(Integer userId);

    /**
     * 根据ID获取求职者详情（包含响应DTO）
     */
    UserResponse getUserDetail(Integer userId);

    /**
     * 发送消息给求职者
     */
    boolean sendMessage(UserSendMessageRequest request);

    /**
     * 启用求职者
     */
    boolean enableUser(Integer userId);

    /**
     * 禁用求职者
     */
    boolean disableUser(Integer userId);
}
