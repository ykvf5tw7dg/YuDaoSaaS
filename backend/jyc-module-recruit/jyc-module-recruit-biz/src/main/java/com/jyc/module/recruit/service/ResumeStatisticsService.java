package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.JobApplicationStatsPageReqVO;
import com.jyc.module.recruit.controller.admin.dto.request.StatisticsQueryReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.*;

import java.util.List;

/**
 * 招聘数据统计 Service
 */
public interface ResumeStatisticsService {

    /**
     * 获取统计概览数据
     */
    StatisticsOverviewRespVO getOverview(StatisticsQueryReqVO request);

    /**
     * 各职位申请统计
     */
    List<JobApplicationStatsRespVO> getJobApplicationStats(StatisticsQueryReqVO request);

    /**
     * 学历分布统计
     */
    List<EducationStatsRespVO> getEducationStats(StatisticsQueryReqVO request);

    /**
     * 专业分布统计
     */
    List<MajorStatsRespVO> getMajorStats(StatisticsQueryReqVO request);

    /**
     * 性别分布统计
     */
    List<GenderStatsRespVO> getGenderStats(StatisticsQueryReqVO request);

    /**
     * 申请时间趋势
     */
    List<ApplicationTrendRespVO> getApplicationTrend(StatisticsQueryReqVO request);

    /**
     * 公司维度统计
     */
    List<CompanyStatsRespVO> getCompanyStats(StatisticsQueryReqVO request);

    /**
     * 各职位申请统计（分页）
     */
    PageResult<JobApplicationStatsRespVO> getJobApplicationStatsPage(JobApplicationStatsPageReqVO request);
}
