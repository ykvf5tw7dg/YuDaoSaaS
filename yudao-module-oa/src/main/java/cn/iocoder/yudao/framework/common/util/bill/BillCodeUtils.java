package cn.iocoder.yudao.framework.common.util.bill;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.common.enums.BillTypeEnum;
import cn.iocoder.yudao.framework.common.enums.SystemEnum;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * 单据编号生成工具类
 * 生成格式：系统代码+前缀+"-"+日期+流水号
 *
 * @author gnomeshgh
 */
@Component
public class BillCodeUtils {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private static final String REDIS_KEY_PREFIX = "bill_code";
    private static final String SEPARATOR = "-";
    private static final int SEQUENCE_LENGTH = 5;

    public String generate(String sysCode, String billTypeCode) {
        String dateStr = DateUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        String redisKey = REDIS_KEY_PREFIX + ":" + sysCode + ":" + billTypeCode + ":" + dateStr;
        Long sequenceNo = stringRedisTemplate.opsForValue().increment(redisKey);
        stringRedisTemplate.expire(redisKey, Duration.ofDays(2L));
        return sysCode + billTypeCode + SEPARATOR + dateStr + String.format("%0" + SEQUENCE_LENGTH + "d", sequenceNo);
    }

    public static String generateBillCode(SystemEnum sysEnum, BillTypeEnum billTypeEnum) {
        return SpringUtils.getBean(BillCodeUtils.class).generate(sysEnum.getCode(), billTypeEnum.getTypeCode());
    }
}
