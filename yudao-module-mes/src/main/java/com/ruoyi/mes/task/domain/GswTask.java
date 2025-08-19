package com.ruoyi.mes.task.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode(callSuper = true)
@Data
public class GswTask extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    private String productCode;

    @Excel(name = "产品名称")
    private String productName;

    private String moOrderCode;
    @Excel(name = "客户名称")
    private String customer;

    @Excel(name = "销售订单号")
    private String saleOrderCode;
    @Excel(name = "产线")
    private String lineName;

    private String lineId;

    private String preStartDate;

    private String preFinishDate;
    @Excel(name = "计划产量")
    private String planOutput;

    @Excel(name = "投入量（支）")
    private String invest;

    @Excel(name = "导入产量")
    private String realOutput;
    @Excel(name = "导入状态")
    private String status;

    @Excel(name = "工序")
    private String craft;

    private String importTime;
    @Excel(name = "损耗")
    private String loss;
    @Excel(name = "生产状态")
    private String saleOrderStatus;
    @Excel(name = "开始时间")
    private String startTime;
    @Excel(name = "结束时间")
    private String endTime;

    @Excel(name = "机台")
    private String machine;

    @Excel(name = "拉管")
    private String productNum1;
    @Excel(name = "注肩")
    private String productNum2;
    @Excel(name = "拧盖")
    private String productNum3;

    @Excel(name = "管径")
    private String pipe;

    @Excel(name = "订单状态")
    private String cancleStatus;
    @Excel(name = "预估产量")
    private String preNum;

}
