package cn.iocoder.yudao.module.fire.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(1_002_000_000, "消防设备不存在");
    ErrorCode IOT_CARD_NOT_EXISTS = new ErrorCode(1_002_000_003, "物联网卡不存在");
    ErrorCode ALARMLOG_NOT_EXISTS = new ErrorCode(1_002_000_004, "报警日志不存在");
    ErrorCode HITCHLOG_NOT_EXISTS = new ErrorCode(1_002_000_005, "主机点位故障日志不存在");
    ErrorCode POINTCODE_NOT_EXISTS = new ErrorCode(1_002_000_006, "点码表记录不存在");
    ErrorCode FIRE_DEFAULT_PRODUCT_NOT_CONFIGURED = new ErrorCode(1_002_000_007, "消防设备默认产品未配置");
    ErrorCode DEVICE_MODEL_NOT_EXISTS = new ErrorCode(1_002_000_008, "设备型号不存在");
    ErrorCode DEVICE_CONTACT_NOT_EXISTS = new ErrorCode(1_002_000_009, "设备联系人不存在");
    ErrorCode DEVICE_CONTACT_MAX_LIMIT = new ErrorCode(1_002_000_010, "设备联系人数量已达上限（14个）");
    ErrorCode COMPANY_CONTACT_NOT_EXISTS = new ErrorCode(1_002_000_011, "企业联系人不存在");
    ErrorCode COMPANY_CONTACT_DUPLICATE = new ErrorCode(1_002_000_012, "该电话号码已存在");
    ErrorCode DEVICE_CONTACT_DUPLICATE = new ErrorCode(1_002_000_013, "该联系人已关联此设备");
    ErrorCode COMPANY_CONTACT_IN_USE = new ErrorCode(1_002_000_014, "该联系人已被设备引用，无法删除");
    ErrorCode FEEDBACKLOG_NOT_EXISTS = new ErrorCode(1_002_000_015, "反馈日志不存在");

}

