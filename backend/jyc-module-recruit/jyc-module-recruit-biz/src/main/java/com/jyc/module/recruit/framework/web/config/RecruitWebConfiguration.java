package com.jyc.module.recruit.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import com.jyc.module.recruit.config.AssistantProperties;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * recruit 模块的 web 组件的 Configuration
 *
 * @author 老丹尼
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties({AssistantProperties.class})
public class RecruitWebConfiguration {

    /**
     * recruit 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi recruitGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("recruit");
    }

}
