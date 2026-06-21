package cn.iocoder.yudao.module.shop.framework.security;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ShopSensitiveAccessAspect {

    public static final String HEADER_NAME = "X-Shop-Sensitive-Password";
    public static final String TOKEN_HEADER_NAME = "X-Shop-Sensitive-Token";

    @Resource
    private HttpServletRequest request;
    @Resource
    private ShopSensitiveAccessService sensitiveAccessService;

    @Before("@annotation(cn.iocoder.yudao.module.shop.framework.security.ShopSensitiveAccess)"
            + " || @within(cn.iocoder.yudao.module.shop.framework.security.ShopSensitiveAccess)")
    public void validateSensitiveAccess() {
        sensitiveAccessService.validateAccess(request.getHeader(HEADER_NAME), request.getHeader(TOKEN_HEADER_NAME));
    }

}
