package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyMatchingLogDetailsResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dto.OperationResultDTO;

import java.util.List;

/**
 * 公司信息 Service 接口
 */
public interface CompanyInfoService {

    /**
     * 创建公司信息
     */
    Integer create(CompanyInfoCreateRequest request);

    /**
     * 更新公司信息
     */
    void update(CompanyInfoUpdateRequest request, Integer companyId);

    /**
     * 删除公司信息
     * @param id 公司ID
     * @return 操作结果，包含成功/失败状态和错误信息
     */
    OperationResultDTO delete(Integer id);

    /**
     * 获取公司信息分页
     */
    PageResult<CompanyInfoResponse> getPage(CompanyInfoPageRequest request);

    /**
     * 根据ID获取公司信息
     */
    CompanyInfoResponse get(Integer id);

    /**
     * 获取所有公司信息
     */
    List<CompanyInfoDO> getAllCompanies();

    /**
     * 根据公司名称搜索
     */
    PageResult<CompanyInfoResponse> searchCompaniesByName(String companyName, int page, int limit);

    /**
     * 获取公司匹配记录详情
     * 对应Python的 get_company_matching_log_details 方法
     *
     * @param logId 匹配记录ID
     * @return 匹配记录详情
     */
    CompanyMatchingLogDetailsResponse getCompanyMatchingLogDetails(Integer logId);
}
