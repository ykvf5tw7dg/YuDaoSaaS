package cn.iocoder.yudao.module.haoka.qetesh;

import feign.Feign;
import feign.Logger.Level;
import feign.Retryer;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import feign.slf4j.Slf4jLogger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenapiAuthClientConfig {

    @Bean
    public OpenapiAuthClient openapiAuthClient(@Value("${openapi-demo.host}") String openapiHost) {
        return Feign.builder()
            .logger(new Slf4jLogger(OpenapiAuthClient.class))
            .encoder(new JacksonEncoder())
            .decoder(new JacksonDecoder())
            .logLevel(Level.FULL)
            .retryer(Retryer.NEVER_RETRY)
            .target(OpenapiAuthClient.class, openapiHost);
    }

}
