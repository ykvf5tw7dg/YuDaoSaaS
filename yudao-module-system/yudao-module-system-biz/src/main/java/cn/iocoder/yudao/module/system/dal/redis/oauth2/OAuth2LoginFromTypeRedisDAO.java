package cn.iocoder.yudao.module.system.dal.redis.oauth2;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static cn.iocoder.yudao.module.system.dal.redis.RedisKeyConstants.OAUTH2_ACCESS_TOKEN;
import static cn.iocoder.yudao.module.system.dal.redis.RedisKeyConstants.OAUTH2_LOGIN_FROM_TYPE;

/**
 * {@link OAuth2AccessTokenDO} 的 RedisDAO
 * 登录来源的缓存标记 by panda 25.04.23
 * 1. 缓存标记的key为：OAUTH2_LOGIN_FROM_TYPE ： userId + "_" + loginFromTypeName
 * @author 芋道源码
 */
@Repository
public class OAuth2LoginFromTypeRedisDAO {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public String get(String loginFromTypeName, OAuth2AccessTokenDO accessTokenDO) {
        String redisKey = formatKey(accessTokenDO.getUserId()+"_"+loginFromTypeName);
        return stringRedisTemplate.opsForValue().get(redisKey);
    }

    public void set(String loginFromTypeName, OAuth2AccessTokenDO accessTokenDO) {
        String redisKey = formatKey(accessTokenDO.getUserId()+"_"+loginFromTypeName);
        long time = LocalDateTimeUtil.between(LocalDateTime.now(), accessTokenDO.getExpiresTime(), ChronoUnit.SECONDS);
        if (time > 0) {
            stringRedisTemplate.opsForValue().set(redisKey, accessTokenDO.getAccessToken(), time, TimeUnit.SECONDS);
        }
    }

    private static String formatKey(String userIdLoginFromTypeName) {
        return String.format(OAUTH2_LOGIN_FROM_TYPE, userIdLoginFromTypeName);
    }

}
