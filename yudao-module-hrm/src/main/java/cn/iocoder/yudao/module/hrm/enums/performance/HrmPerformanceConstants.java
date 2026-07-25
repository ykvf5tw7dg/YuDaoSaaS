package cn.iocoder.yudao.module.hrm.enums.performance;

import java.math.BigDecimal;

// TODO @AI：是不是可以删除了？
/**
 * HRM 绩效常量
 *
 * @author 芋道源码
 */
public interface HrmPerformanceConstants {

    // TODO DONE @AI：结果确认开启时，前端已将申诉超期天数设置为必填，后端同时校验业务条件。
    Integer APPEAL_TIMEOUT_DAYS_DEFAULT = 2;

    // TODO DONE @AI：SaveReqVO 使用 @Max 校验，Service 继续校验条件必填和上限。
    Integer APPEAL_TIMEOUT_DAYS_MAX = 100;

    // TODO DONE @AI：权重由模板、计划评分阶段和员工自定义指标的领域校验统一限制为 0 至 100。
    BigDecimal HUNDRED = BigDecimal.valueOf(100);

}
