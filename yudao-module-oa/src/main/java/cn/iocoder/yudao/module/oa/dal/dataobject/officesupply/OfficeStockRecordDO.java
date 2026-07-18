package cn.iocoder.yudao.module.oa.dal.dataobject.officesupply;

import lombok.*;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 办公用品出入库记录 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_office_stock_record")
@KeySequence("oa_office_stock_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfficeStockRecordDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 物品ID
     */
    private Long supplyId;

    /**
     * 记录类型
     *
     * 枚举：in-入库, out-领用, return-归还, adjust-盘点调整
     */
    private String recordType;

    /**
     * 数量变化（正数表示增加/负数表示减少）
     */
    private Integer quantity;

    /**
     * 变动前库存
     */
    private Integer beforeStock;

    /**
     * 变动后库存
     */
    private Integer afterStock;

    /**
     * 领用部门ID（领用时填写）
     */
    private Long useDeptId;

    /**
     * 领用人ID
     */
    private Long useUserId;

    /**
     * 领用人姓名
     */
    private String useUserName;

    /**
     * 用途
     */
    private String useReason;

    /**
     * 备注
     */
    private String remark;

    /**
     * 操作人ID
     */
    private Long operatorId;

    /**
     * 操作人姓名
     */
    private String operatorName;

}
