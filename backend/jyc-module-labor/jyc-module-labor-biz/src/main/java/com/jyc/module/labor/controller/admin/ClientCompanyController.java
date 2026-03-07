package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.ClientCompanyResponse;
import com.jyc.module.labor.service.ClientCompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "劳务派遣管理 - 用工单位管理")
@RestController
@RequestMapping("/labor/client-company")
@Validated
public class ClientCompanyController {
    @Resource
    private ClientCompanyService clientCompanyService;

    @PostMapping("/create")
    @Operation(summary = "创建用工单位")
    @PreAuthorize("@ss.hasPermission('labor:company:create')")
    public CommonResult<Long> create(@Valid @RequestBody ClientCompanySaveRequest request) {
        return success(clientCompanyService.create(request));
    }

    @PostMapping("/update")
    @Operation(summary = "修改用工单位")
    @PreAuthorize("@ss.hasPermission('labor:company:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody ClientCompanySaveRequest request) {
        clientCompanyService.update(request);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除用工单位")
    @PreAuthorize("@ss.hasPermission('labor:company:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        clientCompanyService.delete(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得用工单位分页")
    @PreAuthorize("@ss.hasPermission('labor:company:query')")
    public CommonResult<PageResult<ClientCompanyResponse>> page(@Valid ClientCompanyPageRequest request) {
        PageResult<ClientCompanyResponse> pageResult = clientCompanyService.getPage(request);
        return success(pageResult);
    }
}
