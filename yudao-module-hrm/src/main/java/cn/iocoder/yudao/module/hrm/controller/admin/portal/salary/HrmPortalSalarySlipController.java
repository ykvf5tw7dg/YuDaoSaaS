package cn.iocoder.yudao.module.hrm.controller.admin.portal.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo.HrmPortalSalarySlipListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo.HrmPortalSalarySlipOptionRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo.HrmPortalSalarySlipReadReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo.HrmPortalSalarySlipRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo.HrmPortalSalarySlipUnreadSummaryRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalarySlipService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 员工端工资条")
@RestController
@RequestMapping("/hrm/portal/salary-slip")
@Validated
public class HrmPortalSalarySlipController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmSalarySlipService salarySlipService;
    @Resource
    private AdminUserApi adminUserApi;

    @GetMapping("/unread-summary")
    @Operation(summary = "获得我的未读工资条概况")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPortalSalarySlipUnreadSummaryRespVO> getUnreadSalarySlipSummary() {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        // TODO @AI：是不是 CollectionUtils 去 filter？
        List<HrmSalarySlipDO> unreadSalarySlips = salarySlipService.getSalarySlipListByEmployeeId(
                        employee.getId(), null, null, null, null, Integer.MAX_VALUE)
                .stream()
                .filter(salarySlip -> Objects.equals(salarySlip.getReadStatus(), 0))
                .collect(Collectors.toList());
        // TODO @AI：方法注释加下？
        HrmSalarySlipDO latestUnreadSalarySlip = CollUtil.getFirst(unreadSalarySlips);
        return success(new HrmPortalSalarySlipUnreadSummaryRespVO(
                (long) unreadSalarySlips.size(),
                // TODO @AI：buildSalarySlipReminder 里面粗粒空？
                latestUnreadSalarySlip == null ? null : buildSalarySlipReminder(latestUnreadSalarySlip)));
    }

    @GetMapping("/list")
    @Operation(summary = "获得我的工资条列表")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<List<HrmPortalSalarySlipRespVO>> getSalarySlipList(
            @Valid HrmPortalSalarySlipListReqVO reqVO) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        // TODO @AI：方法注释加下？
        List<HrmSalarySlipDO> list = salarySlipService.getSalarySlipListByEmployeeId(
                employee.getId(), reqVO.getStartMonth(), reqVO.getEndMonth(),
                reqVO.getOrderType(), reqVO.getOrder(), Integer.MAX_VALUE);
        return success(buildSalarySlipRespVOList(list));
    }

    @PutMapping("/read")
    @Operation(summary = "标记我的工资条为已读")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<Boolean> markSalarySlipRead(
            @Valid @RequestBody HrmPortalSalarySlipReadReqVO reqVO) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        salarySlipService.markSalarySlipListRead(employee.getId(), reqVO.getIds());
        return success(true);
    }

    // ==================== 拼接 VO ====================

    // TODO @AI：一次性，是不是不用搞？
    private List<HrmPortalSalarySlipRespVO> buildSalarySlipRespVOList(
            List<HrmSalarySlipDO> list) {
        return convertList(list, this::buildSalarySlipRespVO);
    }

    private HrmPortalSalarySlipRespVO buildSalarySlipRespVO(HrmSalarySlipDO salarySlip) {
        HrmPortalSalarySlipRespVO respVO = BeanUtils.toBean(salarySlip, HrmPortalSalarySlipRespVO.class);
        respVO.setOptions(buildSalarySlipOptionRespVOList(salarySlip.getOptions()));
        return respVO;
    }

    private List<HrmPortalSalarySlipOptionRespVO> buildSalarySlipOptionRespVOList(
            List<HrmSalarySlipDO.Option> options) {
        // TODO @AI：CollUtil.emptyIfNull 多余了；
        return convertList(CollUtil.emptyIfNull(options), option -> {
            HrmPortalSalarySlipOptionRespVO optionVO = BeanUtils.toBean(
                    option, HrmPortalSalarySlipOptionRespVO.class);
            optionVO.setChildren(buildSalarySlipOptionRespVOList(option.getChildren()));
            return optionVO;
        });
    }

    // TODO @AI：合并成一个方法把。。。buildSalarySlipReminder。resolveSalarySlipPublisherName
    private String buildSalarySlipReminder(HrmSalarySlipDO salarySlip) {
        return resolveSalarySlipPublisherName(salarySlip.getCreator()) + "更新了您"
                + salarySlip.getMonth() + "月的工资条，前往查看";
    }

    private String resolveSalarySlipPublisherName(String creator) {
        if (StrUtil.isBlank(creator) || !StrUtil.isNumeric(creator)) {
            return StrUtil.blankToDefault(creator, "HR");
        }
        AdminUserRespDTO user = adminUserApi.getUser(Long.valueOf(creator));
        return user == null ? "HR" : user.getNickname();
    }

}
