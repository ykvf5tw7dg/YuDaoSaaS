package com.ruoyi.mes.report.domain.po;

import com.ruoyi.mes.equipment.service.impl.SpotcheckRepairReportServiceImpl;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/23
 */
@Data
public class JInYueErr {

    private Long id;

    private String title;

    private String msg;

    private String createTime;

    private String code;

    private String status;

    private String startTime;

    private String endTime;

}
