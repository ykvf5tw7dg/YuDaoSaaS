package com.jyc.module.pms.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * pms 模块的 web 组件的 Configuration
 *
 * @author 老丹尼
 */
@Configuration(proxyBeanMethods = false)
public class PmsWebConfiguration {

    /**
     * pms 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi pmsGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("pms");
    }

}
