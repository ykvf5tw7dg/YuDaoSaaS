package cn.iocoder.yudao.module.haoka.qetesh;

import feign.Headers;
import feign.RequestLine;
import lombok.Data;

@Headers({
    "Content-Type: application/json"
})
public interface OpenapiAuthClient {

    @RequestLine("POST /oauth/v1/token")
    ServiceResponse<GetTokeResponse> getToken(GetTokenRequest request);

    @Data
    class GetTokeResponse {
        private String token;
        private Integer timeExpire;
    }

    @Data
    class GetTokenRequest {
        private String appKey;

        private String appSecret;
    }
}
