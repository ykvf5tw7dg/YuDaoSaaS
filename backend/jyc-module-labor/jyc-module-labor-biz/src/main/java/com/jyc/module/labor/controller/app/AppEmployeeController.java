package com.jyc.module.labor.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.jyc.module.labor.controller.admin.dto.request.EmployeeSaveRequest;
import com.jyc.module.labor.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "劳务派遣管理 - 员工管理")
@RestController
@RequestMapping("/labor/employee")
@Validated
public class AppEmployeeController {

    @Resource
    private EmployeeService employeeService;

    @PostMapping("/register")
    @Operation(summary = "外包员工注册")
    @TenantIgnore
    public CommonResult<Long> register(@Valid @RequestBody EmployeeSaveRequest request) {
        return success(employeeService.createEmployee(request));
    }

}
