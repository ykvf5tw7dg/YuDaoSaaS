package cn.iocoder.yudao.framework.sse.controller;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.sse.core.SseEmitterManager;
import cn.iocoder.yudao.framework.web.core.util.WebFrameworkUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
    public SseEmitter connect(HttpServletRequest request) {
        return sseEmitterManager.connect(WebFrameworkUtils.getLoginUserId(), WebFrameworkUtils.getLoginUserType(request));
    }

    /**
     * 关闭 SSE 连接
     *
     * @return 操作结果
     */
    @GetMapping("/close")
    public CommonResult<Boolean> close(HttpServletRequest request) {
        sseEmitterManager.disconnect(WebFrameworkUtils.getLoginUserType(request), WebFrameworkUtils.getLoginUserId());
        return CommonResult.success(Boolean.TRUE);
    }

}