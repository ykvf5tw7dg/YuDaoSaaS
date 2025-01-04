package cn.iocoder.yudao.module.haoka.api.liantong.client;

import cn.iocoder.yudao.module.haoka.api.liantong.base.exception.ApiException;
import cn.iocoder.yudao.module.haoka.api.liantong.base.logger.ZopLogger;
import cn.iocoder.yudao.module.haoka.api.liantong.base.logger.ZopLoggerFactory;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.AttachedBean;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.ReqBean;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.ReqHeadBean;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.ZopBaseRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.util.*;
import cn.iocoder.yudao.module.haoka.api.liantong.util.web.WebUtils;
import com.alibaba.fastjson.JSONObject;
import cn.iocoder.yudao.module.haoka.api.liantong.base.constant.HttpConstant;
import cn.iocoder.yudao.module.haoka.api.liantong.base.constant.NumberConstant;
import cn.iocoder.yudao.module.haoka.api.liantong.base.constant.RspCodeConstant;

import java.util.Date;
import java.util.UUID;

import static cn.iocoder.yudao.module.haoka.api.liantong.base.constant.RspCodeConstant.ZOP_SDK;

/**
 * Zop请求端
 *
 * @author yandq
 * @since 2022-03-28
 */
public class ZopHttpClient implements ZopClient {

    private static final ZopLogger LOG = ZopLoggerFactory.getLogger(ZopHttpClient.class);

    /**
     * API 服务地址
     */
    protected String reqUrl;

    /**
     * 合作方唯一编码
     */
    protected String appCode;
    /**
     * 客户端身份验证码
     */
    protected String hmac;
    /**
     * 客户端秘钥
     */
    protected String aes;
    /**
     * 连接超时时间
     */
    protected int connectTimeout;
    /**
     * 读写超时时间
     */
    protected int readTimeout;

    protected String uuid;

    public ZopHttpClient(String appCode, String hmac, String aes) {
        this.appCode = appCode;
        this.hmac = hmac;
        this.aes = aes;
        this.connectTimeout = 3000;
        this.readTimeout = 10000;
    }

    public ZopHttpClient(String appCode, String hmac, String aes, int connectTimeout) {
        this(appCode, hmac, aes);
        this.connectTimeout = connectTimeout;
        this.readTimeout = 10000;
    }

    public ZopHttpClient(String appCode, String hmac, String aes, int connectTimeout, int readTimeout) {
        this(appCode, hmac, aes, connectTimeout);
        this.readTimeout = readTimeout;
    }

    public ZopHttpClient(String reqUrl, String appCode, String hmac, String aes) {
        this(appCode, hmac, aes);
        this.reqUrl = reqUrl;
    }

    public ZopHttpClient(String reqUrl, String appCode, String hmac, String aes, int connectTimeout) {
        this(appCode, hmac, aes, connectTimeout);
        this.reqUrl = reqUrl;
    }

    public ZopHttpClient(String reqUrl, String appCode, String hmac, String aes, int connectTimeout, int readTimeout) {
        this(appCode, hmac, aes, connectTimeout, readTimeout);
        this.reqUrl = reqUrl;
    }


    @Override
    public <T extends ZopResponse> T execute(ZopRequest<T> request) {
        return execute(request, NumberConstant.NUMBER_1);
    }

    @Override
    public <T extends ZopResponse> T execute(ZopRequest<T> request, String reqSecTag) {
        try {
            // FieldValidateUtils.validateAllField(request);
            StringBuilder sb = new StringBuilder(StringUtils.isEmpty(reqUrl) ? HttpConstant.DEFAULT_URL : reqUrl);
            sb.append(request.getPath());
            LOG.info("ZOP【" + request.getPathName() + "】请求地址URL=" + sb.toString());
            if (NumberConstant.NUMBER_0.equals(reqSecTag)) {
                ZopBaseRequest<ReqBean<ZopRequest<T>>> zopBaseRequest = new ZopBaseRequest<>(appCode);
                makeParams(appCode, hmac, request, zopBaseRequest);
                LOG.info("ZOP【" + request.getPathName() + "】请求参数Req=" + JSONObject.toJSONString(zopBaseRequest));
                String result = WebUtils.doPost(sb.toString(), JSONObject.toJSONString(zopBaseRequest), connectTimeout, readTimeout);
                return JSONObject.parseObject(result, request.getResponseClass());
            } else if (NumberConstant.NUMBER_1.equals(reqSecTag)) {
                ZopBaseRequest<String> zopBaseRequest = new ZopBaseRequest<>(appCode);
                makeEncryptParams(appCode, hmac, aes, request, zopBaseRequest);
                LOG.info("ZOP【" + request.getPathName() + "】请求参数Req=" + JSONObject.toJSONString(zopBaseRequest));
                String result = WebUtils.doPost(sb.toString(), JSONObject.toJSONString(zopBaseRequest), connectTimeout, readTimeout);
                LOG.info("ZOP【" + request.getPathName() + "】响应参数Rsq=" + result);
                return JSONObject.parseObject(result, request.getResponseClass());
            } else {
                throw new ApiException(RspCodeConstant.ERROR_5, "加密标[reqSecTag]只允许0和1");
            }
        } catch (ApiException e) {
//            e.printStackTrace();
            LOG.error("ZOP请求异常 e=" + e);
            return BaseRspUtils.fail(uuid, e.getErrCode(), e.getErrMsg(), request.getResponseClass());

        } catch (Exception e) {
//            e.printStackTrace();
            LOG.error("ZOP【" + request.getPathName() + "】请求异常 e=" + e);
            return BaseRspUtils.fail(uuid, RspCodeConstant.ERROR_99, "ZOP请求异常", request.getResponseClass());
        }
    }

