package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.SalaryImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import com.jyc.module.labor.dto.MailConfigDTO;
import com.jyc.module.labor.service.SalaryService;
import com.jyc.module.labor.service.SalarySlipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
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
import java.util.HashMap;
import java.util.Map;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 薪资管理")
@RestController
@RequestMapping("/labor/salary")
@Validated
@Slf4j
public class SalaryController {

    @Resource
    private SalaryService salaryService;

    @Resource
    private SalarySlipService salarySlipService;

    @PostMapping("/import")
    @Operation(summary = "批量导入薪酬数据")
    @PreAuthorize("@ss.hasPermission('labor:salary:create')")
    public CommonResult<Boolean> importData(@RequestParam("file") MultipartFile file) throws IOException {
        salaryService.importData(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('labor:salary:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("薪酬数据导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        try {
            EasyExcel.write(response.getOutputStream(), SalaryImportDTO.class)
                    .autoCloseStream(false)
                    .sheet("薪酬信息")
                    .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建薪资记录")
    public CommonResult<Long> createSalary(@Valid @RequestBody SalarySaveRequest request) {
        return success(salaryService.createSalary(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新薪资记录")
    public CommonResult<Boolean> updateSalary(@Valid @RequestBody SalarySaveRequest request) {
        salaryService.updateSalary(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除薪资记录")
    public CommonResult<Boolean> deleteSalary(@RequestParam("id") Long id) {
        salaryService.deleteSalary(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取薪资记录分页")
    public CommonResult<PageResult<SalaryResponse>> getSalaryPage(@Valid SalaryPageRequest request) {
        return success(salaryService.getSalaryPage(request));
    }

    // ========== 工资条发送接口（本地实现） ==========

    @GetMapping("/load-config")
    @Operation(summary = "加载邮件配置")
    public CommonResult<MailConfigDTO> loadMailConfig() {
        try {
            // 从当前登录用户获取租户ID
            LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
            if (loginUser == null) {
                return CommonResult.error(401, "用户未登录");
            }

            Long tenantId = loginUser.getTenantId();
            if (tenantId == null) {
                return CommonResult.error(400, "用户未关联租户");
            }

            MailConfigDTO config = salarySlipService.loadMailConfig(tenantId);
            return success(config);
        } catch (Exception e) {
            log.error("加载邮件配置失败", e);
            return CommonResult.error(500, "加载邮件配置失败: " + e.getMessage());
        }
    }

    @PostMapping("/save-config")
    @Operation(summary = "保存邮件配置")
    public CommonResult<Boolean> saveMailConfig(@RequestBody MailConfigDTO config) {
        try {
            // 从当前登录用户获取租户ID
            LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
            if (loginUser == null) {
                return CommonResult.error(401, "用户未登录");
            }

            Long tenantId = loginUser.getTenantId();
            if (tenantId != null) {
                config.setTenantId(tenantId.intValue());
            }

            salarySlipService.saveMailConfig(config);
            return success(true);
        } catch (Exception e) {
            log.error("保存邮件配置失败", e);
            return CommonResult.error(500, "保存邮件配置失败: " + e.getMessage());
        }
    }

    @PostMapping("/process-salary-file")
    @Operation(summary = "处理工资文件并发送工资条")
    public CommonResult<Map<String, Object>> processSalaryFile(
            @RequestParam("salary-file") MultipartFile salaryFile,
            @RequestParam("employee-file") MultipartFile employeeFile,
            @RequestParam("mail-config") String mailConfigJson) {
        try {
            // 解析邮件配置
            MailConfigDTO mailConfig = JsonUtils.parseObject(mailConfigJson, MailConfigDTO.class);
            if (mailConfig == null) {
                return CommonResult.error(400, "邮件配置格式错误");
            }

            // 立即读取文件内容到内存，避免异步处理时临时文件被删除
            byte[] salaryFileData = salaryFile.getBytes();
            byte[] employeeFileData = employeeFile.getBytes();

            // 获取当前登录用户信息，用于 WebSocket 消息推送
            LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
            Integer userType = loginUser != null ? loginUser.getUserType() : null;
            Long userId = loginUser != null ? loginUser.getId() : null;

            // 异步处理（使用 userType 和 userId 发送 WebSocket 消息）
            salarySlipService.processSalarySlipsAsync(salaryFileData, employeeFileData, mailConfig, userType, userId);

            // 返回结果
            Map<String, Object> result = new HashMap<>();
            result.put("message", "文件已接收，开始处理");
            result.put("status", "processing_started");

            return success(result);
        } catch (Exception e) {
            log.error("处理工资文件失败", e);
            return CommonResult.error(500, "处理工资文件失败: " + e.getMessage());
        }
    }

    @PostMapping("/process-salary-file-sync")
    @Operation(summary = "同步处理工资文件（用于测试）")
    public CommonResult<SalarySlipService.ProcessResult> processSalaryFileSync(
            @RequestParam("salary-file") MultipartFile salaryFile,
            @RequestParam("employee-file") MultipartFile employeeFile,
            @RequestParam("mail-config") String mailConfigJson) {
        try {
            // 解析邮件配置
            MailConfigDTO mailConfig = JsonUtils.parseObject(mailConfigJson, MailConfigDTO.class);
            if (mailConfig == null) {
                return CommonResult.error(400, "邮件配置格式错误");
            }

            // 读取文件内容
            byte[] salaryFileData = salaryFile.getBytes();
            byte[] employeeFileData = employeeFile.getBytes();

            // 同步处理
            SalarySlipService.ProcessResult result = salarySlipService.processSalarySlips(
                    salaryFileData, employeeFileData, mailConfig, null, null);

            return success(result);
        } catch (Exception e) {
            log.error("处理工资文件失败", e);
            return CommonResult.error(500, "处理工资文件失败: " + e.getMessage());
        }
    }
}
