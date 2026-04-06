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
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.CompanyResumeMatchingLogMapper;
import com.jyc.module.recruit.dal.mysql.JobRequirementMapper;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.CompanyInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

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
    private final JobRequirementMapper jobRequirementMapper;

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
    public OperationResultDTO delete(Integer id) {
        // 1. 检查公司是否存在
        CompanyInfoDO companyInfo = this.lambdaQuery()
                .eq(CompanyInfoDO::getId, id)
                .eq(CompanyInfoDO::getDeleted, 0)
                .one();
        if (companyInfo == null) {
            return OperationResultDTO.failure(COMPANY_NOT_FOUND, "公司信息不存在");
        }

        // 2. 检查是否存在关联的职位
        Long jobCount = jobRequirementMapper.selectCount(
            new LambdaQueryWrapper<JobRequirementDO>()
                .eq(JobRequirementDO::getCompanyInfoId, id)
                .eq(JobRequirementDO::getDeleted, 0)
        );
        if (jobCount > 0) {
            return OperationResultDTO.failure(COMPANY_HAS_JOBS, 
                "该公司下存在 " + jobCount + " 个职位，无法删除。请先删除关联职位。");
        }

        // 3. 执行软删除（使用 Mapper 的精准更新方法）
        int rows = companyInfoMapper.softDeleteById(id);
        if (rows == 0) {
            return OperationResultDTO.failure(COMPANY_NOT_FOUND, "公司信息不存在或已被删除");
        }
        
        return OperationResultDTO.success("删除成功");
    }

    @Override
    public PageResult<CompanyInfoResponse> getPage(CompanyInfoPageRequest request) {
        Page<CompanyInfoDO> pageParam = new Page<>(request.getPageNo(), request.getPageSize());

        // 构建查询条件
        LambdaQueryWrapper<CompanyInfoDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CompanyInfoDO::getDeleted, 0);

        // 公司名称模糊查询
        if (StringUtils.isNotBlank(request.getCompanyName())) {
            queryWrapper.like(CompanyInfoDO::getCompanyName, request.getCompanyName());
        }

        // 行业ID精确查询
        if (request.getIndustryId() != null) {
            queryWrapper.eq(CompanyInfoDO::getIndustryId, request.getIndustryId());
        }

        // 公司规模ID精确查询
        if (request.getCompanySizeId() != null) {
            queryWrapper.eq(CompanyInfoDO::getCompanySizeId, request.getCompanySizeId());
        }

        // 按创建时间倒序
        queryWrapper.orderByDesc(CompanyInfoDO::getCreateTime);

        // 执行分页查询
        IPage<CompanyInfoDO> companyPage = companyInfoMapper.selectPage(pageParam, queryWrapper);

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
}
