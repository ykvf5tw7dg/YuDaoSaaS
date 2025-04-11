package cn.iocoder.yudao.module.erp.dal.dataobject.stock;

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
 * ERP 库存调拨项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_stock_move_item_qr")
@KeySequence("erp_stock_move_item_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpStockMoveItemQrDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 调拨二维码
     */
    private String qr;

    /**
     * 调拨编号
     */
    private Long moveId;

    /**
     * 调波项编号
     */
    private Long moveItemId;
    /**
     * 调出仓库编号
     */
    private Long fromWarehouseId;
    /**
     * 调出货位编号
     */
    private Long fromWarehouseLocationId;
    /**
     * 调入仓库编号
     */
    private Long toWarehouseId;
    /**
     * 调入货位编号
     */
    private Long toWarehouseLocationId;
    /**
     * 产品编号
     */
    private Long productId;
    /**
     * 产品单位编号
     */
    private Long productUnitId;
    /**
     * 产品单价
     */
    private BigDecimal productPrice;
    /**
     * 产品数量
     */
    private BigDecimal count;
    /**
     * 合计金额，单位：元
     */
    private BigDecimal totalPrice;
    /**
     * 备注
     */
    private String remark;

}