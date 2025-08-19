package com.ruoyi.mes.QRcode.domain;


import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 二维码对象 mes_qrcode
 *
 * @author ruoyi
 * @date 2024-12-05
 */
@Data
public class MesQrcode extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 批次号 */
    @Excel(name = "批次号")
    private String code;

    /** 产品id */
    @Excel(name = "产品id")
    private String productId;

    /** 产品name */
    @Excel(name = "产品name")
    private String productType;

    /** 数量 */
    @Excel(name = "数量")
    private Long num;

    /** 产品name */
    @Excel(name = "产品name")
    private String imgPath;

    /** 产品name */
    @Excel(name = "产品name")
    private String barPath;

    /** 产品name */
    @Excel(name = "产品name")
    private String qrPath;

    private String lineName;

    private String lineId;

    private String typeId;

    private String productCode;


}
