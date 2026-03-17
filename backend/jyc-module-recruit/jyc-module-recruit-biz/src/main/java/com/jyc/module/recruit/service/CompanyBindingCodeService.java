package com.jyc.module.recruit.service;

import com.jyc.module.recruit.controller.admin.dto.response.CompanyBindingCodeResponse;

/**
 * 企业绑定码 Service 接口
 */
public interface CompanyBindingCodeService {

    /**
     * 生成企业绑定码（首次生成或重新生成）
     * 
     * @param companyId 企业ID
     * @return 绑定码信息
     */
    CompanyBindingCodeResponse generateBindingCode(Integer companyId);

    /**
     * 获取企业当前绑定码
     * 
     * @param companyId 企业ID
     * @return 绑定码信息，不存在返回null
     */
    CompanyBindingCodeResponse getBindingCode(Integer companyId);

    /**
     * 刷新企业绑定码（重新生成新的绑定码）
     * 
     * @param companyId 企业ID
     * @return 新的绑定码信息
     */
    CompanyBindingCodeResponse refreshBindingCode(Integer companyId);
}