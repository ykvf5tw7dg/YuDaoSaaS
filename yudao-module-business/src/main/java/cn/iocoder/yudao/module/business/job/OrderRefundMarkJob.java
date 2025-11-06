package cn.iocoder.yudao.module.business.job;

import org.springframework.stereotype.Component;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.business.service.settlement.SettlementService;
import jakarta.annotation.Resource;

@Component
public class OrderRefundMarkJob implements JobHandler {

    @Resource
    private SettlementService settlementService;

    @Override
    @TenantJob
    public String execute(String param) {
        settlementService.markRefundOrder();
        return "退款标记任务执行成功";
    }
}
