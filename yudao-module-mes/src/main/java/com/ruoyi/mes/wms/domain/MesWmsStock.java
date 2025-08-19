package com.ruoyi.mes.wms.domain;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 入库对象 mes_wms_stock
 * 
 * @author ruoyi
 * @date 2024-12-16
 */
@Data
public class MesWmsStock extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 产品编号 */
    @Excel(name = "产品编号")
    private String productNumber;

    /** 产品类型 */
    @Excel(name = "产品类型")
    private String productType;

    /** 产品编码 */
    @Excel(name = "产品编码")
    private String productCode;

    /** 入库时间 */
    private Date inStockTime;

    /**
     * 批次编码
     */
    public String qrCode;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }

    public void setProductType(String productType) 
    {
        this.productType = productType;
    }

    public String getProductType() 
    {
        return productType;
    }

    public void setProductCode(String productCode) 
    {
        this.productCode = productCode;
    }

    public String getProductCode() 
    {
        return productCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productNumber", getProductNumber())
            .append("productType", getProductType())
            .append("productCode", getProductCode())
            .toString();
    }
}
