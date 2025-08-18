package cn.iocoder.yudao.module.business.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderRefundStatusEnum {
    REFUND_SUCCESS("refund_successed", "退款成功");

    private final String code;
    private final String name;
}
