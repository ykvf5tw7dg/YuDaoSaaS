package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;


@Data
public class SpotcheckRepairReport extends BaseEntity {

    private Long id;
    private String  equCode;
    private String  equName;
    private String workStation;
    private String  spotcheckMan;
    private String  faultCause;
    private String  status;
    private String identCode;
    private String operatorCode;
    private String approver;


}
