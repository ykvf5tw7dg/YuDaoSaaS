package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 出库预分配(MesStockOutMaterialAllocation)实体类
 *
 * @author 薛光泽
 * @since 2022-09-22 00:00:11
 */
public class MesStockOutMaterialAllocation extends BaseEntity {
    private static final long serialVersionUID = -88105521175657646L;
    
    private Long id;
    /**
     * 出库单id
     */
    private Long stockOutId;
    /**
     * 出库单物料清单id
     */
    private Long stockOutMaterialId;
    /**
     * 物料id
     */
    private Long materialId;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 库存id
     */
    private Long stockId;
    /**
     * 箱号
     */
    private String boxNo;
    /**
     * 库存编码
     */
    private String posNo;
    /**
     * 分配数量
     */
    private BigDecimal allocationNum;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockOutId() {
        return stockOutId;
    }

    public void setStockOutId(Long stockOutId) {
        this.stockOutId = stockOutId;
    }

    public Long getStockOutMaterialId() {
        return stockOutMaterialId;
    }

    public void setStockOutMaterialId(Long stockOutMaterialId) {
        this.stockOutMaterialId = stockOutMaterialId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public Long getStockId() {
        return stockId;
    }

    public void setStockId(Long stockId) {
        this.stockId = stockId;
    }

    public String getBoxNo() {
        return boxNo;
    }

    public void setBoxNo(String boxNo) {
        this.boxNo = boxNo;
    }

    public String getPosNo() {
        return posNo;
    }

    public void setPosNo(String posNo) {
        this.posNo = posNo;
    }

    public BigDecimal getAllocationNum() {
        return allocationNum;
    }

    public void setAllocationNum(BigDecimal allocationNum) {
        this.allocationNum = allocationNum;
    }
}

