package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;

import javax.validation.Valid;

import com.jyc.module.labor.controller.admin.dto.request.CompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.CompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.CompanyResponse;

public interface CompanyManageService {
    /**
     * 创建单位
     *
     * @param request 单位基本信息
     * @return 单位编号
     */
    Long createCompany(@Valid CompanySaveRequest request);

    /**
     * 获取单位分页列表
     *
     * @param request 查询条件
     * @return 单位列表
     */
    PageResult<CompanyResponse> getCompanyPage(CompanyPageRequest request);
}
