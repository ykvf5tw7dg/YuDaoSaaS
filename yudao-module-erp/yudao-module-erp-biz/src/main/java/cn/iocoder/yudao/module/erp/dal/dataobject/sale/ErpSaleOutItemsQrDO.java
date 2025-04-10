package cn.iocoder.yudao.module.erp.dal.dataobject.sale;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * ERP 销售出库项二维码 DO
 *
 * @author 管理员
 */
@TableName("erp_sale_out_items_qr")
@KeySequence("erp_sale_out_items_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpSaleOutItemsQrDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 销售出库编号
     */
    private String qr;
    private Long outId;
    /**
     * 销售订单项编号
     */
    private Long orderItemId;
    /**
     * 销售出库单项编号
     */
    private Long outItemId;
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