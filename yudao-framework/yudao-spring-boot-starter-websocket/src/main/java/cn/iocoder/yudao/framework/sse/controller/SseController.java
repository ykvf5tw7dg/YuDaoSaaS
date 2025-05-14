package cn.iocoder.yudao.framework.sse.controller;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.sse.core.SseEmitterManager;
import cn.iocoder.yudao.framework.web.core.util.WebFrameworkUtils;
import jakarta.annotation.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

/**
 * SSE 控制器
 *
 * @author xiaoxin
 */
@RestController
@RequestMapping("${yudao.sse.path}")
public class SseController {

    @Resource
    private SseEmitterManager sseEmitterManager;

    /**
     * 建立 SSE 连接
     *
     * @return SseEmitter 实例
     */
    @GetMapping(value = "/connect", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter connect() {
        return sseEmitterManager.connect(WebFrameworkUtils.getLoginUserId(), 
                WebFrameworkUtils.getLoginUserToken());
    }

    /**
     * 关闭 SSE 连接
     *
     * @return 操作结果
     */
    @GetMapping("/close")
    public CommonResult<Boolean> close() {
        sseEmitterManager.disconnect(WebFrameworkUtils.getLoginUserId(), 
                WebFrameworkUtils.getLoginUserToken());
        return CommonResult.success(Boolean.TRUE);
    }

    /**
     * 向指定用户的所有会话发送消息
     *
     * @param userId  目标用户编号
     * @param message 要发送的消息内容
     * @return 操作结果
     */
    @GetMapping("/send/{userId}")
    public CommonResult<Boolean> send(@PathVariable Long userId, @RequestParam String message) {
        sseEmitterManager.sendMessageToUser(userId, message);
        return CommonResult.success(Boolean.TRUE);
    }

    /**
     * 向所有用户发送消息
     *
     * @param message 要发送的消息内容
     * @return 操作结果
     */
    @GetMapping("/broadcast")
    public CommonResult<Boolean> broadcast(@RequestParam String message) {
        sseEmitterManager.broadcastMessage(message);
        return CommonResult.success(Boolean.TRUE);
    }

    /**
     * 获取当前连接数
     *
     * @return 当前连接数
     */
    @GetMapping("/connections/count")
    public CommonResult<Integer> getConnectionCount() {
        return CommonResult.success(sseEmitterManager.getConnectionCount());
    }

    /**
     * 获取指定用户的会话数
     *
     * @param userId 用户ID
     * @return 会话数
     */
    @GetMapping("/connections/count/{userId}")
    public CommonResult<Integer> getUserConnectionCount(@PathVariable Long userId) {
        return CommonResult.success(sseEmitterManager.getUserConnectionCount(userId));
    }
}