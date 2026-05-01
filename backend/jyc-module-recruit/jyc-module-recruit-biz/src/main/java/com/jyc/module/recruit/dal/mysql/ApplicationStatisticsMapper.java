package com.jyc.module.recruit.dal.mysql;

import com.jyc.module.recruit.controller.admin.dto.request.JobApplicationStatsPageReqVO;
import com.jyc.module.recruit.controller.admin.dto.request.StatisticsQueryReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.ApplicationTrendRespVO;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyStatsRespVO;
import com.jyc.module.recruit.controller.admin.dto.response.JobApplicationStatsRespVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 申请统计 Mapper
 */
@Mapper
public interface ApplicationStatisticsMapper {

    /**
     * 统计申请总数
     */
    Long selectApplicationCount(@Param("req") StatisticsQueryReqVO req);

    /**
     * 各状态申请数 (返回多行: status -> count)
     */
    List<Map<String, Object>> selectStatusCounts(@Param("req") StatisticsQueryReqVO req);

    /**
     * 每个职位的申请统计
     */
    List<JobApplicationStatsRespVO> selectJobApplicationStats(@Param("req") StatisticsQueryReqVO req);

    /**
     * 申请时间趋势 (按日期分组)
     */
    List<ApplicationTrendRespVO> selectApplicationTrend(@Param("req") StatisticsQueryReqVO req);

    /**
     * 公司维度统计
     */
    List<CompanyStatsRespVO> selectCompanyStats(@Param("req") StatisticsQueryReqVO req);

    /**
     * 每个职位的申请统计（计数）
     */
    Long selectJobApplicationStatsCount(@Param("req") JobApplicationStatsPageReqVO req);

    /**
     * 每个职位的申请统计（分页数据）
     */
    List<JobApplicationStatsRespVO> selectJobApplicationStatsPage(
            @Param("req") JobApplicationStatsPageReqVO req,
            @Param("offset") int offset,
            @Param("limit") int limit);
}
