package com.jyc.module.pms.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pms.controller.admin.dto.request.ProjectPageRequest;
import com.jyc.module.pms.controller.admin.dto.request.ProjectSaveRequest;
import com.jyc.module.pms.dal.dataobject.PmsProjectDO;

import javax.validation.Valid;

public interface ProjectManageService {
    /**
     * 创建项目
     *
     * @param request 项目基本信息
     * @return 项目编号
     *
     */
    Long createProject(@Valid ProjectSaveRequest request);

    /**
     *
     * @param request 查询条件
     * @param loginUserId 登陆用户ID
     * @return 项目列表
     */
    PageResult<PmsProjectDO> getProjectPage(ProjectPageRequest request, Long loginUserId);
}
