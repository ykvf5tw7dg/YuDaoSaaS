package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class SpotcheckConfig extends BaseEntity {
    private Integer id;
    private String spotcheckId;
    private Integer spotcheckCycle;
    private String spotcheckFormId;
    private String spotcheckApproveprocessId;
    private String equName;
    private String equNameCode;
    private String workStation;
    private Integer status;
    private Integer approvalStatus;
    private String spotcheckForm;
    private String spotcheckApproveprocess;
    private String spotTimeLast;
    private String spotTimeNext;
    private String spotRemind;
    private Integer equId;


}
