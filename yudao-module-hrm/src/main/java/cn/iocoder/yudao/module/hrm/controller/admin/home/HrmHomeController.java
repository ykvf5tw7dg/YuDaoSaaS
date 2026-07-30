package cn.iocoder.yudao.module.hrm.controller.admin.home;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeCalendarItemRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO;
import cn.iocoder.yudao.module.hrm.service.home.HrmHomeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 首页")
@RestController
@RequestMapping("/hrm/home")
@Validated
public class HrmHomeController {

    @Resource
    private HrmHomeService homeService;

    @GetMapping("/statistics/summary")
    @Operation(summary = "获得 HRM 首页统计")
    @PreAuthorize("@ss.hasPermission('hrm:home:query')")
    public CommonResult<HrmHomeStatisticsRespVO> getSummary() {
        return success(homeService.getSummary());
    }

    @GetMapping("/calendar")
    @Operation(summary = "获得首页日历")
    @PreAuthorize("@ss.hasPermission('hrm:home:query')")
    public CommonResult<List<HrmHomeCalendarItemRespVO>> getCalendar(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return success(homeService.getCalendar(getLoginUserId(), startDate, endDate));
    }

}
