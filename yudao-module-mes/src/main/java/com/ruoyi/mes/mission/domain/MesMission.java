package com.ruoyi.mes.mission.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产任务对象 mes_mission
 * 
 * @author machi
 * @date 2024-12-06
 */
@Data
public class MesMission extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 型号 */
    @Excel(name = "型号")
    private String model;

    /** 规格 */
    @Excel(name = "规格")
    private String specification;

    /** 数量 */
    @Excel(name = "数量")
    private Long num;

    /** 序号 */
    @Excel(name = "序号")
    private String number;

    /** 序号范围 */
    @Excel(name = "序号范围")
    private String numberRange;

    /** 加工人员 */
    @Excel(name = "加工人员")
    private String worker;

    /** 加工时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "加工时间", width = 30, dateFormat = "yyyy-MM-dd-ss")
    private Date processingTime;

    private String status;

    private String lineName;

    private String lineId;

    private Long typeId;

    private String productId;

    private String batchCode;

    /**
     * 检验监督证书
     */
    private String imgPath1;
    /**
     * 检验质量证书
     */
    private String imgPath2;
    /**
     * 检验责任工程师（章）
     */
    private String imgPath3;
    /**
     * 质量检验专用章
     */
    private String imgPath4;
    /**
     * 出厂检验标记
     */
    private String imgPath5;

    /**
     * 介质ID
     */
    private Long mediumId;

    private String mediumName;

    private String existStatus;



}
