package cn.iocoder.yudao.module.fire.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(1_002_000_000, "消防设备不存在");
    ErrorCode COMPANY_NOT_EXISTS = new ErrorCode(1_002_000_001, "企业不存在");
    ErrorCode COMPANYPLACE_NOT_EXISTS = new ErrorCode(1_002_000_002, "场所不存在");
    ErrorCode IOT_CARD_NOT_EXISTS = new ErrorCode(1_002_000_003, "物联网卡不存在");
    ErrorCode ALARMLOG_NOT_EXISTS = new ErrorCode(1_002_000_004, "报警日志不存在");
    ErrorCode HITCHLOG_NOT_EXISTS = new ErrorCode(1_002_000_005, "主机点位故障日志不存在");
    ErrorCode POINTCODE_NOT_EXISTS = new ErrorCode(1_002_000_006, "点码表记录不存在");
    ErrorCode FIRE_DEFAULT_PRODUCT_NOT_CONFIGURED = new ErrorCode(1_002_000_007, "消防设备默认产品未配置");
    ErrorCode DEVICE_MODEL_NOT_EXISTS = new ErrorCode(1_002_000_008, "设备型号不存在");

}

