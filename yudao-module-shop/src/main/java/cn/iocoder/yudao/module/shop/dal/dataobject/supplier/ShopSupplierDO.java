package cn.iocoder.yudao.module.shop.dal.dataobject.supplier;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 供应商 DO。
 */
@TableName("shop_supplier")
@KeySequence("shop_supplier_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSupplierDO extends TenantBaseDO {

    /**
     * 供应商编号。
     */
    private Long id;
    /**
     * 供应商名称。
     */
    private String name;
    /**
     * 负责人姓名。
     */
    private String contactName;
    /**
     * 电话。
     */
    private String phone;
    /**
     * 地址。
     */
    private String address;
    /**
     * 进货总金额。
     */
    private BigDecimal totalPurchaseAmount;
    /**
     * 欠款金额。
     */
    private BigDecimal debtAmount;
    /**
     * 状态。
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 备注。
     */
    private String remark;

}
