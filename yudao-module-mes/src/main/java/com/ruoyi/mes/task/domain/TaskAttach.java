package com.ruoyi.mes.task.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class TaskAttach extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long lineId;

    private String lineName;

    private String month;

    private String quantity;

    private String saleOrderCode;

}
