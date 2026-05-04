package com.jyc.module.recruit.controller.admin.dto.response;

/**
 * 百分比统计公共接口
 */
public interface PercentageStats {

    Long getCount();

    PercentageStats setPercentage(Double percentage);
}
