package cn.iocoder.yudao.module.hrm.controller.admin.insurance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordAddEmployeeReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordBatchUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordStopReqVO;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceMonthRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工月度社保")
@RestController
@RequestMapping("/hrm/insurance-month-employee-record")
@Validated
public class HrmInsuranceMonthEmployeeRecordController {

    @Resource
    private HrmInsuranceMonthRecordService insuranceMonthRecordService;

    @GetMapping("/get")
    @Operation(summary = "获得员工月度社保详情")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    public CommonResult<HrmInsuranceMonthEmployeeRecordRespVO> getMonthEmployeeRecord(@RequestParam("id") Long id) {
        return success(insuranceMonthRecordService.getMonthEmployeeRecord(id));
    }

    @PutMapping("/update-project")
    @Operation(summary = "修改员工月度参保项目")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:update')")
    public CommonResult<Boolean> updateMonthEmployeeRecord(
            @Valid @RequestBody HrmInsuranceMonthEmployeeRecordUpdateReqVO reqVO) {
        insuranceMonthRecordService.updateMonthEmployeeRecord(reqVO);
        return success(true);
    }

    // TODO @AI：看看方法和 url 命名，应该是什么 list 这样。
    @PutMapping("/batch-update-project")
    @Operation(summary = "批量修改员工月度参保项目")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:update')")
    public CommonResult<Boolean> batchUpdateMonthEmployeeRecord(
            @Valid @RequestBody HrmInsuranceMonthEmployeeRecordBatchUpdateReqVO reqVO) {
        insuranceMonthRecordService.batchUpdateMonthEmployeeRecord(reqVO);
        return success(true);
    }

    @PutMapping("/stop")
    @Operation(summary = "停止员工参保")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:update')")
    public CommonResult<Boolean> stopMonthEmployeeRecord(
            @Valid @RequestBody HrmInsuranceMonthEmployeeRecordStopReqVO reqVO) {
        insuranceMonthRecordService.stopMonthEmployeeRecord(reqVO.getIds());
        return success(true);
    }

    @PostMapping("/add-employees")
    @Operation(summary = "添加参保人员")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:update')")
    // TODO @AI：方法名，应该 List 结尾
    public CommonResult<Boolean> addInsuranceEmployees(@Valid @RequestBody HrmInsuranceMonthEmployeeRecordAddEmployeeReqVO reqVO) {
        insuranceMonthRecordService.addInsuranceEmployees(reqVO);
        return success(true);
    }

    // TODO @AI：一般是 xxx-employee-list；或者 employees-list-by-xxx；
    @GetMapping("/no-insurance-employees")
    @Operation(summary = "获得本月未参保员工")
    @Parameter(name = "monthRecordId", description = "社保表编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-month-record:query')")
    // TODO @AI：方法名，应该 List 结尾
    public CommonResult<List<HrmEmployeeRespVO>> getNoInsuranceEmployees(
            @RequestParam("monthRecordId") Long monthRecordId) {
        return success(BeanUtils.toBean(insuranceMonthRecordService.getNoInsuranceEmployeeList(monthRecordId),
                HrmEmployeeRespVO.class));
    }

}
