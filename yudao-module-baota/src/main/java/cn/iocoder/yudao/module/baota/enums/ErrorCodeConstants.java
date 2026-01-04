package cn.iocoder.yudao.module.baota.enums;


import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * baota 错误码枚举类
 * <p>
 * baota 系统，使用 1_099_100_000 段
 */
public interface ErrorCodeConstants {
    // ========== 客户宝塔信息 1_099_100_000 ==========
    ErrorCode INFO_NOT_EXISTS = new ErrorCode(1_099_100_000, "客户宝塔信息不存在");
}
