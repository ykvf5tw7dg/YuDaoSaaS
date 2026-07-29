package cn.iocoder.yudao.module.hrm.controller.admin.salary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeeInfoBatchUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeeInfoBatchUpdateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeeInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryEmployeeInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryEmployeeInfoService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.IMPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryEmployeeInfoChangeTypeEnum.UNSET;

@Tag(name = "管理后台 - HRM 员工薪资信息")
@RestController
@RequestMapping("/hrm/salary-employee-info")
@Validated
public class HrmSalaryEmployeeInfoController {

    @Resource
    private HrmSalaryEmployeeInfoService salaryEmployeeInfoService;
    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @GetMapping("/page")
    @Operation(summary = "获得员工薪资信息分页")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:query')")
    public CommonResult<PageResult<HrmSalaryEmployeeRespVO>> getSalaryEmployeeInfoPage(
            @Validated HrmSalaryEmployeePageReqVO reqVO) {
        PageResult<HrmEmployeeDO> pageResult = salaryEmployeeInfoService.getSalaryEmployeeInfoPage(reqVO);
        return success(buildSalaryEmployeeRespVOPageResult(pageResult));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得员工薪资信息状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:query')")
    public CommonResult<List<HrmEmployeeStatusCountRespVO>> getSalaryEmployeeInfoStatusCount(
            @Validated HrmSalaryEmployeePageReqVO reqVO) {
        Map<Integer, Long> countMap = salaryEmployeeInfoService.getSalaryEmployeeInfoStatusCount(reqVO);
        return success(convertList(Arrays.asList(HrmEmployeeStatusTabEnum.values()),
                status -> new HrmEmployeeStatusCountRespVO(status.getStatus(),
                        countMap.getOrDefault(status.getStatus(), 0L))));
    }

    @GetMapping("/get")
    @Operation(summary = "获得员工薪资信息")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:query')")
    public CommonResult<HrmSalaryEmployeeRespVO> getSalaryEmployeeInfo(
            @RequestParam("employeeId") Long employeeId) {
        HrmEmployeeDO employee = employeeService.getEmployee(employeeId);
        if (employee == null) {
            return success(null);
        }
        HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                salaryEmployeeInfoService.getSalaryEmployeeInfoByEmployeeId(employeeId);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(Collections.singleton(employee.getDeptId()));
        return success(buildSalaryEmployeeRespVO(employee, salaryEmployeeInfo, deptMap));
    }

    // TODO @AI：要不改成 update？
    @PostMapping("/save")
    @Operation(summary = "保存员工薪资信息")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:update')")
    public CommonResult<Long> saveSalaryEmployeeInfo(
            @Valid @RequestBody HrmSalaryEmployeeInfoSaveReqVO reqVO) {
        return success(salaryEmployeeInfoService.saveSalaryEmployeeInfo(reqVO));
    }

    // TODO @AI：要不改成 update-list？看看整体的习惯？包括 delete-list？
    @PostMapping("/batch-update")
    @Operation(summary = "批量调薪")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:update')")
    public CommonResult<HrmSalaryEmployeeInfoBatchUpdateRespVO> batchUpdateSalaryEmployeeInfo(
            @Valid @RequestBody HrmSalaryEmployeeInfoBatchUpdateReqVO reqVO) {
        return success(salaryEmployeeInfoService.batchUpdateSalaryEmployeeInfo(reqVO));
    }

    @GetMapping("/get-fix-import-template")
    @Operation(summary = "获得薪资档案定薪导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:import')")
    @ApiAccessLog(operateType = EXPORT)
    public void getFixImportTemplate(HttpServletResponse response) throws IOException {
        List<HrmSalaryOptionDO> options = salaryEmployeeInfoService.getSalaryImportOptionList();
        List<List<String>> head = buildFixSalaryImportHead(options);
        List<List<Object>> data = buildFixSalaryImportTemplateData(options);
        ExcelUtils.write(response, "薪资档案定薪导入模板.xls", "薪资档案", head, data);
    }

    @PostMapping("/import-fix")
    @Operation(summary = "导入薪资档案定薪")
    @Parameter(name = "file", description = "Excel 文件", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:import')")
    @ApiAccessLog(operateType = IMPORT)
    public CommonResult<HrmSalaryImportRespVO> importFixExcel(@RequestParam("file") MultipartFile file)
            throws IOException {
        return success(salaryEmployeeInfoService.importFixSalaryList(ExcelUtils.read(file)));
    }

    @GetMapping("/get-change-import-template")
    @Operation(summary = "获得薪资档案调薪导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:import')")
    @ApiAccessLog(operateType = EXPORT)
    public void getChangeImportTemplate(HttpServletResponse response) throws IOException {
        List<HrmSalaryOptionDO> options = salaryEmployeeInfoService.getSalaryImportOptionList();
        List<List<String>> head = buildChangeSalaryImportHead(options);
        List<List<Object>> data = buildChangeSalaryImportTemplateData(options);
        ExcelUtils.write(response, "薪资档案调薪导入模板.xls", "薪资档案", head, data);
    }

    @PostMapping("/import-change")
    @Operation(summary = "导入薪资档案调薪")
    @Parameter(name = "file", description = "Excel 文件", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:salary-employee-info:import')")
    @ApiAccessLog(operateType = IMPORT)
    public CommonResult<HrmSalaryImportRespVO> importChangeExcel(@RequestParam("file") MultipartFile file)
            throws IOException {
        return success(salaryEmployeeInfoService.importChangeSalaryList(ExcelUtils.read(file)));
    }

    // ==================== 拼接 VO ====================

    private PageResult<HrmSalaryEmployeeRespVO> buildSalaryEmployeeRespVOPageResult(
            PageResult<HrmEmployeeDO> pageResult) {
        if (CollUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty(pageResult.getTotal());
        }
        // 1. 获取关联数据
        Map<Long, HrmSalaryEmployeeInfoDO> salaryEmployeeInfoMap =
                salaryEmployeeInfoService.getSalaryEmployeeInfoMap(
                        convertSet(pageResult.getList(), HrmEmployeeDO::getId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(
                convertSet(pageResult.getList(), HrmEmployeeDO::getDeptId));

        // 2. 拼接响应
        return new PageResult<>(convertList(pageResult.getList(), employee -> buildSalaryEmployeeRespVO(
                employee, salaryEmployeeInfoMap.get(employee.getId()), deptMap)), pageResult.getTotal());
    }

    private HrmSalaryEmployeeRespVO buildSalaryEmployeeRespVO(
            HrmEmployeeDO employee, HrmSalaryEmployeeInfoDO salaryEmployeeInfo, Map<Long, DeptRespDTO> deptMap) {
        // 1. 拼接员工基础信息
        HrmSalaryEmployeeRespVO respVO = salaryEmployeeInfo == null
                ? new HrmSalaryEmployeeRespVO() : BeanUtils.toBean(salaryEmployeeInfo, HrmSalaryEmployeeRespVO.class);
        respVO.setEmployeeId(employee.getId()).setEmployeeName(employee.getName())
                .setJobNumber(employee.getJobNumber()).setMobile(employee.getMobile())
                .setDeptId(employee.getDeptId()).setPostName(employee.getPostName())
                .setEntryStatus(employee.getEntryStatus()).setStatus(employee.getStatus())
                .setEntryDate(employee.getEntryDate()).setRegularDate(employee.getRegularDate());
        MapUtils.findAndThen(deptMap, employee.getDeptId(),
                dept -> respVO.setDeptName(dept.getName()));

        // 2. 拼接当前薪资信息
        if (salaryEmployeeInfo == null) {
            respVO.setChangeType(UNSET.getType())
                    .setSalaryOptions(Collections.emptyList()).setProbationSalaryOptions(Collections.emptyList());
            return respVO;
        }
        respVO.setSalaryOptions(BeanUtils.toBean(
                CollUtil.emptyIfNull(salaryEmployeeInfo.getSalaryOptions()), HrmSalaryOptionValueVO.class));
        respVO.setProbationSalaryOptions(BeanUtils.toBean(
                CollUtil.emptyIfNull(salaryEmployeeInfo.getProbationSalaryOptions()), HrmSalaryOptionValueVO.class));
        return respVO;
    }

    // ==================== Excel 导入导出 ====================

    private List<List<String>> buildFixSalaryImportHead(List<HrmSalaryOptionDO> options) {
        List<List<String>> head = buildSalaryImportBaseHead("定薪原因");
        options.forEach(option -> head.add(Collections.singletonList("试用期-" + option.getName())));
        options.forEach(option -> head.add(Collections.singletonList("正式-" + option.getName())));
        head.add(Collections.singletonList("备注"));
        return head;
    }

    private List<List<Object>> buildFixSalaryImportTemplateData(List<HrmSalaryOptionDO> options) {
        List<HrmEmployeeDO> employees = employeeService.getEmployeeList(new HrmEmployeeListReqVO());
        Map<Long, HrmSalaryEmployeeInfoDO> salaryEmployeeInfoMap =
                salaryEmployeeInfoService.getSalaryEmployeeInfoMap(convertSet(employees, HrmEmployeeDO::getId));
        List<List<Object>> rows = employees.stream()
                .filter(employee -> !salaryEmployeeInfoMap.containsKey(employee.getId()))
                .limit(200)
                .map(employee -> {
                    List<Object> row = buildSalaryImportBaseRow(employee, "入职定薪");
                    options.forEach(option -> row.add(BigDecimal.ZERO));
                    options.forEach(option -> row.add(BigDecimal.ZERO));
                    row.add("");
                    return row;
                })
                .collect(Collectors.toList());
        if (rows.isEmpty()) {
            List<Object> row = new ArrayList<>(Arrays.asList(
                    "张三", "HRM001", 100L, "Java 工程师", LocalDate.now().toString(), "入职定薪"));
            options.forEach(option -> row.add(BigDecimal.ZERO));
            options.forEach(option -> row.add(BigDecimal.ZERO));
            row.add("示例定薪");
            rows.add(row);
        }
        return rows;
    }

    private List<List<String>> buildChangeSalaryImportHead(List<HrmSalaryOptionDO> options) {
        List<List<String>> head = buildSalaryImportBaseHead("调薪原因");
        options.forEach(option -> {
            head.add(Collections.singletonList("试用期-" + option.getName() + "-调整前"));
            head.add(Collections.singletonList("试用期-" + option.getName() + "-调整后"));
        });
        options.forEach(option -> {
            head.add(Collections.singletonList("正式-" + option.getName() + "-调整前"));
            head.add(Collections.singletonList("正式-" + option.getName() + "-调整后"));
        });
        head.add(Collections.singletonList("备注"));
        return head;
    }

    private List<List<Object>> buildChangeSalaryImportTemplateData(List<HrmSalaryOptionDO> options) {
        List<HrmEmployeeDO> employees = employeeService.getEmployeeList(new HrmEmployeeListReqVO());
        Map<Long, HrmSalaryEmployeeInfoDO> salaryEmployeeInfoMap =
                salaryEmployeeInfoService.getSalaryEmployeeInfoMap(convertSet(employees, HrmEmployeeDO::getId));
        return employees.stream()
                .filter(employee -> salaryEmployeeInfoMap.containsKey(employee.getId()))
                .limit(200)
                .map(employee -> {
                    HrmSalaryEmployeeInfoDO salaryEmployeeInfo = salaryEmployeeInfoMap.get(employee.getId());
                    List<Object> row = buildSalaryImportBaseRow(employee, "转正调薪");
                    appendChangeOptionTemplateValues(row, options,
                            buildSalaryOptionValueMap(salaryEmployeeInfo.getProbationSalaryOptions()));
                    appendChangeOptionTemplateValues(row, options,
                            buildSalaryOptionValueMap(salaryEmployeeInfo.getSalaryOptions()));
                    row.add("");
                    return row;
                })
                .collect(Collectors.toList());
    }

    private List<List<String>> buildSalaryImportBaseHead(String reasonName) {
        return new ArrayList<>(Arrays.asList(
                Collections.singletonList("员工姓名"),
                Collections.singletonList("工号"),
                Collections.singletonList("部门编号"),
                Collections.singletonList("岗位"),
                Collections.singletonList("生效日期"),
                Collections.singletonList(reasonName)));
    }

    private List<Object> buildSalaryImportBaseRow(HrmEmployeeDO employee, String changeReason) {
        return new ArrayList<>(Arrays.asList(
                employee.getName(), employee.getJobNumber(), employee.getDeptId(), employee.getPostName(),
                LocalDate.now().toString(), changeReason));
    }

    private Map<Integer, BigDecimal> buildSalaryOptionValueMap(
            List<HrmSalaryEmployeeInfoDO.SalaryOption> options) {
        return convertMap(options, HrmSalaryEmployeeInfoDO.SalaryOption::getCode,
                option -> option.getValue() == null ? BigDecimal.ZERO : option.getValue());
    }

    private void appendChangeOptionTemplateValues(List<Object> row, List<HrmSalaryOptionDO> options,
                                                  Map<Integer, BigDecimal> valueMap) {
        for (HrmSalaryOptionDO option : options) {
            BigDecimal value = valueMap.getOrDefault(option.getCode(), BigDecimal.ZERO);
            row.add(value);
            row.add(value);
        }
    }

}
