package cn.iocoder.yudao.module.system.controller.admin.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeRespVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.employee.EmployeeDO;
import cn.iocoder.yudao.module.system.service.employee.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 员工信息")
@RestController
@RequestMapping("/system/employee")
@Validated
public class EmployeeController {

    @Resource
    private EmployeeService employeeService;

    @PostMapping("create")
    @Operation(summary = "创建员工")
    @PreAuthorize("@ss.hasPermission('system:employee:create')")
    public CommonResult<Long> createEmployee(@Valid @RequestBody EmployeeSaveReqVO createReqVO) {
        return success(employeeService.createEmployee(createReqVO));
    }

    @PutMapping("update")
    @Operation(summary = "更新员工")
    @PreAuthorize("@ss.hasPermission('system:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody EmployeeSaveReqVO updateReqVO) {
        employeeService.updateEmployee(updateReqVO);
        return success(true);
    }

    @DeleteMapping("delete")
    @Operation(summary = "删除员工")
    @Parameter(name = "id", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('system:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }

    @DeleteMapping("delete-list")
    @Operation(summary = "批量删除员工")
    @PreAuthorize("@ss.hasPermission('system:employee:delete')")
    public CommonResult<Boolean> deleteEmployeeList(@RequestParam("ids") List<Long> ids) {
        employeeService.deleteEmployeeList(ids);
        return success(true);
    }

    @GetMapping("get")
    @Operation(summary = "获得员工信息")
    @Parameter(name = "id", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('system:employee:query')")
    public CommonResult<EmployeeRespVO> getEmployee(@RequestParam("id") Long id) {
        EmployeeDO employee = employeeService.getEmployee(id);
        return success(BeanUtils.toBean(employee, EmployeeRespVO.class));
    }

    @GetMapping("list")
    @Operation(summary = "获取员工列表")
    @PreAuthorize("@ss.hasPermission('system:employee:query')")
    public CommonResult<List<EmployeeRespVO>> getEmployeeList(EmployeeListReqVO reqVO) {
        return success(BeanUtils.toBean(employeeService.getEmployeeList(reqVO), EmployeeRespVO.class));
    }

    @GetMapping("page")
    @Operation(summary = "获取员工分页")
    @PreAuthorize("@ss.hasPermission('system:employee:query')")
    public CommonResult<PageResult<EmployeeRespVO>> getEmployeePage(@Valid EmployeePageReqVO reqVO) {
        PageResult<EmployeeDO> pageResult = employeeService.getEmployeePage(reqVO);
        return success(new PageResult<>(BeanUtils.toBean(pageResult.getList(), EmployeeRespVO.class), pageResult.getTotal()));
    }
}
