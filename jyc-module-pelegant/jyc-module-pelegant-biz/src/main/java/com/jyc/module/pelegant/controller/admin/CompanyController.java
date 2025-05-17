package com.jyc.module.pelegant.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.dal.dataobject.EmployerDO;
import com.jyc.module.pelegant.service.EmployerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 公司管理")
@RestController
@RequestMapping("/pelegant/company")
@Validated
public class CompanyController {

    @Resource
    private EmployerService employerService;

    @PostMapping("/create")
    @Operation(summary = "创建公司")
    @PreAuthorize("@ss.hasPermission('pelegant:company:create')")
    public CommonResult<Long> createCompany(@Valid @RequestBody EmployerDO employerDO) {
        return success(employerService.createCompany(employerDO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司")
    @PreAuthorize("@ss.hasPermission('pelegant:company:update')")
    public CommonResult<Boolean> updateCompany(@Valid @RequestBody EmployerDO employerDO) {
        employerService.updateCompany(employerDO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司")
    @PreAuthorize("@ss.hasPermission('pelegant:company:delete')")
    public CommonResult<Boolean> deleteCompany(@RequestParam Long id) {
        employerService.deleteCompany(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获取公司详情")
    @PreAuthorize("@ss.hasPermission('pelegant:company:query')")
    public CommonResult<EmployerDO> getCompany(@PathVariable("id") Long id) {
        return success(employerService.getCompany(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获取公司列表")
    @PreAuthorize("@ss.hasPermission('pelegant:company:query')")
    public CommonResult<List<EmployerDO>> getCompanyList() {
        return success(employerService.getCompanyList());
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询公司")
    @PreAuthorize("@ss.hasPermission('pelegant:company:query')")
    public CommonResult<PageResult<EmployerDO>> getCompanyPage(
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        List<EmployerDO> list = employerService.getCompanyPage(pageNo, pageSize);
        long total = employerService.getCompanyCount();
        return success(new PageResult<>(list, total));
    }
}
