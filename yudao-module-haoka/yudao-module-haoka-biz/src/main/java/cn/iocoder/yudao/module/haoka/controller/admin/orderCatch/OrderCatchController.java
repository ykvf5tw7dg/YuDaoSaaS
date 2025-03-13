package cn.iocoder.yudao.module.haoka.controller.admin.orderCatch;


import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.Message;
import cn.iocoder.yudao.module.haoka.service.orderCatch.OrderCatchService;
import cn.iocoder.yudao.module.haoka.service.orderCatch.OrderMessageProducer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.scheduling.annotation.Async;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "抓取订单")
@RestController
@RequestMapping("/haoka/orderCatch")
@Validated
@PermitAll
public class OrderCatchController {

    @Resource
    private OrderCatchService orderCatchService;
    @Resource
    OrderMessageProducer orderMessageProducer;
    @PermitAll
    @RequestMapping("/catch")
    @Operation(summary = "抓取订单")
    public String catchOrders(@Valid @RequestBody List<Message<String>> messages) {
        // 异步处理订单数据
//        execCatchOrders(messages);
        orderMessageProducer.sendSmsSendMessage(messages);
        // 立即返回推送所需的响应数据
        return "{\"code\":0,\"msg\":\"success\"}";
    }

    /**
     * 异步处理订单数据
     * @param messages
     */
    @Async
    public void execCatchOrders(List<Message<String>> messages) {
        TenantContextHolder.setTenantId(162L);
        orderCatchService.catchOrders(messages);
    }

}
