package cn.iocoder.yudao.module.hrm.controller.admin.salary;

import cn.idev.excel.FastExcelFactory;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.archive.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryInitializationRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryPayrollReadinessRespVO;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryMonthRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.IMPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 月度工资表")
@RestController
@RequestMapping("/hrm/salary-month-record")
@Validated
public class HrmSalaryMonthRecordController {

    @Resource
    private HrmSalaryMonthRecordService salaryMonthRecordService;

    @PostMapping("/create-next")
    @Operation(summary = "创建下月工资表")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:create')")
    public CommonResult<Long> createNextMonthRecord() {
        return success(salaryMonthRecordService.createNextMonthRecord());
    }

    @PostMapping("/compute")
    @Operation(summary = "核算工资表")
    @Parameter(name = "id", description = "工资表编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    public CommonResult<Boolean> computeMonthRecord(@RequestParam("id") Long id) {
        salaryMonthRecordService.computeMonthRecord(id);
        return success(true);
    }

    @PostMapping(value = "/compute-import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "带导入文件核算工资表")
    // TODO @AI：Params 参数注解
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    @ApiAccessLog(operateType = IMPORT)
    public CommonResult<Boolean> computeMonthRecordWithImport(
            @RequestParam("id") Long id,
            @RequestParam(value = "syncInsuranceData", defaultValue = "true") boolean syncInsuranceData,
            @RequestParam(value = "syncAttendanceData", defaultValue = "false") boolean syncAttendanceData,
            @RequestParam(value = "attendanceFile", required = false) MultipartFile attendanceFile,
            @RequestParam(value = "additionalDeductionFile", required = false) MultipartFile additionalDeductionFile,
            @RequestParam(value = "cumulativeTaxFile", required = false) MultipartFile cumulativeTaxFile)
            throws IOException {
        salaryMonthRecordService.computeMonthRecord(id, syncInsuranceData, syncAttendanceData,
                readImportRows(attendanceFile),
                readImportRows(additionalDeductionFile), readImportRows(cumulativeTaxFile));
        return success(true);
    }

    @PostMapping("/submit-approval")
    @Operation(summary = "提交工资表审批")
    @Parameter(name = "id", description = "工资表编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    public CommonResult<String> submitMonthRecordApproval(@RequestParam("id") Long id) {
        return success(salaryMonthRecordService.submitMonthRecordApproval(getLoginUserId(), id));
    }

    @PutMapping("/cancel-approval")
    @Operation(summary = "撤回月度工资表审批")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    public CommonResult<Boolean> cancelMonthRecordApproval(
            @RequestParam("id") Long id, @RequestParam("reason") String reason) {
        salaryMonthRecordService.cancelMonthRecordApproval(getLoginUserId(), id, reason);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除月度工资表")
    @Parameter(name = "id", description = "工资表编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:delete')")
    public CommonResult<Boolean> deleteMonthRecord(@RequestParam("id") Long id) {
        salaryMonthRecordService.deleteMonthRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得月度工资表")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:query')")
    public CommonResult<HrmSalaryMonthRecordRespVO> getMonthRecord(@RequestParam("id") Long id) {
        return success(salaryMonthRecordService.getMonthRecord(id));
    }

    @GetMapping("/last")
    @Operation(summary = "获得最近月度工资表")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:query')")
    public CommonResult<HrmSalaryMonthRecordRespVO> getLastMonthRecord() {
        return success(salaryMonthRecordService.getLastMonthRecord());
    }

    @GetMapping("/payroll-readiness")
    @Operation(summary = "获得工资核算准备情况")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:query')")
    public CommonResult<HrmSalaryPayrollReadinessRespVO> getPayrollReadiness(
            @RequestParam(value = "monthRecordId", required = false) Long monthRecordId) {
        return success(salaryMonthRecordService.getPayrollReadiness(monthRecordId));
    }

    // TODO @AI：删除掉哈；
    @GetMapping("/initialization")
    @Operation(summary = "获得薪资初始化状态")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:query')")
    public CommonResult<HrmSalaryInitializationRespVO> getInitialization() {
        return success(salaryMonthRecordService.getInitialization());
    }

    @GetMapping("/get-attendance-import-template")
    @Operation(summary = "获得工资表考勤导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    @ApiAccessLog(operateType = EXPORT)
    public void getAttendanceImportTemplate(
            @RequestParam(value = "monthRecordId", required = false) Long monthRecordId,
            HttpServletResponse response) throws IOException {
        writeImportTemplate(response, "月度工资考勤导入模板.xls", salaryMonthRecordService.getAttendanceImportHead(),
                salaryMonthRecordService.getAttendanceImportTemplateData(monthRecordId));
    }

    // TODO @AI：几个模板方法，和上面的导入在附近，好维护点。
    @GetMapping("/get-cumulative-tax-import-template")
    @Operation(summary = "获得工资表上月个税累计导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    @ApiAccessLog(operateType = EXPORT)
    public void getCumulativeTaxImportTemplate(
            @RequestParam(value = "monthRecordId", required = false) Long monthRecordId,
            HttpServletResponse response) throws IOException {
        writeImportTemplate(response, "月度工资上月个税累计导入模板.xls", salaryMonthRecordService.getCumulativeTaxImportHead(),
                salaryMonthRecordService.getCumulativeTaxImportTemplateData(monthRecordId));
    }

    @GetMapping("/get-additional-deduction-import-template")
    @Operation(summary = "获得工资表专项附加扣除导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:compute')")
    @ApiAccessLog(operateType = EXPORT)
    public void getAdditionalDeductionImportTemplate(
            @RequestParam(value = "monthRecordId", required = false) Long monthRecordId,
            HttpServletResponse response) throws IOException {
        writeImportTemplate(response, "月度工资专项附加扣除导入模板.xls", salaryMonthRecordService.getAdditionalDeductionImportHead(),
                salaryMonthRecordService.getAdditionalDeductionImportTemplateData(monthRecordId));
    }

    @GetMapping("/option-summary")
    @Operation(summary = "获得工资项汇总")
    @PreAuthorize("@ss.hasPermission('hrm:salary-month-record:query')")
    public CommonResult<List<HrmSalaryOptionValueVO>> getMonthOptionSummary(
            @RequestParam("monthRecordId") Long monthRecordId) {
        return success(salaryMonthRecordService.getMonthOptionSummary(monthRecordId));
    }

    // TODO @AI：ExcelUtils 看看有没可以复用的；如果不行，看看是不是封装下？
    private void writeImportTemplate(HttpServletResponse response, String filename, List<List<String>> head,
                                     List<List<Object>> data) throws IOException {
        FastExcelFactory.write(response.getOutputStream())
                .autoCloseStream(false)
                .head(head)
                .sheet("月度工资")
                .doWrite(data);
        response.addHeader("Content-Disposition", "attachment;filename=" + HttpUtils.encodeUtf8(filename));
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
    }

    // TODO @AI：ExcelUtils 看看有没可以复用的；如果不行，看看是不是封装下？
    private List<Map<Integer, String>> readImportRows(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return Collections.emptyList();
        }
        try (InputStream inputStream = file.getInputStream()) {
            return FastExcelFactory.read(inputStream)
                    .headRowNumber(1)
                    .sheet()
                    .doReadSync();
        }
    }

}
