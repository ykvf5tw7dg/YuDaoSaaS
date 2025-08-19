package com.ruoyi.mes.QRcode.domain;


import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 二维码对象 mes_qrcode_info
 *
 * @author ruoyi
 * @date 2024-12-06
 */
@Data
public class MesQrcodeInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 数量 */
    @Excel(name = "数量")
    private Long qrId;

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

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String imgPath;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String barPath;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String qrPath;

    private String qrCode;

    private String scanned;

    private String lineId;

    private String lineName;

    private String typeId;

    private String type;

    private int isInStock;

    private int isClaimed;

    private String craft;



    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setQrId(Long qrId)
    {
        this.qrId = qrId;
    }

    public Long getQrId()
    {
        return qrId;
    }

    public void setCode(String code)
    {
        this.code = code;
    }

    public String getCode()
    {
        return code;
    }

    public void setProductId(String productId)
    {
        this.productId = productId;
    }

    public String getProductId()
    {
        return productId;
    }

    public void setProductType(String productType)
    {
        this.productType = productType;
    }

    public String getProductName()
    {
        return productType;
    }

    public void setNum(Long num)
    {
        this.num = num;
    }

    public Long getNum()
    {
        return num;
    }

    public void setImgPath(String imgPath)
    {
        this.imgPath = imgPath;
    }

    public String getImgPath()
    {
        return imgPath;
    }

    public void setBarPath(String barPath)
    {
        this.barPath = barPath;
    }

    public String getBarPath()
    {
        return barPath;
    }

    public void setQrPath(String qrPath)
    {
        this.qrPath = qrPath;
    }

    public String getQrPath()
    {
        return qrPath;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("qrId", getQrId())
                .append("code", getCode())
                .append("productId", getProductId())
                .append("productType", getProductType())
                .append("num", getNum())
                .append("imgPath", getImgPath())
                .append("barPath", getBarPath())
                .append("qrPath", getQrPath())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
