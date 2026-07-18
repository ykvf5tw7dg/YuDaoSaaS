package cn.iocoder.yudao.module.oa.controller.admin.schedule;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.schedule.ScheduleDO;
import cn.iocoder.yudao.module.oa.service.schedule.ScheduleService;
import cn.iocoder.yudao.module.oa.convert.ScheduleConvert;

@Tag(name = "OA协同办公 - 日程管理")
@RestController
@RequestMapping("/oa/schedule")
@Validated
public class ScheduleController {

    @Resource
    private ScheduleService scheduleService;

    @PostMapping("/create")
    @Operation(summary = "创建日程")
    @PreAuthorize("@ss.hasPermission('oa:schedule:create')")
    public CommonResult<Long> createSchedule(@Valid @RequestBody ScheduleSaveReqVO createReqVO) {
        return success(scheduleService.createSchedule(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新日程")
    @PreAuthorize("@ss.hasPermission('oa:schedule:update')")
    public CommonResult<Boolean> updateSchedule(@Valid @RequestBody ScheduleSaveReqVO updateReqVO) {
        scheduleService.updateSchedule(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除日程")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:schedule:delete')")
    public CommonResult<Boolean> deleteSchedule(@RequestParam("id") Long id) {
        scheduleService.deleteSchedule(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除日程")
    @PreAuthorize("@ss.hasPermission('oa:schedule:delete')")
    public CommonResult<Boolean> deleteScheduleList(@RequestParam("ids") List<Long> ids) {
        scheduleService.deleteScheduleListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得日程")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('oa:schedule:query')")
    public CommonResult<ScheduleRespVO> getSchedule(@RequestParam("id") Long id) {
        ScheduleDO schedule = scheduleService.getSchedule(id);
        return success(ScheduleConvert.INSTANCE.convert(schedule));
    }

    @GetMapping("/page")
    @Operation(summary = "获得日程分页")
    @PreAuthorize("@ss.hasPermission('oa:schedule:query')")
    public CommonResult<PageResult<ScheduleRespVO>> getSchedulePage(@Valid SchedulePageReqVO pageReqVO) {
        PageResult<ScheduleDO> pageResult = scheduleService.getSchedulePage(pageReqVO);
        return success(ScheduleConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/list")
    @Operation(summary = "获得日程列表（日历视图）")
    @PreAuthorize("@ss.hasPermission('oa:schedule:query')")
    public CommonResult<List<ScheduleRespVO>> getScheduleList(
            @RequestParam("startDate") @NotNull @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam("endDate") @NotNull @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        List<ScheduleDO> list = scheduleService.getScheduleList(startDate, endDate);
        return success(ScheduleConvert.INSTANCE.convertList(list));
    }

}
