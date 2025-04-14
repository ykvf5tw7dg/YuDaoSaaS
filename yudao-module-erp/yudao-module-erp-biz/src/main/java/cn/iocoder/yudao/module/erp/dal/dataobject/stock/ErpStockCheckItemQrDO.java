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
 * ERP 库存盘点项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_stock_check_item_qr")
@KeySequence("erp_stock_check_item_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpStockCheckItemQrDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * 盘点编号
     */
    private Long checkId;
    /**
     * 盘点项编号
     */
    private Long checkItemId;
    /**
     * 仓库编号
     */
    private Long warehouseId;
    /**
     * 货位编号
     */
    private Long warehouseLocationId;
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
     * 账面数量（当前库存）
     */
    private BigDecimal stockCount;
    /**
     * 实际数量（实际库存）
     */
    private BigDecimal actualCount;
    /**
     * 盈亏数量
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