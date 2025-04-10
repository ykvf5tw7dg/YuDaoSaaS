package cn.iocoder.yudao.module.erp.dal.dataobject.stock;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 其它出库项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_stock_out_items_qr")
@KeySequence("erp_stock_out_items_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpStockOutItemsQrDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 其它出库二维码
     */
    private String qr;
    /**
     * 其它出库编号
     */
    private Long outId;
    /**
     * 其它出库订单项编号
     */
    private Long orderItemId;
    /**
     * 其它出库单项编号
     */
    private Long outItemId;
    /**
     * 仓库编号
     */
    private Long warehouseId;
    /**
     * 货位号
     */
    private Long warehouseLocationId;
    /**
     * 产品编号
     */
    private Long productId;
    /**
     * 产品单位单位
     */
    private Long productUnitId;
    /**
     * 产品单价
     */
    private BigDecimal productPrice;
    /**
     * 数量
     */
    private BigDecimal count;
    /**
     * 总价
     */
    private BigDecimal totalPrice;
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