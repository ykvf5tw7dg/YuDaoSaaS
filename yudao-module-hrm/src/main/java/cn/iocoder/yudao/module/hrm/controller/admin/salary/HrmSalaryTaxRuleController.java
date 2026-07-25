package cn.iocoder.yudao.module.hrm.controller.admin.salary;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.taxrule.HrmSalaryTaxRuleRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.taxrule.HrmSalaryTaxRuleUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryTaxRuleDO;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryGroupService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryTaxRuleService;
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
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 计税规则")
@RestController
@RequestMapping("/hrm/salary-tax-rule")
@Validated
public class HrmSalaryTaxRuleController {

    @Resource
    private HrmSalaryTaxRuleService salaryTaxRuleService;
    @Resource
    private HrmSalaryGroupService salaryGroupService;

    @PutMapping("/update")
    @Operation(summary = "修改计税规则")
    @PreAuthorize("@ss.hasPermission('hrm:salary-tax-rule:update')")
    public CommonResult<Boolean> updateTaxRule(@Valid @RequestBody HrmSalaryTaxRuleUpdateReqVO reqVO) {
        salaryTaxRuleService.updateSalaryTaxRule(reqVO);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得计税规则列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary-tax-rule:query')")
    public CommonResult<List<HrmSalaryTaxRuleRespVO>> getTaxRuleList() {
        List<HrmSalaryTaxRuleDO> taxRules = salaryTaxRuleService.getSalaryTaxRuleList();
        Map<Long, Long> usedGroupCountMap = salaryGroupService.getSalaryGroupCountMapByTaxRuleIds(
                convertSet(taxRules, HrmSalaryTaxRuleDO::getId));
        // TODO @AI：这里有个注释，对齐项目风格。
        return success(BeanUtils.toBean(taxRules, HrmSalaryTaxRuleRespVO.class,
                rule -> rule.setUsedGroupCount(usedGroupCountMap.getOrDefault(rule.getId(), 0L))));
    }

}
