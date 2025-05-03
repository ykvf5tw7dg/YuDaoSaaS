package com.jyc.module.pelegant.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * pelegant 模块的 web 组件的 Configuration
 *
 * @author 老丹尼
 */
@Configuration(proxyBeanMethods = false)
public class PelegantWebConfiguration {

    /**
     * pelegant 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi pelegantGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("pelegant");
    }

}
