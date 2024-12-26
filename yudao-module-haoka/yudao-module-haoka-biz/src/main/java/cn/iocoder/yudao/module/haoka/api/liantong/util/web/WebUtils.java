package cn.iocoder.yudao.module.haoka.api.liantong.util.web;


import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;

import static cn.iocoder.yudao.module.haoka.api.liantong.base.constant.HttpConstant.*;

/**
 * Http请求工具类
 *
 * @author yandq
 * @since 2022-03-28
 */
public class WebUtils {

    private final static boolean IGNORE_SSL_CHECK = true;
    private final static boolean IGNORE_HOST_CHECK = true;

    public static String doPost(String url, String jsonString, int connectTimeout, int readTimeout) throws IOException {
        return doPost(url, jsonString, connectTimeout, readTimeout, null);
    }

    public static String doPost(String url, String jsonString, int connectTimeout, int readTimeout, Proxy proxy) throws IOException {
        byte[] content = new byte[0];
        if (jsonString!=null && !jsonString.trim().isEmpty()) {
            content = jsonString.getBytes(DEFAULT_CHARSET);
        }
        return doPost(url, content, connectTimeout, readTimeout, proxy);
    }

    private static String doPost(String url, byte[] content, int connectTimeout, int readTimeout, Proxy proxy) throws IOException {
        HttpURLConnection conn = null;
        OutputStream out = null;
        BufferedReader reader = null;
        String result = "";
        try {
            conn = getConnection(new URL(url), proxy, connectTimeout, readTimeout);
            out = conn.getOutputStream();
            out.write(content);
            if (conn.getResponseCode() == CODE_200) {
                reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                result = reader.readLine();
            }

        } finally {
            if (reader != null) {
                reader.close();
            }
            if (out != null) {
                out.close();
            }
            if (conn != null) {
                conn.disconnect();
            }
        }

        return result;
    }

    private static HttpURLConnection getConnection(URL url, Proxy proxy, int connectTimeout, int readTimeout) throws IOException {
        HttpURLConnection conn;
        if (proxy == null) {
            conn = (HttpURLConnection) url.openConnection();
        } else {
            conn = (HttpURLConnection) url.openConnection(proxy);
        }
        if (conn instanceof HttpsURLConnection) {
            HttpsURLConnection connHttps = (HttpsURLConnection) conn;
            if (IGNORE_SSL_CHECK) {
                try {
                    SSLContext ctx = SSLContext.getInstance(TLS);
                    ctx.init(null, new TrustManager[]{new TrustAllTrustManager()}, new SecureRandom());
                    connHttps.setSSLSocketFactory(ctx.getSocketFactory());
                    connHttps.setHostnameVerifier((hostname, session) -> true);
                } catch (Exception e) {
                    throw new IOException(e.toString());
                }
            } else if (IGNORE_HOST_CHECK) {
                connHttps.setHostnameVerifier((hostname, session) -> true);
            }
            conn = connHttps;
        }
        conn.setConnectTimeout(connectTimeout);
        conn.setReadTimeout(readTimeout);
        conn.setRequestMethod(METHOD_POST);
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setUseCaches(false);
        conn.setRequestProperty("Connection", CONNECTION);
        conn.setRequestProperty("Charset", DEFAULT_CHARSET);
        conn.setRequestProperty("Content-Type", CONTENT_TYPE);
        conn.setRequestProperty("accept", ACCEPT);
        return conn;
    }

    public static String getStreamAsString(InputStream stream, String charset) throws IOException {
        try {
            Reader reader = new InputStreamReader(stream, charset);
            StringBuilder response = new StringBuilder();
            final char[] buff = new char[1024];
            int read;
            while ((read = reader.read(buff)) > 0) {
                response.append(buff, 0, read);
            }
            return response.toString();
        } finally {
            if (stream != null) {
                stream.close();
            }
        }
    }
}
