package cn.iocoder.yudao.module.hrm.enums.performance;

import java.math.BigDecimal;

/**
 * HRM 绩效常量
 *
 * @author 芋道源码
 */
public interface HrmPerformanceConstants {

    // TODO @AI：这个前端是不是设置个必须填写？
    Integer APPEAL_TIMEOUT_DAYS_DEFAULT = 2;

    // TODO @AI：这个是不是，参数校验里弄下？
    Integer APPEAL_TIMEOUT_DAYS_MAX = 100;

    // TODO @AI：这个是不是参考校验里弄下？
    BigDecimal HUNDRED = BigDecimal.valueOf(100);

}
