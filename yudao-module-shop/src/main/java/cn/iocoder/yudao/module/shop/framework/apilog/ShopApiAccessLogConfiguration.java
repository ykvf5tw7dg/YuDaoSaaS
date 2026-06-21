package cn.iocoder.yudao.module.shop.framework.apilog;

import cn.iocoder.yudao.framework.apilog.core.filter.ApiAccessLogFilter;
import cn.iocoder.yudao.framework.common.biz.infra.logger.ApiAccessLogCommonApi;
import cn.iocoder.yudao.framework.common.enums.WebFilterOrderEnum;
import cn.iocoder.yudao.framework.web.config.WebProperties;
import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 本地关闭全局访问日志时，仍为 Shop 接口记录访问日志。
 */
@Configuration
@ConditionalOnProperty(prefix = "yudao.access-log", name = "enable", havingValue = "false")
public class ShopApiAccessLogConfiguration {

    @Bean
    @ConditionalOnProperty(prefix = "shop.access-log", name = "enabled", havingValue = "true", matchIfMissing = true)
    public FilterRegistrationBean<ShopApiAccessLogFilter> shopApiAccessLogFilter(
            WebProperties webProperties,
            @Value("${spring.application.name}") String applicationName,
            ApiAccessLogCommonApi apiAccessLogApi) {
        return createFilterBean(new ShopApiAccessLogFilter(webProperties, applicationName, apiAccessLogApi),
                WebFilterOrderEnum.API_ACCESS_LOG_FILTER);
    }

    private static <T extends Filter> FilterRegistrationBean<T> createFilterBean(T filter, Integer order) {
        FilterRegistrationBean<T> bean = new FilterRegistrationBean<>(filter);
        bean.setOrder(order);
        return bean;
    }

    private static class ShopApiAccessLogFilter extends ApiAccessLogFilter {

        private final WebProperties webProperties;

        ShopApiAccessLogFilter(WebProperties webProperties, String applicationName,
                               ApiAccessLogCommonApi apiAccessLogApi) {
            super(webProperties, applicationName, apiAccessLogApi);
            this.webProperties = webProperties;
        }

        @Override
        protected boolean shouldNotFilter(HttpServletRequest request) {
            if (super.shouldNotFilter(request)) {
                return true;
            }
            String apiUri = request.getRequestURI().substring(request.getContextPath().length());
            return !apiUri.startsWith(webProperties.getAdminApi().getPrefix() + "/shop/");
        }

    }

}
