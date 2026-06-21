package cn.iocoder.yudao.module.shop.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Shop 数据安全任务状态枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopSecurityTaskStatusEnum {

    PROCESSING(10, "处理中"),
    SUCCESS(20, "成功"),
    FAILED(30, "失败");

    private final Integer status;
    private final String name;

}
