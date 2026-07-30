package cn.iocoder.yudao.module.hrm.controller.admin.portal.insurance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.insurance.vo.HrmPortalInsuranceProjectRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.insurance.vo.HrmPortalInsuranceRecordRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceMonthEmployeeRecordService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceSchemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS;

@Tag(name = "管理后台 - HRM 员工端社保")
@RestController
@RequestMapping("/hrm/portal/insurance")
@Validated
public class HrmPortalInsuranceController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmInsuranceMonthEmployeeRecordService insuranceMonthEmployeeRecordService;
    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    @GetMapping("/list")
    @Operation(summary = "获得我的社保记录")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<List<HrmPortalInsuranceRecordRespVO>> getInsuranceRecordList(
            @RequestParam(value = "year", required = false) Integer year) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        List<HrmInsuranceMonthEmployeeRecordDO> records =
                insuranceMonthEmployeeRecordService.getMonthEmployeeRecordListByEmployeeIdAndYear(
                        employee.getId(), year, Integer.MAX_VALUE);
        return success(buildInsuranceRecordRespVOList(records));
    }

    @GetMapping("/get")
    @Operation(summary = "获得我的社保记录详情")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPortalInsuranceRecordRespVO> getInsuranceRecord(
            @RequestParam("id") Long id) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        HrmInsuranceMonthEmployeeRecordDO record =
                insuranceMonthEmployeeRecordService.getMonthEmployeeRecord(id);
        // TODO @AI：notequals；
        if (record == null || !Objects.equals(record.getEmployeeId(), employee.getId())) {
            throw exception(INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS);
        }
        return success(buildInsuranceRecordRespVO(
                record, insuranceSchemeService.getScheme(record.getSchemeId()), true));
    }

    // ==================== 拼接 VO ====================

    private List<HrmPortalInsuranceRecordRespVO> buildInsuranceRecordRespVOList(
            List<HrmInsuranceMonthEmployeeRecordDO> records) {
        // TODO @AI：convertSet
        Set<Long> schemeIds = convertSet(records, HrmInsuranceMonthEmployeeRecordDO::getSchemeId).stream()
                .filter(Objects::nonNull).collect(Collectors.toSet());
        // TODO @AI：是不是 getSchemeMap 搞个方法；
        Map<Long, HrmInsuranceSchemeDO> schemeMap = convertMap(
                insuranceSchemeService.getSchemeListByIds(schemeIds), HrmInsuranceSchemeDO::getId);
        return convertList(records, record ->
                buildInsuranceRecordRespVO(record, schemeMap.get(record.getSchemeId()), false));
    }

    // TODO @AI：链式调用噢；
    private HrmPortalInsuranceRecordRespVO buildInsuranceRecordRespVO(
            HrmInsuranceMonthEmployeeRecordDO record, HrmInsuranceSchemeDO scheme,
            boolean includeProjects) {
        HrmPortalInsuranceRecordRespVO respVO = BeanUtils.toBean(record, HrmPortalInsuranceRecordRespVO.class);
        if (scheme != null) {
            respVO.setSchemeName(scheme.getName());
            respVO.setSchemeType(scheme.getType());
            respVO.setSchemeCity(AreaUtils.format(scheme.getAreaId()));
        }
        if (includeProjects) {
            // TODO @AI：不用处理；record.getProjects() == null？因为一般都会返回 [] 有值的；
            respVO.setProjects(BeanUtils.toBean(
                    record.getProjects() == null ? Collections.emptyList() : record.getProjects(),
                    HrmPortalInsuranceProjectRespVO.class));
        }
        return respVO;
    }

}
