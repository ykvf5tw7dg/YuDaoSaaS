package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.client.ReactiveAssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyMatchingLogDetailsResponse;
import com.jyc.module.recruit.convert.CompanyInfoConverter;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.CompanyResumeMatchingLogDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.CompanyResumeMatchingLogMapper;
import com.jyc.module.recruit.service.CompanyInfoService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 公司信息 Service 实现
 */
@Service
@RequiredArgsConstructor
public class CompanyInfoServiceImpl extends ServiceImpl<CompanyInfoMapper, CompanyInfoDO> implements CompanyInfoService {

    private final ReactiveAssistantClient reactiveAssistantClient;
    private final CompanyInfoMapper companyInfoMapper;
    private final CompanyResumeMatchingLogMapper companyResumeMatchingLogMapper;

    @Override
    @Transactional
    public Integer create(CompanyInfoCreateRequest request) {
        CompanyInfoDO companyInfo = CompanyInfoConverter.INSTANCE.convert(request);
        this.save(companyInfo);
        return companyInfo.getId();
    }

    @Override
    @Transactional
    public void update(CompanyInfoUpdateRequest request, Integer companyId) {
        // 验证公司信息是否存在
        CompanyInfoDO companyInfo = this.lambdaQuery()
                .eq(CompanyInfoDO::getId, companyId)
                .eq(CompanyInfoDO::getDeleted, 0)
                .one();
        if (companyInfo == null) {
            throw new RuntimeException("公司信息不存在");
        }

        // 更新公司信息
        CompanyInfoConverter.INSTANCE.update(request, companyInfo);
        this.updateById(companyInfo);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        CompanyInfoDO companyInfo = this.lambdaQuery()
                .eq(CompanyInfoDO::getId, id)
                .eq(CompanyInfoDO::getDeleted, 0)
                .one();
        if (companyInfo == null) {
            throw new RuntimeException("公司信息不存在");
        }

        // 软删除
        companyInfo.setDeleted(1);
        this.updateById(companyInfo);
    }

    @Override
    public PageResult<CompanyInfoResponse> getPage(CompanyInfoPageRequest request) {
        Page<CompanyInfoDO> pageParam = new Page<>(request.getPageNo(), request.getPageSize());
        
        // 根据查询条件构建查询
        IPage<CompanyInfoDO> companyPage;
        if (request.getCompanyName() != null && !request.getCompanyName().isEmpty()) {
            companyPage = companyInfoMapper.selectCompanyByName(pageParam, request.getCompanyName());
        } else {
            companyPage = companyInfoMapper.selectCompanyPage(pageParam);
        }

        // 转换为Response
        List<CompanyInfoResponse> responseList = companyPage.getRecords().stream()
                .map(CompanyInfoConverter.INSTANCE::convert)
                .collect(Collectors.toList());

        return new PageResult<>(responseList, companyPage.getTotal());
    }

    @Override
    public CompanyInfoResponse get(Integer id) {
        CompanyInfoDO companyInfo = this.lambdaQuery()
                .eq(CompanyInfoDO::getId, id)
                .eq(CompanyInfoDO::getDeleted, 0)
                .one();
        if (companyInfo == null) {
            throw new RuntimeException("公司信息不存在");
        }
        return CompanyInfoConverter.INSTANCE.convert(companyInfo);
    }

    @Override
    public List<CompanyInfoDO> getAllCompanies() {
        return this.lambdaQuery()
                .eq(CompanyInfoDO::getDeleted, 0)
                .orderByDesc(CompanyInfoDO::getCreateTime)
                .list();
    }

    @Override
    public PageResult<CompanyInfoResponse> searchCompaniesByName(String companyName, int page, int limit) {
        Page<CompanyInfoDO> pageParam = new Page<>(page, limit);
        IPage<CompanyInfoDO> companyPage = companyInfoMapper.selectCompanyByName(pageParam, companyName);

        // 转换为Response
        List<CompanyInfoResponse> responseList = companyPage.getRecords().stream()
                .map(CompanyInfoConverter.INSTANCE::convert)
                .collect(Collectors.toList());

        return new PageResult<>(responseList, companyPage.getTotal());
    }

    @Override
    public String recommendResumesForCompany(Integer companyId, Integer topK, Boolean saveMatchingLog, String creator) {
        if (companyId == null) {
            throw new IllegalArgumentException("公司ID不能为空");
        }

        try {
            // 调用响应式AssistantClient，使用block()转换为同步
            return reactiveAssistantClient.recommendResumesForCompany(companyId, topK, saveMatchingLog, creator).block();

        } catch (Exception e) {
            throw new RuntimeException("转发公司简历推荐请求失败: " + e.getMessage(), e);
        }
    }

    @Override
    public CompanyMatchingLogDetailsResponse getCompanyMatchingLogDetails(Integer logId) {
        // 参数验证
        if (logId == null) {
            throw new IllegalArgumentException("匹配记录ID不能为空");
        }

        // 查询数据库，过滤已删除的记录
        CompanyResumeMatchingLogDO matchingLog = companyResumeMatchingLogMapper.selectById(logId);
        if (matchingLog == null || matchingLog.getDeleted() == 1) {
            throw new RuntimeException("未找到匹配记录");
        }

        try {
            // 构建响应对象
            CompanyMatchingLogDetailsResponse response = new CompanyMatchingLogDetailsResponse();
            response.setId(matchingLog.getId());
            response.setCompanyId(matchingLog.getCompanyId());
            response.setTopK(matchingLog.getTopK());
            response.setTotalMatched(matchingLog.getTotalMatched());
            response.setCreator(matchingLog.getCreator());
            response.setCreateTime(matchingLog.getCreateTime());
            response.setUpdateTime(matchingLog.getUpdateTime());

            // 解析JSON字段
            if (StringUtils.isNotBlank(matchingLog.getMatchingInputJson())) {
                response.setMatchingInput(JsonUtils.parseObject(matchingLog.getMatchingInputJson(), Map.class));
            }
            
            if (StringUtils.isNotBlank(matchingLog.getMatchingConfigJson())) {
                response.setMatchingConfig(JsonUtils.parseObject(matchingLog.getMatchingConfigJson(), Map.class));
            }
            
            if (StringUtils.isNotBlank(matchingLog.getCompanyDataSummaryJson())) {
                response.setCompanyDataSummary(JsonUtils.parseObject(matchingLog.getCompanyDataSummaryJson(), Map.class));
            }
            
            if (StringUtils.isNotBlank(matchingLog.getMatchingProcessJson())) {
                response.setMatchingProcess(JsonUtils.parseObject(matchingLog.getMatchingProcessJson(), Map.class));
            }
            
            if (StringUtils.isNotBlank(matchingLog.getMatchingResultsJson())) {
                response.setMatchingResults(JsonUtils.parseObject(matchingLog.getMatchingResultsJson(), Map.class));
            }

            return response;

        } catch (Exception e) {
            throw new RuntimeException("解析匹配记录数据失败: " + e.getMessage(), e);
        }
    }

    @Override
    public String getCompanyLlmAnalyze(Integer companyId) {
        if (companyId == null) {
            throw new IllegalArgumentException("公司ID不能为空");
        }

        try {
            // 调用响应式AssistantClient，使用block()转换为同步
            return reactiveAssistantClient.getCompanyLlmAnalyze(companyId).block();

        } catch (Exception e) {
            throw new RuntimeException("转发公司LLM分析请求失败: " + e.getMessage(), e);
        }
    }
}
