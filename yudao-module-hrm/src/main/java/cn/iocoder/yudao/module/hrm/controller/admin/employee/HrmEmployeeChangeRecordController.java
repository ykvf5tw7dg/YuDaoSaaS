package cn.iocoder.yudao.module.hrm.controller.admin.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 员工异动记录")
@RestController
@RequestMapping("/hrm/employee/change-record")
@Validated
public class HrmEmployeeChangeRecordController {

    @Resource
    private HrmEmployeeChangeRecordService changeRecordService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private DeptApi deptApi;

    @GetMapping("/list")
    @Operation(summary = "获得员工异动记录列表")
    @Parameter(name = "employeeId", description = "员工编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeChangeRecordRespVO>> getChangeRecordList(
            @RequestParam("employeeId") Long employeeId) {
        return success(buildChangeRecordRespVOList(
                changeRecordService.getChangeRecordListByEmployeeId(employeeId)));
    }

    // ==================== 拼接 VO ====================

    private List<HrmEmployeeChangeRecordRespVO> buildChangeRecordRespVOList(
            List<HrmEmployeeChangeRecordDO> changeRecords) {
        // TODO @AI：convert 里有 stream，可以复用下；可以一行写掉
        Set<Long> deptIds = convertSet(changeRecords, HrmEmployeeChangeRecordDO::getOldDeptId);
        deptIds.addAll(convertSet(changeRecords, HrmEmployeeChangeRecordDO::getNewDeptId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(deptIds);
        // TODO @AI：convert 里有 stream，可以复用下；可以一行写掉
        Set<Long> leaderEmployeeIds = convertSet(changeRecords, HrmEmployeeChangeRecordDO::getOldLeaderEmployeeId);
        leaderEmployeeIds.addAll(convertSet(changeRecords, HrmEmployeeChangeRecordDO::getNewLeaderEmployeeId));
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(leaderEmployeeIds);
        return BeanUtils.toBean(changeRecords, HrmEmployeeChangeRecordRespVO.class, changeRecord -> {
            MapUtils.findAndThen(deptMap, changeRecord.getOldDeptId(),
                    dept -> changeRecord.setOldDeptName(dept.getName()));
            MapUtils.findAndThen(deptMap, changeRecord.getNewDeptId(),
                    dept -> changeRecord.setNewDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, changeRecord.getOldLeaderEmployeeId(),
                    leader -> changeRecord.setOldLeaderEmployeeName(leader.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, changeRecord.getNewLeaderEmployeeId(),
                    leader -> changeRecord.setNewLeaderEmployeeName(leader.getName()));
        });
    }

}
