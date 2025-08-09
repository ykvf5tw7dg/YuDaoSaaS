package cn.iocoder.yudao.framework.crypto.config;

import cn.iocoder.yudao.framework.web.config.YudaoWebAutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@AutoConfiguration(after = YudaoWebAutoConfiguration.class)
@ComponentScan(basePackages = "cn.iocoder.yudao.framework.crypto")
@EnableConfigurationProperties(YudaoCryptoProperties.class)
public class YudaoCryptoAutoConfiguration {}
