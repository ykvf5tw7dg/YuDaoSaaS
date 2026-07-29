package cn.iocoder.yudao.module.system.controller.admin.voice;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelRespVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelSaveReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelSimpleRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import cn.iocoder.yudao.module.system.service.voice.VoiceChannelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 语音渠道")
@RestController
@RequestMapping("system/voice-channel")
public class VoiceChannelController {

    @Resource
    private VoiceChannelService voiceChannelService;

    @PostMapping("/create")
    @Operation(summary = "创建语音渠道")
    @PreAuthorize("@ss.hasPermission('system:voice-channel:create')")
    public CommonResult<Long> createVoiceChannel(@Valid @RequestBody VoiceChannelSaveReqVO createReqVO) {
        return success(voiceChannelService.createVoiceChannel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新语音渠道")
    @PreAuthorize("@ss.hasPermission('system:voice-channel:update')")
    public CommonResult<Boolean> updateVoiceChannel(@Valid @RequestBody VoiceChannelSaveReqVO updateReqVO) {
        voiceChannelService.updateVoiceChannel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除语音渠道")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:voice-channel:delete')")
    public CommonResult<Boolean> deleteVoiceChannel(@RequestParam("id") Long id) {
        voiceChannelService.deleteVoiceChannel(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号列表", required = true)
    @Operation(summary = "批量删除语音渠道")
    @PreAuthorize("@ss.hasPermission('system:voice-channel:delete')")
    public CommonResult<Boolean> deleteVoiceChannelList(@RequestParam("ids") List<Long> ids) {
        voiceChannelService.deleteVoiceChannelList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得语音渠道")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:voice-channel:query')")
    public CommonResult<VoiceChannelRespVO> getVoiceChannel(@RequestParam("id") Long id) {
        VoiceChannelDO channel = voiceChannelService.getVoiceChannel(id);
        return success(BeanUtils.toBean(channel, VoiceChannelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得语音渠道分页")
    @PreAuthorize("@ss.hasPermission('system:voice-channel:query')")
    public CommonResult<PageResult<VoiceChannelRespVO>> getVoiceChannelPage(@Valid VoiceChannelPageReqVO pageVO) {
        PageResult<VoiceChannelDO> pageResult = voiceChannelService.getVoiceChannelPage(pageVO);
        return success(BeanUtils.toBean(pageResult, VoiceChannelRespVO.class));
    }

    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获得语音渠道精简列表", description = "包含被禁用的语音渠道")
    public CommonResult<List<VoiceChannelSimpleRespVO>> getSimpleVoiceChannelList() {
        List<VoiceChannelDO> list = voiceChannelService.getVoiceChannelList();
        list.sort(Comparator.comparing(VoiceChannelDO::getId));
        return success(BeanUtils.toBean(list, VoiceChannelSimpleRespVO.class));
    }

}
