package cn.iocoder.yudao.module.system.controller.admin.voice;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplatePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateRespVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateSendReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateSimpleRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO;
import cn.iocoder.yudao.module.system.service.voice.VoiceChannelService;
import cn.iocoder.yudao.module.system.service.voice.VoiceTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 语音模板")
@RestController
@RequestMapping("/system/voice-template")
public class VoiceTemplateController {

    @Resource
    private VoiceTemplateService voiceTemplateService;
    @Resource
    private VoiceChannelService voiceChannelService;

    @PostMapping("/create")
    @Operation(summary = "创建语音模板")
    @PreAuthorize("@ss.hasPermission('system:voice-template:create')")
    public CommonResult<Long> createVoiceTemplate(@Valid @RequestBody VoiceTemplateSaveReqVO createReqVO) {
        return success(voiceTemplateService.createVoiceTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新语音模板")
    @PreAuthorize("@ss.hasPermission('system:voice-template:update')")
    public CommonResult<Boolean> updateVoiceTemplate(@Valid @RequestBody VoiceTemplateSaveReqVO updateReqVO) {
        voiceTemplateService.updateVoiceTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除语音模板")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:voice-template:delete')")
    public CommonResult<Boolean> deleteVoiceTemplate(@RequestParam("id") Long id) {
        voiceTemplateService.deleteVoiceTemplate(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号列表", required = true)
    @Operation(summary = "批量删除语音模板")
    @PreAuthorize("@ss.hasPermission('system:voice-template:delete')")
    public CommonResult<Boolean> deleteVoiceTemplateList(@RequestParam("ids") List<Long> ids) {
        voiceTemplateService.deleteVoiceTemplateList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得语音模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:voice-template:query')")
    public CommonResult<VoiceTemplateRespVO> getVoiceTemplate(@RequestParam("id") Long id) {
        VoiceTemplateDO template = voiceTemplateService.getVoiceTemplate(id);
        VoiceTemplateRespVO respVO = BeanUtils.toBean(template, VoiceTemplateRespVO.class);
        // 填充 channelName
        if (template != null && template.getChannelId() != null) {
            VoiceChannelDO channel = voiceChannelService.getVoiceChannel(template.getChannelId());
            if (channel != null) {
                respVO.setChannelName(channel.getName());
            }
        }
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得语音模板分页")
    @PreAuthorize("@ss.hasPermission('system:voice-template:query')")
    public CommonResult<PageResult<VoiceTemplateRespVO>> getVoiceTemplatePage(@Valid VoiceTemplatePageReqVO pageVO) {
        PageResult<VoiceTemplateDO> pageResult = voiceTemplateService.getVoiceTemplatePage(pageVO);
        PageResult<VoiceTemplateRespVO> result = BeanUtils.toBean(pageResult, VoiceTemplateRespVO.class);
        // 填充 channelName
        if (!result.getList().isEmpty()) {
            Map<Long, String> channelMap = voiceChannelService.getVoiceChannelList().stream()
                    .collect(Collectors.toMap(VoiceChannelDO::getId, VoiceChannelDO::getName, (a, b) -> a));
            result.getList().forEach(vo -> vo.setChannelName(channelMap.get(vo.getChannelId())));
        }
        return success(result);
    }

    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获得语音模板精简列表", description = "只包含被开启的语音模板，主要用于前端的下拉选项")
    public CommonResult<List<VoiceTemplateSimpleRespVO>> getSimpleVoiceTemplateList() {
        List<VoiceTemplateDO> list = voiceTemplateService.getVoiceTemplateListByStatus(
                CommonStatusEnum.ENABLE.getStatus());
        return success(BeanUtils.toBean(list, VoiceTemplateSimpleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出语音模板 Excel")
    @PreAuthorize("@ss.hasPermission('system:voice-template:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVoiceTemplateExcel(@Valid VoiceTemplatePageReqVO exportReqVO,
                                         HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VoiceTemplateDO> list = voiceTemplateService.getVoiceTemplatePage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "语音模板.xls", "数据", VoiceTemplateRespVO.class,
                BeanUtils.toBean(list, VoiceTemplateRespVO.class));
    }

    @PostMapping("/send-voice")
    @Operation(summary = "发送语音")
    @PreAuthorize("@ss.hasPermission('system:voice-template:send-voice')")
    public CommonResult<Long> sendVoice(@Valid @RequestBody VoiceTemplateSendReqVO sendReqVO) {
        return success(voiceTemplateService.sendVoice(sendReqVO.getMobile(),
                sendReqVO.getTemplateCode(), sendReqVO.getTemplateParams()));
    }

}
