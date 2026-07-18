package cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.pushchannel.GoViewPushChannelConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushChannelDO;
import cn.iocoder.yudao.module.report.service.goview.pushchannel.GoViewPushChannelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushSendReqVO;
import cn.iocoder.yudao.module.report.service.goview.pushchannel.GoViewPushRuntimeService;
@Tag(name = "管理后台 - GoView 推送渠道")
@RestController
@RequestMapping("/report/go-view/push-channel")
@Validated
public class GoViewPushChannelController {

    @Resource
    private GoViewPushChannelService goViewPushChannelService;
    @Resource
    private GoViewPushRuntimeService goViewPushRuntimeService;

    @PostMapping("/create")
    @Operation(summary = "创建推送渠道")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:create')")
    public CommonResult<Long> createPushChannel(@Valid @RequestBody GoViewPushChannelSaveReqVO reqVO) {
        return success(goViewPushChannelService.createPushChannel(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新推送渠道")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:update')")
    public CommonResult<Boolean> updatePushChannel(@Valid @RequestBody GoViewPushChannelSaveReqVO reqVO) {
        goViewPushChannelService.updatePushChannel(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除推送渠道")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:delete')")
    public CommonResult<Boolean> deletePushChannel(@RequestParam("id") Long id) {
        goViewPushChannelService.deletePushChannel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得推送渠道")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:query')")
    public CommonResult<GoViewPushChannelRespVO> getPushChannel(@RequestParam("id") Long id) {
        GoViewPushChannelDO pushChannel = goViewPushChannelService.getPushChannel(id);
        return success(GoViewPushChannelConvert.INSTANCE.convert(pushChannel));
    }

    @GetMapping("/list")
    @Operation(summary = "获得推送渠道列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:query')")
    public CommonResult<List<GoViewPushChannelRespVO>> getPushChannelList() {
        return success(GoViewPushChannelConvert.INSTANCE.convertList(goViewPushChannelService.getPushChannelList()));
    }

    @PostMapping("/send")
    @Operation(summary = "发送或测试消息通道")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-channel:update')")
    public CommonResult<Boolean> send(@Valid @RequestBody GoViewPushSendReqVO reqVO) {
        goViewPushRuntimeService.send(reqVO);
        return success(true);
    }
}
