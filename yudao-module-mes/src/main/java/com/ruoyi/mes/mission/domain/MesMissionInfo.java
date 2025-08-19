package com.ruoyi.mes.mission.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产任务明细表对象 mes_mission_info
 * 
 * @author machi
 * @date 2024-12-10
 */
@Data
public class MesMissionInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 序号 */
    @Excel(name = "序号")
    private String number;

    /** 产品重量 */
    @Excel(name = "产品重量")
    private BigDecimal weight;

    /** 颈圈码 */
    private String prCode;

    /** 阀门码 */
    private String valveCode;

    private String missionId;

    private String lineName;

    private String lineId;

    private String scanned;

    private String scannedTime;

    private String scannedSecond;

    private String scannedSecondTime;

    private String changeNumber;

    private String isChange;

    private String isOffline;

    private List<MesMissionInfo> mesMissionInfoList;

    private String imgPath;

    private String checkBoom;

    private String checkNewton;

    private Long customerId;

}
