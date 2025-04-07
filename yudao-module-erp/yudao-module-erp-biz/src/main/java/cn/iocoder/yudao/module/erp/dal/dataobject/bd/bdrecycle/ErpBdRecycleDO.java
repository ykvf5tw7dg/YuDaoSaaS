package cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 回收单 DO
 *
 * @author 管理员
 */
@TableName("erp_bd_recycle")
@KeySequence("erp_bd_recycle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpBdRecycleDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 回收单编号
     */
    private String no;
    /**
     * 是否是父回收单
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean ifParent;
    /**
     * 父回收单编号
     */
    private String parentNo;
    /**
     * 回收状态
     *
     * 枚举 {@link TODO erp_recycle_status 对应的类}
     */
    private Integer status;
    /**
     * 回收类型
     *
     * 枚举 {@link TODO erp_recycle_type 对应的类}
     */
    private Integer type;
    /**
     * 供应商编号
     */
    private Long supplierId;
    /**
     * 分配时间
     */
    private LocalDateTime fpTime;
    /**
     * 要求完成时间
     */
    private LocalDateTime requestEndTime;
    /**
     * 接单时间
     */
    private LocalDateTime pickOrderTime;
    /**
     * 预计上门时间
     */
    private LocalDateTime preArriveCustomerTime;
    /**
     * 上门时间
     */
    private LocalDateTime arriveCustomerTime;
    /**
     * 开始回收时间
     */
    private LocalDateTime startRecycleTime;
    /**
     * 结束回收时间
     */
    private LocalDateTime endRecycleTime;
    /**
     * 到达仓库时间
     */
    private LocalDateTime arriveWarehouseTime;
    /**
     * 合计数量
     */
    private BigDecimal totalCount;
    /**
     * 合计价格，单位：元
     */
    private BigDecimal totalPrice;
    /**
     * 总重量，单位：kg
     */
    private BigDecimal totalWeight;
    /**
     * 备注
     */
    private String remark;
    /**
     * 回收者
     */
    private Long recycleUserId;
    /**
     * 联系人名
     */
    private String connUsername;
    /**
     * 联系人手机
     */
    private String connUserTel;
    /**
     * 具体地址
     */
    private String recycleAddress;
    /**
     * 省
     */
    private String province;
    /**
     * 市
     */
    private String city;
    /**
     * 区/县
     */
    private String district;
    /**
     * 关联项目经理
     */
    private Long pmId;
    /**
     * 关联销售
     */
    private Long saleId;
    /**
     * 回收到场是否超时
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean ifRecycleArriveOverTime;

}