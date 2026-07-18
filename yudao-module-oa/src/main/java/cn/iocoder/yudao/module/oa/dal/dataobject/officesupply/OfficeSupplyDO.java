package cn.iocoder.yudao.module.oa.dal.dataobject.officesupply;

import lombok.*;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 办公用品信息 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_office_supply")
@KeySequence("oa_office_supply_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfficeSupplyDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 分类
     *
     * 枚举：stationery-文具, electronics-电子产品, cleaning-清洁用品, furniture-家具, other-其他
     */
    private String category;

    /**
     * 规格型号
     */
    private String spec;

    /**
     * 单位
     *
     * 枚举：个, 箱, 包, 瓶, 台, 套
     */
    private String unit;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 当前库存数量
     */
    private Integer currentStock;

    /**
     * 最低库存预警
     */
    private Integer minStock;

    /**
     * 最高库存预警
     */
    private Integer maxStock;

    /**
     * 图片
     */
    private String picUrl;

    /**
     * 状态（0正常 1停用）
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

}
