package cn.iocoder.yudao.module.note.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode PUBLISH_CONFIG_NOT_EXISTS = new ErrorCode(1_002_100_000, "发布配置不存在");
}
