package com.jyc.module.labor.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * labor 模块的 web 组件的 Configuration
 *
 * @author 老丹尼
 */
@Configuration(proxyBeanMethods = false)
public class LaborWebConfiguration {

    /**
     * labor 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi laborGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("labor");
    }

}
