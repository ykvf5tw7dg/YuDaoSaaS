package cn.iocoder.yudao.module.hrm.controller.admin.insurance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceMonthRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 月度社保表")
@RestController
@RequestMapping("/hrm/insurance-month-record")
@Validated
public class HrmInsuranceMonthRecordController {

    @Resource
    private HrmInsuranceMonthRecordService insuranceMonthRecordService;

    // TODO @AI：是不是要 create-first？然后下面是 create-next？这样风格才一致哈？
    @PostMapping("/create")
    @Operation(summary = "创建首月社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:create')")
    public CommonResult<Long> createFirstMonthRecord(
            @Valid @RequestBody HrmInsuranceMonthRecordCreateReqVO reqVO) {
        return success(insuranceMonthRecordService.createFirstMonthRecord(reqVO));
    }

    @PostMapping("/add-next-month")
    @Operation(summary = "创建下月社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:create')")
    public CommonResult<Long> addNextMonthRecord() {
        return success(insuranceMonthRecordService.createNextMonthRecord());
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除月度社保表")
    @Parameter(name = "id", description = "社保表编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:delete')")
    public CommonResult<Boolean> deleteMonthRecord(@RequestParam("id") Long id) {
        insuranceMonthRecordService.deleteMonthRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得月度社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    public CommonResult<HrmInsuranceMonthRecordRespVO> getMonthRecord(@RequestParam("id") Long id) {
        return success(insuranceMonthRecordService.getMonthRecord(id));
    }

    @GetMapping("/last")
    @Operation(summary = "获得最近月度社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    public CommonResult<HrmInsuranceMonthRecordRespVO> getLastMonthRecord() {
        return success(insuranceMonthRecordService.getLastMonthRecord());
    }

    @GetMapping("/list")
    @Operation(summary = "获得月度社保表列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    public CommonResult<List<HrmInsuranceMonthRecordRespVO>> getMonthRecordList(
            @RequestParam(value = "year", required = false) Integer year) {
        return success(insuranceMonthRecordService.getMonthRecordList(year));
    }

    // TODO @AI：这个需要挪到 /Users/yunai/Java/yudao-hrm-all/ruoyi-vue-pro-jdk25/yudao-module-hrm/src/main/java/cn/iocoder/yudao/module/hrm/controller/admin/insurance/HrmInsuranceMonthEmployeeRecordController.java 么？
    @GetMapping("/employee-page")
    @Operation(summary = "获得员工月度社保分页")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    public CommonResult<PageResult<HrmInsuranceMonthEmployeeRecordRespVO>> getMonthEmployeeRecordPage(
            @Valid HrmInsuranceMonthEmployeeRecordPageReqVO reqVO) {
        return success(insuranceMonthRecordService.getMonthEmployeeRecordPage(reqVO));
    }

}
