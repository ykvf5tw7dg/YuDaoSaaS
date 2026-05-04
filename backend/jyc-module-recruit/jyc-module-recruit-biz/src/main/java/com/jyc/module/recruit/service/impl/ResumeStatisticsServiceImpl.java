package com.jyc.module.recruit.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.JobApplicationStatsPageReqVO;
import com.jyc.module.recruit.controller.admin.dto.request.StatisticsQueryReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.*;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.mysql.ApplicationStatisticsMapper;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.JobRequirementMapper;
import com.jyc.module.recruit.dal.mysql.ResumeStatisticsMapper;
import com.jyc.module.recruit.service.ResumeStatisticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 招聘数据统计 Service 实现
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ResumeStatisticsServiceImpl implements ResumeStatisticsService {

    private final ResumeStatisticsMapper resumeStatisticsMapper;
    private final ApplicationStatisticsMapper applicationStatisticsMapper;
    private final JobRequirementMapper jobRequirementMapper;
    private final CompanyInfoMapper companyInfoMapper;

    @Override
    public StatisticsOverviewRespVO getOverview(StatisticsQueryReqVO request) {
        StatisticsOverviewRespVO vo = new StatisticsOverviewRespVO();

        vo.setTotalResumes(resumeStatisticsMapper.selectResumeCount(request));
        vo.setTotalApplications(applicationStatisticsMapper.selectApplicationCount(request));

        // 状态分布
        List<Map<String, Object>> statusMaps = applicationStatisticsMapper.selectStatusCounts(request);
        for (Map<String, Object> map : statusMaps) {
            String status = String.valueOf(map.get("key"));
            Long count = ((Number) map.get("value")).longValue();
            switch (status) {
                case "PENDING":
                    vo.setPendingCount(count);
                    break;
                case "REVIEWING":
                    vo.setReviewingCount(count);
                    break;
                case "INTERVIEW":
                    vo.setInterviewCount(count);
                    break;
                case "ACCEPTED":
                    vo.setAcceptedCount(count);
                    break;
                case "REJECTED":
                    vo.setRejectedCount(count);
                    break;
                case "CANCELLED":
                    vo.setCancelledCount(count);
                    break;
            }
        }

        // 在招职位数 (publishStatus=1, 不受日期过滤影响)
        LambdaQueryWrapper<JobRequirementDO> jobWrapper = new LambdaQueryWrapper<>();
        jobWrapper.eq(JobRequirementDO::getPublishStatus, 1);
        vo.setActiveJobs(jobRequirementMapper.selectCount(jobWrapper));

        // 公司总数
        LambdaQueryWrapper<CompanyInfoDO> companyWrapper = new LambdaQueryWrapper<>();
        vo.setTotalCompanies(companyInfoMapper.selectCount(companyWrapper));

        return vo;
    }

    @Override
    public List<JobApplicationStatsRespVO> getJobApplicationStats(StatisticsQueryReqVO request) {
        return applicationStatisticsMapper.selectJobApplicationStats(request);
    }

    @Override
    public List<EducationStatsRespVO> getEducationStats(StatisticsQueryReqVO request) {
        List<EducationStatsRespVO> stats = resumeStatisticsMapper.selectEducationStats(request);
        calculatePercentage(stats);
        return stats;
    }

    @Override
    public List<MajorStatsRespVO> getMajorStats(StatisticsQueryReqVO request) {
        List<MajorStatsRespVO> stats = resumeStatisticsMapper.selectMajorStats(request);
        calculatePercentage(stats);
        return stats;
    }

    @Override
    public List<GenderStatsRespVO> getGenderStats(StatisticsQueryReqVO request) {
        List<GenderStatsRespVO> stats = resumeStatisticsMapper.selectGenderStats(request);
        calculatePercentage(stats);
        return stats;
    }

    @Override
    public List<ApplicationTrendRespVO> getApplicationTrend(StatisticsQueryReqVO request) {
        return applicationStatisticsMapper.selectApplicationTrend(request);
    }

    @Override
    public List<CompanyStatsRespVO> getCompanyStats(StatisticsQueryReqVO request) {
        return applicationStatisticsMapper.selectCompanyStats(request);
    }

    @Override
    public PageResult<JobApplicationStatsRespVO> getJobApplicationStatsPage(JobApplicationStatsPageReqVO request) {
        Long total = applicationStatisticsMapper.selectJobApplicationStatsCount(request);
        int offset = (request.getPageNo() - 1) * request.getPageSize();
        List<JobApplicationStatsRespVO> list = applicationStatisticsMapper.selectJobApplicationStatsPage(
                request, offset, request.getPageSize());
        return new PageResult<>(list, total);
    }

    /**
     * 计算占比百分比
     */
    private void calculatePercentage(List<? extends PercentageStats> stats) {
        long total = stats.stream().mapToLong(s -> s.getCount() != null ? s.getCount() : 0).sum();
        stats.forEach(s -> s.setPercentage(total > 0 ? (s.getCount() * 100.0 / total) : 0.0));
    }
}
