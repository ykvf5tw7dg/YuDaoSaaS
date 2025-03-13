package cn.iocoder.yudao.module.haoka.api.liantong.util.web;

import javax.net.ssl.X509TrustManager;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/**
 * 自定义实现的X509TrustManager
 *
 * @author yandq
 * @since 2022-03-28
 */
public class TrustAllTrustManager implements X509TrustManager {
    public TrustAllTrustManager() {
    }

    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }

    @Override
    public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
    }

    @Override
    public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
    }
}
