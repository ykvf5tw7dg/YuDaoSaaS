package cn.iocoder.yudao.framework.ratelimiter.core.keyresolver.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.iocoder.yudao.framework.ratelimiter.core.annotation.RateLimiter;
import cn.iocoder.yudao.framework.ratelimiter.core.keyresolver.RateLimiterKeyResolver;
import cn.iocoder.yudao.framework.web.core.util.WebFrameworkUtils;
import org.aspectj.lang.JoinPoint;

import java.util.Optional;

/**
 * 游客级别的限流 Key 解析器，使用方法名 + 方法参数 + userId + ，组装成一个 Key
 *
 * @author 芋道源码
 */
public class GuestRateLimiterKeyResolver implements RateLimiterKeyResolver {
    @Override
    public String resolver(JoinPoint joinPoint, RateLimiter rateLimiter) {

        String methodName = joinPoint.getSignature().toString();
        String argsStr = StrUtil.join(",", joinPoint.getArgs());
        Long userId = WebFrameworkUtils.getLoginUserId();
        Integer userType = WebFrameworkUtils.getLoginUserType();
        // 获取客户表crm_custom中deal_status字段的值
        // 假设你有一个方法来获取该值
        // TODO 查询审核通过的合同信息，根据合同结束时间判断是否已付费
        // TODO 定时任务检查订单有效期，需要在CRM中更新用户的已付费状态deal_status字段
        Integer dealStatus = 0;
//        Integer dealStatus = getDealStatusFromCrmCustom(userId);
        // 获取用户付费状态
        return SecureUtil.md5(methodName + argsStr + userId + userType + dealStatus);
    }
}
