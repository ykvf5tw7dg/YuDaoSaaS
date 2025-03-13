package cn.iocoder.yudao.module.haoka.qetesh;

//import com.kxjl.qeteshopenapidemo.OpenapiAuthClient.GetTokeResponse;
//import com.kxjl.qeteshopenapidemo.OpenapiAuthClient.GetTokenRequest;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TokenRequestInterceptor implements RequestInterceptor {

    @Autowired
    private OpenapiAuthClient openapiAuthClient;

    @Value("${openapi-demo.appKey}")
    private String appKey;

    @Value("${openapi-demo.appSecret}")
    private String appSecret;

    @Override
    public void apply(RequestTemplate template) {
        if (template.request().url()
            .contains("/oauth/v1/token")) {
            return;
        }
        OpenapiAuthClient.GetTokenRequest request = new OpenapiAuthClient.GetTokenRequest();
        request.setAppKey(appKey);
        request.setAppSecret(appSecret);
        ServiceResponse<OpenapiAuthClient.GetTokeResponse> response = openapiAuthClient.getToken(request);
        if (response.getCode() != 0) {
            log.warn("获取token失败");
        }
        template.header("Authorization", "Bearer " + response.getData().getToken());
    }
}