    private <T extends ZopResponse> void makeParams(String appCode, String hmac, ZopRequest<T> request,
                                                    ZopBaseRequest<ReqBean<ZopRequest<T>>> zopBaseRequest) {
        try {
            ReqBean<ZopRequest<T>> reqBean = new ReqBean<>();
            makeReqBean(appCode, hmac, request, reqBean);
            zopBaseRequest.setReqObj(reqBean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private <T extends ZopResponse> void makeEncryptParams(String appCode, String hmac, String aes,
                                                           ZopRequest<T> request, ZopBaseRequest<String> zopBaseRequest) {
        try {
            ReqBean<ZopRequest<T>> reqBean = new ReqBean<>();
            makeReqBean(appCode, hmac, request, reqBean);
            ZopBaseRequest<ReqBean<ZopRequest<T>>> zopBaseRequestDe = new ZopBaseRequest<>(zopBaseRequest.getAppCode());
            zopBaseRequestDe.setReqObj(reqBean);
            LOG.info("ZOP【" + request.getPathName() + "】明文请求参数Req=" + JSONObject.toJSONString(zopBaseRequestDe));
            zopBaseRequest.setReqObj(SecurityUtils.encrypt(aes, JSONObject.toJSONString(reqBean)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        String decode = SecurityUtils.decode("uH6eH0iGoFsgsfOHOF/kUw==", "7SOrSwQ3hNy9lKM6l0CyRUslkpsrDmYDccvGSnN7gQUmSN9zJYshobRChkLfBg4LIfVNfVdrtfXoPXvEUNP3qIE3zcAVFJwtHtpp2f7NE3+rz5d50ahbnP6BYVhSV3aekBgsyOfUPyOb4mMnbGMXKGImMUgEFJ+H2cPl/E71V+WBDyRlOSKalYGP30EvpKqxu2Q/5VANAhGeerP4mSR1xqeQRbTn1eRUeUATx2kZc7wUTdD1oC0l2xTbDC1bPtOJ6JvwPIOt/HHp1SpaHxb3gTEmQKds6o7Deawumlp+mdx/pLQl30sYQz5vY9NDGeOhjeSj8jE/VPFGPuFOzVEEJJakRbBVksLxNV4mpdeY2e/yChjKXWMdniaioUf1YzQRTGHpTGP8ua32buMOJwvt2f70eYXE6MskTglfP5XUhpFDNug5DD/XmlG4yT7S55/d6XRT79ZGCTtc9C1JkWBxtLPjsCDpHl2Ep7v7C1H9u3mXMjR01VyG/dwh3tb2HDUjLOKX6e9TyIIOV21no/P/8rPRpq1Nk/b5G/+/Zs/43DTc8eK+2kiUv/MnZo7zWna/nPXpf9QzRwhY0CUiemGDC9UHGa2veTYCVSO6PcDRfgpDmFQDYKoeoUfcJZ30wJds/yycQHC9tvF89rJRMRUPqA5uIBW97z+5cB5nc7DQ3INdhPSibiKOlrQS/7HQoPVvFSncZSV6cM3HoprnK4UHV49d0acELYnu+2VSEb1+sKo=");
        System.out.println(decode);
    }

    private <T extends ZopResponse> void makeReqBean(String appCode, String hmac, ZopRequest<T> request, ReqBean<ZopRequest<T>> reqBean) throws Exception {
        ReqHeadBean head = new ReqHeadBean();
        head.setTimestamp(DateUtils.format(new Date()));
        head.setUuid(String.valueOf(UUID.randomUUID()));
        head.setSign(SignUtils.makeSign(head, appCode, hmac));
        AttachedBean attached = new AttachedBean();
        attached.setMediaInfo(ZOP_SDK);
        reqBean.setHead(head);
        reqBean.setBody(request);
        reqBean.setAttached(attached);
    }

}
