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
 * ERP 其它入库项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_stock_in_items_qr")
@KeySequence("erp_stock_in_items_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpStockInItemsQrDO extends BaseDO {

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
     * 其它入库编号
     */
    private Long inId;
    /**
     * 其它入库编号
     */
    private Long orderItemId;
    /**
     * 其它入库单项编号
     */
    private Long orderInItemId;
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