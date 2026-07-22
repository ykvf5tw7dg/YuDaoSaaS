package cn.iocoder.yudao.module.hrm.controller.admin.employee;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportExcelVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRehireReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitChannelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.IMPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.getFirst;

// TODO @AI：所有操作 HrmEmployeeController 的 Employeeid 转成 id；
@Tag(name = "管理后台 - HRM 员工档案")
@RestController
@RequestMapping("/hrm/employee")
@Validated
public class HrmEmployeeController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmRecruitChannelService recruitChannelService;

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;

    @PostMapping("/create")
    @Operation(summary = "创建员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<Long> createEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO createReqVO) {
        return success(employeeService.createEmployee(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO updateReqVO) {
        employeeService.updateEmployee(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除员工档案")
    @Parameter(name = "id", description = "员工档案编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除员工档案")
    @Parameter(name = "ids", description = "员工档案编号数组", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployeeList(@RequestParam("ids") @NotEmpty List<Long> ids) {
        employeeService.deleteEmployeeList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得员工档案")
    @Parameter(name = "id", description = "员工档案编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<HrmEmployeeRespVO> getEmployee(@RequestParam("id") Long id) {
        return success(buildEmployeeRespVO(employeeService.getEmployee(id)));
    }

    @PutMapping("/confirm-entry")
    @Operation(summary = "确认员工入职")
    @Parameter(name = "employeeId", description = "员工编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> confirmEmployeeEntry(@RequestParam("employeeId") Long employeeId) {
        employeeService.confirmEmployeeEntry(employeeId);
        return success(true);
    }

    @PostMapping("/rehire")
    @Operation(summary = "办理离职员工再入职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> rehireEmployee(@Valid @RequestBody HrmEmployeeRehireReqVO reqVO) {
        employeeService.rehireEmployee(reqVO);
        return success(true);
    }

    @PostMapping("/change")
    @Operation(summary = "办理员工异动")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> changeEmployee(@Valid @RequestBody HrmEmployeeChangeRecordCreateReqVO reqVO) {
        employeeService.changeEmployee(reqVO);
        return success(true);
    }

    // TODO @AI：类似在 employee 的 vo，挪到 employee 里？/Users/yunai/Java/yudao-hrm-all/ruoyi-vue-pro-jdk25/yudao-module-hrm/src/main/java/cn/iocoder/yudao/module/hrm/controller/admin/employee/vo/employee
    @PostMapping("/quit")
    @Operation(summary = "办理员工离职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> quitEmployee(@Valid @RequestBody HrmEmployeeQuitInfoSaveReqVO reqVO) {
        employeeService.quitEmployee(reqVO);
        return success(true);
    }

    @DeleteMapping("/cancel-quit")
    @Operation(summary = "取消员工离职")
    @Parameter(name = "employeeId", description = "员工编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> cancelEmployeeQuit(@RequestParam("employeeId") Long employeeId) {
        employeeService.cancelEmployeeQuit(employeeId);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得员工档案分页")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<PageResult<HrmEmployeeRespVO>> getEmployeePage(@Validated HrmEmployeePageReqVO pageReqVO) {
        PageResult<HrmEmployeeDO> pageResult = employeeService.getEmployeePage(pageReqVO);
        return success(new PageResult<>(buildEmployeeRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    @GetMapping("/list")
    @Operation(summary = "获得员工列表", description = "用于表单回显已选员工")
    @Parameter(name = "ids", description = "员工编号列表", required = true, example = "[1024]")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeRespVO>> getEmployeeList(@RequestParam("ids") @NotEmpty List<Long> ids) {
        return success(buildEmployeeRespVOList(employeeService.getEmployeeListByIds(ids)));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEmployee(@Validated HrmEmployeePageReqVO exportReqVO,
                               HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmEmployeeRespVO> list = buildEmployeeRespVOList(employeeService.getEmployeeList(exportReqVO));
        ExcelUtils.write(response, "员工档案.xls", "数据", HrmEmployeeRespVO.class, list);
    }

    @GetMapping("/get-import-template")
    @Operation(summary = "获得员工档案导入模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        List<HrmEmployeeImportExcelVO> list = Collections.singletonList(
                HrmEmployeeImportExcelVO.builder()
                        .name("张三").jobNumber("HRM001").mobile("15601691300")
                        .deptId(100L).postName("Java 工程师").postLevel("P6")
                        .entryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                        .status(HrmEmployeeStatusEnum.REGULAR.getStatus())
                        .type(HrmEmployeeTypeEnum.FORMAL.getType()).probation(3)
                        .entryDate(LocalDate.of(2026, 7, 9)).regularDate(LocalDate.of(2026, 10, 9))
                        .workCity("杭州").workAddress("西湖区").workDetailAddress("文三路")
                        .remark("示例员工").build()
        );
        ExcelUtils.write(response, "员工档案导入模板.xls", "员工列表", HrmEmployeeImportExcelVO.class, list);
    }

    @PostMapping("/import")
    @Operation(summary = "导入员工档案")
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "updateSupport", description = "是否支持更新，默认为 false", example = "true")
    })
    @PreAuthorize("@ss.hasPermission('hrm:employee:import')")
    @ApiAccessLog(operateType = IMPORT)
    public CommonResult<HrmEmployeeImportRespVO> importExcel(@RequestParam("file") MultipartFile file,
                                                             @RequestParam(value = "updateSupport", required = false,
                                                                     defaultValue = "false") Boolean updateSupport)
            throws Exception {
        List<HrmEmployeeImportExcelVO> list = ExcelUtils.read(file, HrmEmployeeImportExcelVO.class);
        return success(employeeService.importEmployeeList(list, updateSupport));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得员工状态统计")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeStatusCountRespVO>> getEmployeeStatusCount(
            @Validated HrmEmployeePageReqVO pageReqVO) {
        Map<Integer, Long> countMap = employeeService.getEmployeeStatusCount(pageReqVO);
        return success(convertList(Arrays.asList(HrmEmployeeStatusTabEnum.values()),
                status -> new HrmEmployeeStatusCountRespVO(status.getStatus(),
                        countMap.getOrDefault(status.getStatus(), 0L))));
    }

    // ==================== 拼接 VO ====================

    private HrmEmployeeRespVO buildEmployeeRespVO(HrmEmployeeDO employee) {
        if (employee == null) {
            return null;
        }
        return getFirst(buildEmployeeRespVOList(Collections.singletonList(employee)));
    }

    private List<HrmEmployeeRespVO> buildEmployeeRespVOList(List<HrmEmployeeDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 后台用户信息
        Set<Long> userIds = convertSet(list, HrmEmployeeDO::getUserId);
        Map<Long, AdminUserRespDTO> userMap = CollUtil.isEmpty(userIds)
                ? Collections.emptyMap() : adminUserApi.getUserMap(userIds);
        // 1.2 部门信息
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmEmployeeDO::getDeptId));
        // 1.3 直属上级员工信息
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(
                convertSet(list, HrmEmployeeDO::getLeaderEmployeeId));
        // 1.4 招聘渠道信息
        Map<Long, HrmRecruitChannelDO> channelMap = recruitChannelService.getRecruitChannelMap(
                convertSet(list, HrmEmployeeDO::getChannelId));

        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmEmployeeRespVO.class, vo -> {
            MapUtils.findAndThen(userMap, vo.getUserId(), user -> vo.setUserNickname(user.getNickname()));
            MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, vo.getLeaderEmployeeId(),
                    leader -> vo.setLeaderEmployeeName(leader.getName()));
            MapUtils.findAndThen(channelMap, vo.getChannelId(),
                    channel -> vo.setChannelName(channel.getName()));
        });
    }

}
