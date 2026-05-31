package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import com.jyc.module.recruit.controller.admin.vo.matchtemplate.MatchTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.matchtemplate.MatchTemplateRespVO;
import com.jyc.module.recruit.controller.admin.vo.matchtemplate.MatchTemplateUpdateReqVO;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchTemplateDO;
import com.jyc.module.recruit.service.MatchTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 匹配策略模板管理 Controller
 */
@Tag(name = "管理后台 - 匹配策略模板")
@RestController
@RequestMapping("/recruit/match-template")
@Validated
public class MatchTemplateController {

    @Resource
    private MatchTemplateService matchTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建匹配策略模板")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:create')")
    public CommonResult<Long> createTemplate(@Valid @RequestBody MatchTemplateCreateReqVO createReqVO) {
        RecruitMatchTemplateDO template = new RecruitMatchTemplateDO();
        BeanUtils.copyProperties(createReqVO, template);
        return success(matchTemplateService.createTemplate(template));
    }

    @PutMapping("/update")
    @Operation(summary = "更新匹配策略模板")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:update')")
    public CommonResult<Boolean> updateTemplate(@Valid @RequestBody MatchTemplateUpdateReqVO updateReqVO) {
        RecruitMatchTemplateDO template = new RecruitMatchTemplateDO();
        BeanUtils.copyProperties(updateReqVO, template);
        matchTemplateService.updateTemplate(template);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除匹配策略模板")
    @Parameter(name = "id", description = "模板ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:match-template:delete')")
    public CommonResult<Boolean> deleteTemplate(@RequestParam("id") Long id) {
        matchTemplateService.deleteTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获取匹配策略模板")
    @Parameter(name = "id", description = "模板ID", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:query')")
    public CommonResult<MatchTemplateRespVO> getTemplate(@RequestParam("id") Long id) {
        RecruitMatchTemplateDO template = matchTemplateService.getTemplate(id);
        return success(convertToRespVO(template));
    }

    @GetMapping("/list")
    @Operation(summary = "获取匹配策略模板列表")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:query')")
    public CommonResult<List<MatchTemplateRespVO>> getTemplateList() {
        List<RecruitMatchTemplateDO> list = matchTemplateService.getTemplateList();
        return success(list.stream().map(this::convertToRespVO).collect(Collectors.toList()));
    }

    @GetMapping("/list-by-category")
    @Operation(summary = "根据分类标签获取模板列表")
    @Parameter(name = "categoryTag", description = "分类标签", example = "技术")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:query')")
    public CommonResult<List<MatchTemplateRespVO>> getTemplatesByCategory(
            @RequestParam(value = "categoryTag", required = false) String categoryTag) {
        List<RecruitMatchTemplateDO> list = matchTemplateService.getTemplatesByCategory(categoryTag);
        return success(list.stream().map(this::convertToRespVO).collect(Collectors.toList()));
    }

    @GetMapping("/get-default")
    @Operation(summary = "获取默认模板")
    @PreAuthorize("@ss.hasPermission('recruit:match-template:query')")
    public CommonResult<MatchTemplateRespVO> getDefaultTemplate() {
        RecruitMatchTemplateDO template = matchTemplateService.getDefaultTemplate();
        return success(convertToRespVO(template));
    }

    /**
     * DO 转 Response VO
     */
    private MatchTemplateRespVO convertToRespVO(RecruitMatchTemplateDO template) {
        if (template == null) {
            return null;
        }
        MatchTemplateRespVO respVO = new MatchTemplateRespVO();
        BeanUtils.copyProperties(template, respVO);
        return respVO;
    }
}