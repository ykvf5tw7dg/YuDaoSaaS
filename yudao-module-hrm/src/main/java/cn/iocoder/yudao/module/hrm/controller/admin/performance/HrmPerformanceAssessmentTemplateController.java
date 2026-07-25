package cn.iocoder.yudao.module.hrm.controller.admin.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSimpleRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentTemplateService;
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

@Tag(name = "管理后台 - HRM 绩效考核模板")
@RestController
@RequestMapping("/hrm/performance-assessment-template")
@Validated
public class HrmPerformanceAssessmentTemplateController {

    @Resource
    private HrmPerformanceAssessmentTemplateService assessmentTemplateService;

    @Resource
    private AdminUserApi adminUserApi;

    @PostMapping("/create")
    @Operation(summary = "创建绩效考核模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:create')")
    public CommonResult<Long> createAssessmentTemplate(
            @Valid @RequestBody HrmPerformanceAssessmentTemplateSaveReqVO createReqVO) {
        return success(assessmentTemplateService.createAssessmentTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新绩效考核模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:update')")
    public CommonResult<Boolean> updateAssessmentTemplate(
            @Valid @RequestBody HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO) {
        assessmentTemplateService.updateAssessmentTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除绩效考核模板")
    @Parameter(name = "id", description = "模板编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:delete')")
    public CommonResult<Boolean> deleteAssessmentTemplate(@RequestParam("id") Long id) {
        assessmentTemplateService.deleteAssessmentTemplate(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除绩效考核模板")
    @Parameter(name = "ids", description = "模板编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:delete')")
    public CommonResult<Boolean> deleteAssessmentTemplateList(@RequestParam("ids") List<Long> ids) {
        assessmentTemplateService.deleteAssessmentTemplateList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得绩效考核模板")
    @Parameter(name = "id", description = "模板编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:query')")
    public CommonResult<HrmPerformanceAssessmentTemplateRespVO> getAssessmentTemplate(
            @RequestParam("id") Long id) {
        return success(buildAssessmentTemplateRespVO(assessmentTemplateService.getAssessmentTemplate(id)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得绩效考核模板分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentTemplateRespVO>> getAssessmentTemplatePage(
            @Validated HrmPerformanceAssessmentTemplatePageReqVO pageReqVO) {
        PageResult<HrmPerformanceAssessmentTemplateDO> pageResult =
                assessmentTemplateService.getAssessmentTemplatePage(pageReqVO);
        return success(new PageResult<>(buildAssessmentTemplateRespVOList(pageResult.getList()),
                pageResult.getTotal()));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得绩效考核模板精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance-assessment-template:query')")
    public CommonResult<List<HrmPerformanceAssessmentTemplateSimpleRespVO>> getAssessmentTemplateSimpleList() {
        return success(BeanUtils.toBean(assessmentTemplateService.getAssessmentTemplateList(),
                HrmPerformanceAssessmentTemplateSimpleRespVO.class));
    }

    // ==================== 拼接 VO ====================

    private HrmPerformanceAssessmentTemplateRespVO buildAssessmentTemplateRespVO(
            HrmPerformanceAssessmentTemplateDO template) {
        if (template == null) {
            return null;
        }
        return getFirst(buildAssessmentTemplateRespVOList(Collections.singletonList(template)));
    }

    private List<HrmPerformanceAssessmentTemplateRespVO> buildAssessmentTemplateRespVOList(
            List<HrmPerformanceAssessmentTemplateDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1. 查询创建人
        // TODO @AI：直接 convertSet，里面会排除空的；然后直接去调用，不用判空 CollUtil.isEmpty(creatorIds)
        Set<Long> creatorIds = convertSet(list, template -> parseCreatorId(template.getCreator()));
        creatorIds.remove(null);
        Map<Long, AdminUserRespDTO> userMap = CollUtil.isEmpty(creatorIds)
                ? Collections.emptyMap() : adminUserApi.getUserMap(creatorIds);

        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmPerformanceAssessmentTemplateRespVO.class, templateVO -> {
            // TODO @AI：不用单独的 creatorId 解析；然后一定能解析到的。
            Long creatorId = parseCreatorId(templateVO.getCreator());
            if (creatorId == null) {
                templateVO.setCreatorName(templateVO.getCreator());
            } else {
                MapUtils.findAndThen(userMap, creatorId,
                        user -> templateVO.setCreatorName(user.getNickname()));
            }
        });
    }

    // TODO @AI：numberUtils 去解析；
    private Long parseCreatorId(String creator) {
        return NumberUtil.isNumber(creator) ? Long.valueOf(creator) : null;
    }

}
