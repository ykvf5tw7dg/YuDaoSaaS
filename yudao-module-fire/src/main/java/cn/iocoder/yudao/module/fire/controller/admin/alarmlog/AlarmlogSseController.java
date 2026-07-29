package cn.iocoder.yudao.module.fire.controller.admin.alarmlog;

import cn.iocoder.yudao.module.fire.framework.sse.SseEmitterManager;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

/**
 * 报警日志 SSE 订阅端点。
 *
 * 大屏页面通过该接口建立长连接，实时接收指定场所的报警推送。
 * 鉴权走标准 Bearer token（{@code TokenAuthenticationFilter}），async dispatch 已被 security 放行，无需额外配置。
 */
@Tag(name = "管理后台 - 报警日志 SSE")
@RestController
@RequestMapping("/fire/alarmlog")
public class AlarmlogSseController {

    @Resource
    private SseEmitterManager sseEmitterManager;

    @GetMapping("/sse")
    @Operation(summary = "订阅报警日志实时推送(SSE)")
    @Parameter(name = "tenantCode", description = "场所编码", required = true)
    public SseEmitter subscribe(@RequestParam("tenantCode") String tenantCode) {
        SseEmitter emitter = new SseEmitter(SseEmitterManager.SSE_TIMEOUT);
        sseEmitterManager.addConnection(tenantCode, emitter);
        // 立即发送 ready 帧，便于前端感知连接已建立
        try {
            emitter.send(SseEmitter.event()
                    .name("ready")
                    .data("{\"tenantCode\":\"" + tenantCode + "\"}"));
        } catch (IOException e) {
            emitter.completeWithError(e);
        }
        return emitter;
    }

}
