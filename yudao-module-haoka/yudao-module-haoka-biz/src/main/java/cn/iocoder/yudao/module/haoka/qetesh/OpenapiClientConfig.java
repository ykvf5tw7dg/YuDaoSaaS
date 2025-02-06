package cn.iocoder.yudao.module.haoka.qetesh;

import feign.Feign;
import feign.Logger.Level;
import feign.Retryer;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import feign.slf4j.Slf4jLogger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class OpenapiClientConfig {

    @Bean
    public OpenapiClient openapiClient(@Value("${openapi-demo.host}") String openapiHost,
        TokenRequestInterceptor tokenRequestInterceptor) {
        return Feign.builder()
            .logger(new Slf4jLogger(OpenapiClient.class))
            .encoder(new JacksonEncoder())
            .decoder(new JacksonDecoder())
            .requestInterceptor(tokenRequestInterceptor)
            .logLevel(Level.FULL)
            .retryer(Retryer.NEVER_RETRY)
            .target(OpenapiClient.class, openapiHost);
    }
}
