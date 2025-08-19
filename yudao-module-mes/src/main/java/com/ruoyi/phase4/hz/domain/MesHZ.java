package com.ruoyi.phase4.hz.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 护罩 Entity
 */
@Data
public class MesHZ extends BaseEntity {

    private Long id;

    /**
     * 产品名称
     */
    @Excel(name = "产品名称")
    private String itemName;

    /**
     * 产品型号
     */
    @Excel(name = "产品型号")
    private String itemModel;

    /**
     * 产权标识
     */
    @Excel(name = "产权标识")
    private String propertyLogotype;

    /**
     * U9订单号
     */
    @Excel(name = "U9订单号")
    private String u9Order;

    /**
     * OA订单号
     */
    @Excel(name = "OA订单号")
    private String oaOrder;

    /**
     * 起始序号
     */
    @Excel(name = "起始序号")
    private Integer startSort;

    /**
     * 结束序号
     */
    @Excel(name = "结束序号")
    private Integer endSort;

    /**
     * 数量
     */
    @Excel(name = "数量")
    private BigDecimal qty;

    /**
     * 订单日期
     */
    @Excel(name = "订单日期")
    private Date orderDate;

    /**
     * 水压号码
     */
    @Excel(name = "水压号码")
    private Integer syNum;


    /**
     * 爆破号码
     */
    @Excel(name = "爆破号码")
    private Integer bpNum;


    private String status;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String note;

    private String tableName;
}
