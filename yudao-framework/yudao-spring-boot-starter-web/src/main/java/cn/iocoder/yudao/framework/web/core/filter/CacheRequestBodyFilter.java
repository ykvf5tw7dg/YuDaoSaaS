package cn.iocoder.yudao.framework.web.core.filter;

import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Request Body 缓存 Filter，实现它的可重复读取
 *
 * @author 芋道源码
 */
public class CacheRequestBodyFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
        //      当 exception 发生在Servlet(eg: TokenAuthenticationFilter, xxxFilter),
        // 并且该请求是被springSecurity过滤的请求（比如配置了permit-all_urls的请求），
        // 代码进入到 ApiAccessLogInterceptor 的时候，拿到的是原始的request而不是CacheRequestBodyWrapper，
        // 这时候不能 getBody from request，否则会抛异常 request 已经被消费
        CacheRequestBodyWrapper cacheRequestBodyWrapper = new CacheRequestBodyWrapper(request);
        String body = ServletUtils.getBody(cacheRequestBodyWrapper);
        request.setAttribute(CacheRequestBodyWrapper.CACHE_BODY, body);
        filterChain.doFilter(new CacheRequestBodyWrapper(request), response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // 只处理 json 请求内容
        return !ServletUtils.isJsonRequest(request);
    }

}
