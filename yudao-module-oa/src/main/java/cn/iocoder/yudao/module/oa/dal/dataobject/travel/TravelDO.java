package cn.iocoder.yudao.module.oa.dal.dataobject.travel;

import lombok.*;

import java.time.LocalDate;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 出差管理 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_travel")
@KeySequence("oa_travel_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravelDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 出差事由
     */
    private String title;

    /**
     * 出差人姓名
     */
    private String travelerName;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 目的地城市
     */
    private String destination;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 出行方式：plane-飞机, train-火车, car-汽车, self-drive-自驾
     */
    private String transportType;

    /**
     * 出差天数
     */
    private Integer days;

    /**
     * 交通费用
     */
    private BigDecimal expenseTransport;

    /**
     * 住宿费用
     */
    private BigDecimal expenseHotel;

    /**
     * 餐饮费用
     */
    private BigDecimal expenseMeal;

    /**
     * 其他费用
     */
    private BigDecimal expenseOther;

    /**
     * 合计费用
     */
    private BigDecimal expenseTotal;

    /**
     * 出差补助
     */
    private BigDecimal allowance;

    /**
     * 附件，逗号分隔
     */
    private String attachmentUrls;

    /**
     * 状态：draft-草稿, active-出差中, completed-已完成, cancelled-已取消
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

}
