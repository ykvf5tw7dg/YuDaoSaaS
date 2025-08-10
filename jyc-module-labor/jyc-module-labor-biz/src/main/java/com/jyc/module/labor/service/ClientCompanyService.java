package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.ClientCompanyResponse;

import javax.validation.Valid;

public interface ClientCompanyService {
    /**
     * 创建用工单位
     *
     * @param request 用工单位基本信息
     * @return 用工单位编号
     */
    Long create(@Valid ClientCompanySaveRequest request);

    /**
     * 修改用工单位
     *
     * @param request 用工单位基本信息
     * @return 用工单位编号
     */
    int update(@Valid ClientCompanySaveRequest request);

    /**
     * 获取用工单位分页列表
     *
     * @param request 查询条件
     * @return 用工单位列表
     */
    PageResult<ClientCompanyResponse> getPage(ClientCompanyPageRequest request);

    /**
     * 删除用工单位
     * @param id ID
     */
    void delete(Long id);
}
