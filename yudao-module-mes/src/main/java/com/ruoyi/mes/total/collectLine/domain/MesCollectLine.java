package com.ruoyi.mes.total.collectLine.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.Date;

/**
 * 环缝焊机产量统计报表（产线）
 */
@Data
public class MesCollectLine extends BaseEntity {
    // 日期
    private Date updateTime;
    //产线
    private String productionLine;
    // 产线数量
    private Long productionLineCount;


}
