package cn.iocoder.yudao.module.erp.dal.dataobject.purchase;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 销售退货项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_purchase_return_items_qr")
@KeySequence("erp_purchase_return_items_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpPurchaseReturnItemsQrDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 二维码
     */
    private String qr;
    /**
     * 采购退货编号
     */
    private Long returnId;
    /**
     * 采购订单项编号
     */
    private Long orderItemId;
    /**
     * 采购退货单项编号
     */
    private Long orderReturnItemId;
    /**
     * 仓库编号
     */
    private Long warehouseId;
    /**
     * 货位编号
     */
    private Long warehouseLocationId;
    /**
     * 产品名称
     */
    /**
     * 产品编号
     */
    private Long productId;
    /**
     * 产品单位id
     */
    private Long productUnitId;
    /**
     * 产品单价
     */
    private BigDecimal productPrice;
    /**
     * 税率，百分比
     */
    private BigDecimal taxPercent;
    /**
     * 税额，单位：元
     */
    private BigDecimal taxPrice;
    /**
     * 备注
     */
    private String remark;

}