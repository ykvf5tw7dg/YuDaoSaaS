package com.ruoyi.mes.total.collect.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.Date;

/**
 * 环缝焊机产量统计（单台机器）
 */
@Data
public class MesCollect extends BaseEntity {

    private String mesCode;

    private Date updateTime;

    private Long productCount;

}
