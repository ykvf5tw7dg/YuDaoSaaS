package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyMatchingLogDetailsResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;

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
     */
    void delete(Integer id);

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
     * 根据公司ID推荐匹配的简历 - 透传到Python服务
     *
     * @param companyId 公司ID
     * @param topK 推荐数量
     * @param saveMatchingLog 是否保存匹配日志
     * @param creator 创建者
     * @return Python服务的原始响应
     */
    String recommendResumesForCompany(Integer companyId, Integer topK, Boolean saveMatchingLog, String creator);

    /**
     * 获取公司匹配记录详情
     * 对应Python的 get_company_matching_log_details 方法
     *
     * @param logId 匹配记录ID
     * @return 匹配记录详情
     */
    CompanyMatchingLogDetailsResponse getCompanyMatchingLogDetails(Integer logId);

    /**
     * 获取公司LLM标准化分析结果 - 透传到Python服务
     *
     * @param companyId 公司ID
     * @return Python服务的原始响应
     */
    String getCompanyLlmAnalyze(Integer companyId);
}
