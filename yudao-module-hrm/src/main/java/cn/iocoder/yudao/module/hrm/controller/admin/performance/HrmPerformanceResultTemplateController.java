package cn.iocoder.yudao.module.hrm.controller.admin.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceResultTemplateService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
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

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.getFirst;

@Tag(name = "管理后台 - HRM 绩效结果模板")
@RestController
@RequestMapping("/hrm/performance-result-template")
@Validated
public class HrmPerformanceResultTemplateController {

    @Resource
    private HrmPerformanceResultTemplateService resultTemplateService;

    @Resource
    private AdminUserApi adminUserApi;

    @PostMapping("/create")
    @Operation(summary = "创建绩效结果模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:create')")
    public CommonResult<Long> createResultTemplate(
            @Valid @RequestBody HrmPerformanceResultTemplateSaveReqVO createReqVO) {
        return success(resultTemplateService.createResultTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新绩效结果模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:update')")
    public CommonResult<Boolean> updateResultTemplate(
            @Valid @RequestBody HrmPerformanceResultTemplateSaveReqVO updateReqVO) {
        resultTemplateService.updateResultTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除绩效结果模板")
    @Parameter(name = "id", description = "模板编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:delete')")
    public CommonResult<Boolean> deleteResultTemplate(@RequestParam("id") Long id) {
        resultTemplateService.deleteResultTemplate(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除绩效结果模板")
    @Parameter(name = "ids", description = "模板编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:delete')")
    public CommonResult<Boolean> deleteResultTemplateList(@RequestParam("ids") List<Long> ids) {
        resultTemplateService.deleteResultTemplateList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得绩效结果模板")
    @Parameter(name = "id", description = "模板编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:query')")
    public CommonResult<HrmPerformanceResultTemplateRespVO> getResultTemplate(@RequestParam("id") Long id) {
        return success(buildResultTemplateRespVO(resultTemplateService.getResultTemplate(id)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得绩效结果模板分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:query')")
    public CommonResult<PageResult<HrmPerformanceResultTemplateRespVO>> getResultTemplatePage(
            @Validated HrmPerformanceResultTemplatePageReqVO pageReqVO) {
        PageResult<HrmPerformanceResultTemplateDO> pageResult =
                resultTemplateService.getResultTemplatePage(pageReqVO);
        return success(new PageResult<>(buildResultTemplateRespVOList(pageResult.getList()),
                pageResult.getTotal()));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得绩效结果模板精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance-result-template:query')")
    public CommonResult<List<HrmPerformanceResultTemplateRespVO>> getResultTemplateSimpleList(
            @RequestParam(value = "status", required = false) Integer status) {
        return success(BeanUtils.toBean(resultTemplateService.getResultTemplateList(status),
                HrmPerformanceResultTemplateRespVO.class));
    }

    // ==================== 拼接 VO ====================

    private HrmPerformanceResultTemplateRespVO buildResultTemplateRespVO(
            HrmPerformanceResultTemplateDO template) {
        if (template == null) {
            return null;
        }
        return getFirst(buildResultTemplateRespVOList(Collections.singletonList(template)));
    }

    private List<HrmPerformanceResultTemplateRespVO> buildResultTemplateRespVOList(
            List<HrmPerformanceResultTemplateDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1. 查询创建人
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(
                convertSet(list, template -> NumberUtil.parseLong(template.getCreator())));

        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmPerformanceResultTemplateRespVO.class, templateVO -> {
            MapUtils.findAndThen(userMap, NumberUtil.parseLong(templateVO.getCreator()),
                    user -> templateVO.setCreatorName(user.getNickname()));
        });
    }

}
