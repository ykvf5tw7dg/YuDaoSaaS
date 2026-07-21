package cn.iocoder.yudao.module.hrm.controller.admin.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeArchiveFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeCreateFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeFieldConfigRespVO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeFieldConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工字段配置")
@RestController
@RequestMapping("/hrm/employee-field-config")
@Validated
public class HrmEmployeeFieldConfigController {

    @Resource
    private HrmEmployeeFieldConfigService employeeFieldConfigService;

    @GetMapping("/create-field/list")
    @Operation(summary = "获得新建员工字段配置")
    @Parameter(name = "entryStatus", description = "入职状态：1 在职，2 待入职", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('hrm:employee-config:query') or @ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<HrmEmployeeFieldConfigRespVO>> getCreateFieldConfigList(
            @RequestParam("entryStatus") Integer entryStatus) {
        return success(employeeFieldConfigService.getCreateFieldConfigList(entryStatus));
    }

    // TODO @AI:/create-field/save
    @PutMapping("/create-field")
    @Operation(summary = "保存新建员工字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee-config:update')")
    public CommonResult<Boolean> saveCreateFieldConfig(
            @Valid @RequestBody HrmEmployeeCreateFieldConfigSaveReqVO reqVO) {
        employeeFieldConfigService.saveCreateFieldConfig(reqVO);
        return success(true);
    }

    @GetMapping("/archive-field/list")
    @Operation(summary = "获得员工档案字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee-config:query') or @ss.hasPermission('hrm:self-service:query')")
    public CommonResult<List<HrmEmployeeFieldConfigRespVO>> getArchiveFieldConfigList() {
        return success(employeeFieldConfigService.getArchiveFieldConfigList());
    }

    // TODO @AI:/archive-field/save
    @PutMapping("/archive-field")
    @Operation(summary = "保存员工档案字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee-config:update')")
    public CommonResult<Boolean> saveArchiveFieldConfig(
            @Valid @RequestBody HrmEmployeeArchiveFieldConfigSaveReqVO reqVO) {
        employeeFieldConfigService.saveArchiveFieldConfig(reqVO);
        return success(true);
    }

}
