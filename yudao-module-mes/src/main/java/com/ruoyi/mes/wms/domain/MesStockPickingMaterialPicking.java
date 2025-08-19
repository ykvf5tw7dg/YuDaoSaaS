package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 出库预分配明细(MesStockPickingMaterialPicking)实体类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:33
 */
public class MesStockPickingMaterialPicking extends BaseEntity {
    private static final long serialVersionUID = -71980995439950456L;
    
    private Long id;
    /**
     * 拣货单id
     */
    private Long stockPickingId;
    /**
     * 拣货单物料清单id
     */
    private Long stockPickingMaterialId;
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
     * 拣货箱号
     */
    private String boxNo;
    /**
     * 拣货库位号
     */
    private String posNo;
    private Integer canPickNum;
    /**
     * 拣货数量
     */
    private BigDecimal pickNum;
    private String status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockPickingId() {
        return stockPickingId;
    }

    public void setStockPickingId(Long stockPickingId) {
        this.stockPickingId = stockPickingId;
    }

    public Long getStockPickingMaterialId() {
        return stockPickingMaterialId;
    }

    public void setStockPickingMaterialId(Long stockPickingMaterialId) {
        this.stockPickingMaterialId = stockPickingMaterialId;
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

    public BigDecimal getPickNum() {
        return pickNum;
    }

    public void setPickNum(BigDecimal pickNum) {
        this.pickNum = pickNum;
    }

    public Integer getCanPickNum() {
        return canPickNum;
    }

    public void setCanPickNum(Integer canPickNum) {
        this.canPickNum = canPickNum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

