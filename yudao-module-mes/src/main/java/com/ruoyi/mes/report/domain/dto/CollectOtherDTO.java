package com.ruoyi.mes.report.domain.dto;

import lombok.Data;
import oshi.jna.platform.mac.SystemB;

/**
 * Created by FanXY on 2024/9/13
 */
@Data
public class CollectOtherDTO {

    private Long id;
    private String fieldValue;
    private String fieldId;
    private String updateTime;
    private String mesCode;
    private String tableName;
}
