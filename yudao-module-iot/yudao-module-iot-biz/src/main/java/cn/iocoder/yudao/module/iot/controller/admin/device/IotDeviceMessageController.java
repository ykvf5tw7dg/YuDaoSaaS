package cn.iocoder.yudao.module.iot.controller.admin.device;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.message.*;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePullMessageDO;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceMessageDO;
import cn.iocoder.yudao.module.iot.dal.tdengine.IotDeviceMessageMapper;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.device.message.IotDeviceMessageService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

@Tag(name = "管理后台 - IoT 设备消息")
@RestController
@RequestMapping("/iot/device/message")
@Validated
public class IotDeviceMessageController {

    @Resource
    private IotDeviceMessageService deviceMessageService;
    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotDeviceMessageMapper deviceMessageMapper;
    @Resource
    private cn.iocoder.yudao.module.iot.service.device.message.IotDevicePullMessageService pullMessageService;

    @GetMapping("/page")
    @Operation(summary = "获得设备消息分页")
    @PreAuthorize("@ss.hasPermission('iot:device:message-query')")
    public CommonResult<PageResult<IotDeviceMessageRespVO>> getDeviceMessagePage(
            @Valid IotDeviceMessagePageReqVO pageReqVO) {
        PageResult<IotDeviceMessageDO> pageResult = deviceMessageService.getDeviceMessagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, IotDeviceMessageRespVO.class));
    }

    @GetMapping("/pair-page")
    @Operation(summary = "获得设备消息对分页")
    @PreAuthorize("@ss.hasPermission('iot:device:message-query')")
    public CommonResult<PageResult<IotDeviceMessageRespPairVO>> getDeviceMessagePairPage(
            @Valid IotDeviceMessagePageReqVO pageReqVO) {
        // 1.1 先按照条件，查询 request 的消息（非 reply）
        pageReqVO.setReply(false);
        PageResult<IotDeviceMessageDO> requestMessagePageResult = deviceMessageService.getDeviceMessagePage(pageReqVO);
        if (CollUtil.isEmpty(requestMessagePageResult.getList())) {
            return success(PageResult.empty());
        }
        // 1.2 接着按照 requestIds，批量查询 reply 消息
        List<String> requestIds = convertList(requestMessagePageResult.getList(), IotDeviceMessageDO::getRequestId);
        List<IotDeviceMessageDO> replyMessageList = deviceMessageService.getDeviceMessageListByRequestIdsAndReply(
                pageReqVO.getDeviceId(), requestIds, true);
        Map<String, IotDeviceMessageDO> replyMessages = convertMap(replyMessageList, IotDeviceMessageDO::getRequestId);

        // 2. 组装结果
        List<IotDeviceMessageRespPairVO> pairMessages = convertList(requestMessagePageResult.getList(),
                requestMessage -> {
            IotDeviceMessageDO replyMessage = replyMessages.get(requestMessage.getRequestId());
            return new IotDeviceMessageRespPairVO()
                    .setRequest(BeanUtils.toBean(requestMessage, IotDeviceMessageRespVO.class))
                    .setReply(BeanUtils.toBean(replyMessage, IotDeviceMessageRespVO.class));
        });
        return success(new PageResult<>(pairMessages, requestMessagePageResult.getTotal()));
    }

    @PostMapping("/send")
    @Operation(summary = "发送消息", description = "可用于设备模拟")
    @PreAuthorize("@ss.hasPermission('iot:device:message-end')")
    public CommonResult<Boolean> sendDeviceMessage(@Valid @RequestBody IotDeviceMessageSendReqVO sendReqVO) {
        deviceMessageService.sendDeviceMessage(BeanUtils.toBean(sendReqVO, IotDeviceMessage.class));
        return success(true);
    }

    @GetMapping("/pull")
    @Operation(summary = "拉取待处理消息", description = "设备拉取离线消息（Pull 模式）")
    @PreAuthorize("@ss.hasPermission('iot:device:message-pull')")
    public CommonResult<List<IotDeviceMessagePullRespVO>> pullMessages(@Valid IotDeviceMessagePullReqVO reqVO) {
        // 1. 拉取消息
        List<IotDevicePullMessageDO> messages = pullMessageService.pullMessages(reqVO.getDeviceId(), reqVO.getLimit());

        // 2. 转换为响应 VO
        List<IotDeviceMessagePullRespVO> respList = messages.stream().map(message -> {
            IotDeviceMessagePullRespVO resp = new IotDeviceMessagePullRespVO();
            resp.setId(message.getId());
            resp.setMessageId(message.getMessageId());
            resp.setMethod(message.getMethod());
            resp.setMessage(JsonUtils.parseObject(message.getMessageContent(), IotDeviceMessage.class));
            resp.setRetryCount(message.getRetryCount());
            resp.setCreateTime(message.getCreateTime());
            resp.setExpireTime(message.getExpireTime());
            return resp;
        }).collect(Collectors.toList());

        return success(respList);
    }

    @PostMapping("/ack")
    @Operation(summary = "确认消息已处理", description = "设备确认已处理离线消息（Pull 模式）")
    @PreAuthorize("@ss.hasPermission('iot:device:message-ack')")
    public CommonResult<Boolean> confirmMessage(@Valid @RequestBody IotDeviceMessageAckReqVO reqVO) {
        pullMessageService.confirmMessage(reqVO.getMessageId(), reqVO.getDeviceId());
        return success(true);
    }

    @GetMapping("/pull-list")
    @Operation(summary = "获取设备离线消息列表", description = "管理后台查询设备的离线消息")
    @PreAuthorize("@ss.hasPermission('iot:device:message-query')")
    public CommonResult<List<IotDeviceMessagePullRespVO>> getPullMessageList(
            @RequestParam("deviceId") Long deviceId,
            @RequestParam(value = "status", required = false) Integer status) {
        // 1. 查询离线消息列表
        List<IotDevicePullMessageDO> messages = pullMessageService.getPullMessageList(deviceId, status);

        // 2. 转换为响应 VO
        List<IotDeviceMessagePullRespVO> respList = messages.stream().map(message -> {
            IotDeviceMessagePullRespVO resp = new IotDeviceMessagePullRespVO();
            resp.setId(message.getId());
            resp.setMessageId(message.getMessageId());
            resp.setMethod(message.getMethod());
            resp.setMessage(JsonUtils.parseObject(message.getMessageContent(), IotDeviceMessage.class));
            resp.setRetryCount(message.getRetryCount());
            resp.setCreateTime(message.getCreateTime());
            resp.setExpireTime(message.getExpireTime());
            return resp;
        }).collect(Collectors.toList());

        return success(respList);
    }

    @DeleteMapping("/pull-delete")
    @Operation(summary = "删除离线消息", description = "管理后台删除设备的离线消息")
    @PreAuthorize("@ss.hasPermission('iot:device:message-delete')")
    public CommonResult<Boolean> deletePullMessage(
            @RequestParam("messageId") Long messageId,
            @RequestParam("deviceId") Long deviceId) {
        pullMessageService.deletePullMessage(messageId, deviceId);
        return success(true);
    }

}