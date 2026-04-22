package com.jyc.module.recruit.ocr.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * OCR渠道枚举
 */
@Getter
@AllArgsConstructor
public enum OcrChannelEnum {

    ALIYUN("ALIYUN", "阿里云OCR"),
    TENCENT("TENCENT", "腾讯云OCR"),
    MOCK("MOCK", "Mock测试");

    /**
     * 编码
     */
    private final String code;
    /**
     * 名字
     */
    private final String name;

    public static OcrChannelEnum getByCode(String code) {
        return ArrayUtil.firstMatch(o -> o.getCode().equals(code), values());
    }
}