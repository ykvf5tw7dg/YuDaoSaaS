package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class MainTainConfig extends BaseEntity {

    private Long id;
    private String equName;
    private String equCode;
    private String workStation;
    private String maintainIssue;
    private String approver;
    private String status;

}
