package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.InsuranceImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.InsurancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.InsuranceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.InsuranceResponse;
import com.jyc.module.labor.service.InsuranceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Collections;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 社保管理")
@RestController
@RequestMapping("/labor/insurance")
@Validated
public class InsuranceController {

    @Resource
    private InsuranceService insuranceService;
    @PostMapping("/import")
    @Operation(summary = "批量导入社保数据")
    @PreAuthorize("@ss.hasPermission('labor:insurance:create')")
    public CommonResult<Boolean> importData(@RequestParam("file") MultipartFile file) throws IOException {
        insuranceService.importData(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('labor:insurance:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("社保数据导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        try {
            EasyExcel.write(response.getOutputStream(), InsuranceImportDTO.class)
                    .autoCloseStream(false)
                    .sheet("社保信息")
                    .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建社保信息")
    public CommonResult<Long> createInsurance(@Valid @RequestBody InsuranceSaveRequest request) {
        return success(insuranceService.createInsurance(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新社保信息")
    public CommonResult<Boolean> updateInsurance(@Valid @RequestBody InsuranceSaveRequest request) {
        insuranceService.updateInsurance(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除社保信息")
    public CommonResult<Boolean> deleteInsurance(@RequestParam("id") Long id) {
        insuranceService.deleteInsurance(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取社保信息分页")
    public CommonResult<PageResult<InsuranceResponse>> getInsurancePage(@Valid InsurancePageRequest request) {
        return success(insuranceService.getInsurancePage(request));
    }
}
