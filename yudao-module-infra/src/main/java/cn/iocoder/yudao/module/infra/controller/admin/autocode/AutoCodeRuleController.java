package cn.iocoder.yudao.module.infra.controller.admin.autocode;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRulePageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRuleRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRuleSaveReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRuleSimpleRespVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import cn.iocoder.yudao.module.infra.service.autocode.rule.AutoCodeRuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Tag(name = "INFRA后台 - 编码生成规则")
@RestController
@RequestMapping("/infra/auto-code-rule")
@Validated
public class AutoCodeRuleController
{

    @Resource
    private AutoCodeRuleService autoCodeRuleService;

    /**
     * 创建编码生成规则
     *
     * @param createReqVO 编码生成规则保存请求对象
     * @return 创建成功的编码生成规则ID
     */
    @PostMapping("/create")
    @Operation(summary = "创建编码生成规则")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:create')")
    public CommonResult<Long> createAutoCodeRule(@Valid @RequestBody AutoCodeRuleSaveReqVO createReqVO)
    {
        return success(autoCodeRuleService.createAutoCodeRule(createReqVO));
    }

    /**
     * 更新编码生成规则
     *
     * @param updateReqVO 编码生成规则更新请求对象
     * @return 更新成功的布尔值
     */
    @PutMapping("/update")
    @Operation(summary = "更新编码生成规则")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:update')")
    public CommonResult<Boolean> updateAutoCodeRule(@Valid @RequestBody AutoCodeRuleSaveReqVO updateReqVO)
    {
        autoCodeRuleService.updateAutoCodeRule(updateReqVO);
        return success(true);
    }

    /**
     * 删除编码生成规则
     *
     * @param ruleId 规则编号
     * @return 删除成功的布尔值
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除编码生成规则")
    @Parameter(name = "ruleId", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:delete')")
    public CommonResult<Boolean> deleteAutoCodeRule(@RequestParam("ruleId") Long ruleId)
    {
        autoCodeRuleService.deleteAutoCodeRule(ruleId);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ruleIds", description = "编号", required = true)
    @Operation(summary = "批量删除编码生成规则")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:delete')")
    public CommonResult<Boolean> deleteAutoCodeRuleList(@RequestParam("ruleIds") List<Long> ruleIds) {
        autoCodeRuleService.deleteAutoCodeRuleList(ruleIds);
        return success(true);
    }

    @GetMapping(value = {"/list-all-simple", "simple-list"})
    @Operation(summary = "获得全部编码生成规则列表", description = "一般用于管理后台缓存编码生成规则在本地")
    // 无需添加权限认证，因为前端全局都需要
    public CommonResult<List<AutoCodeRuleSimpleRespVO>> getSimpleDictDataList() {
        List<AutoCodeRuleDO> list = autoCodeRuleService.getRuleList();
        return success(BeanUtils.toBean(list, AutoCodeRuleSimpleRespVO.class));
    }

    /**
     * 获得编码生成规则
     *
     * @param ruleId 规则编号
     * @return 编码生成规则响应对象
     */
    @GetMapping("/get")
    @Operation(summary = "获得编码生成规则")
    @Parameter(name = "ruleId", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:query')")
    public CommonResult<AutoCodeRuleRespVO> getAutoCodeRule(@RequestParam("ruleId") Long ruleId)
    {
        AutoCodeRuleDO autoCodeRule = autoCodeRuleService.getAutoCodeRule(ruleId);
        return success(BeanUtils.toBean(autoCodeRule, AutoCodeRuleRespVO.class));
    }

    /**
     * 获得编码生成规则分页
     *
     * @param pageReqVO 编码生成规则分页请求对象
     * @return 编码生成规则分页响应对象
     */
    @GetMapping("/page")
    @Operation(summary = "获得编码生成规则分页")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:query')")
    public CommonResult<PageResult<AutoCodeRuleRespVO>> getAutoCodeRulePage(@Valid AutoCodeRulePageReqVO pageReqVO)
    {
        PageResult<AutoCodeRuleDO> pageResult = autoCodeRuleService.getAutoCodeRulePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AutoCodeRuleRespVO.class));
    }

    /**
     * 导出编码生成规则 Excel
     *
     * @param pageReqVO 编码生成规则分页请求对象
     * @param response  HttpServletResponse对象
     * @throws IOException IO异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出编码生成规则 Excel")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-rule:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAutoCodeRuleExcel(@Valid AutoCodeRulePageReqVO pageReqVO, HttpServletResponse response) throws IOException
    {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AutoCodeRuleDO> list = autoCodeRuleService.getAutoCodeRulePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "编码生成规则.xlsx", "数据", AutoCodeRuleRespVO.class, BeanUtils.toBean(list, AutoCodeRuleRespVO.class));
    }

}
