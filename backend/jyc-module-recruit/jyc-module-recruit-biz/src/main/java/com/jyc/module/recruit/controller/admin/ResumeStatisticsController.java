package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import com.jyc.module.recruit.controller.admin.dto.request.JobApplicationStatsPageReqVO;
import com.jyc.module.recruit.controller.admin.dto.request.StatisticsQueryReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.*;
import com.jyc.module.recruit.service.ResumeStatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 招聘数据统计控制器
 */
@Tag(name = "管理后台 - 招聘数据统计")
@RestController
@RequestMapping("/recruit/statistics")
@Validated
public class ResumeStatisticsController {

    @Resource
    private ResumeStatisticsService statisticsService;

    @GetMapping("/overview")
    @Operation(summary = "获取统计概览")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<StatisticsOverviewRespVO> getOverview(StatisticsQueryReqVO request) {
        return success(statisticsService.getOverview(request));
    }

    @GetMapping("/job-applications")
    @Operation(summary = "各职位申请统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<JobApplicationStatsRespVO>> getJobApplicationStats(StatisticsQueryReqVO request) {
        return success(statisticsService.getJobApplicationStats(request));
    }

    @GetMapping("/education")
    @Operation(summary = "学历分布统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<EducationStatsRespVO>> getEducationStats(StatisticsQueryReqVO request) {
        return success(statisticsService.getEducationStats(request));
    }

    @GetMapping("/major")
    @Operation(summary = "专业分布统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<MajorStatsRespVO>> getMajorStats(StatisticsQueryReqVO request) {
        return success(statisticsService.getMajorStats(request));
    }

    @GetMapping("/gender")
    @Operation(summary = "性别分布统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<GenderStatsRespVO>> getGenderStats(StatisticsQueryReqVO request) {
        return success(statisticsService.getGenderStats(request));
    }

    @GetMapping("/trend")
    @Operation(summary = "申请时间趋势")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<ApplicationTrendRespVO>> getApplicationTrend(StatisticsQueryReqVO request) {
        return success(statisticsService.getApplicationTrend(request));
    }

    @GetMapping("/company")
    @Operation(summary = "公司维度统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<List<CompanyStatsRespVO>> getCompanyStats(StatisticsQueryReqVO request) {
        return success(statisticsService.getCompanyStats(request));
    }

    @GetMapping("/job-applications/page")
    @Operation(summary = "各职位申请统计（分页）")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public CommonResult<PageResult<JobApplicationStatsRespVO>> getJobApplicationStatsPage(
            @Validated JobApplicationStatsPageReqVO request) {
        return success(statisticsService.getJobApplicationStatsPage(request));
    }

    @GetMapping("/job-applications/export")
    @Operation(summary = "导出各职位申请统计")
    @PreAuthorize("@ss.hasPermission('recruit:statistics:query')")
    public void exportJobApplicationStats(@Validated JobApplicationStatsPageReqVO request,
                                           HttpServletResponse response) throws IOException {
        request.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<JobApplicationStatsRespVO> list = statisticsService.getJobApplicationStatsPage(request).getList();
        ExcelUtils.write(response, "各职位申请统计.xls", "申请统计", JobApplicationStatsRespVO.class, list);
    }
}
