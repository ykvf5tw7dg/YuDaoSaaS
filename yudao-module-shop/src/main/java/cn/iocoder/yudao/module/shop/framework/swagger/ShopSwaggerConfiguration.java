package cn.iocoder.yudao.module.shop.framework.swagger;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Shop API 文档分组，只暴露 Shop 管理后台接口。
 */
@Configuration
public class ShopSwaggerConfiguration {

    @Bean
    public GroupedOpenApi shopGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("shop");
    }

}
