package cn.iocoder.yudao.module.crm.dal.dataobject.business;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.customer.CrmCustomerDO;
import cn.iocoder.yudao.module.crm.enums.business.CrmBusinessEndStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * CRM 商机 DO
 *
 * @author ljlleo
 */
@TableName("crm_business")
@KeySequence("crm_business_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrmBusinessDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 商机名称
     */
    private String name;
    /**
     * 客户编号
     *
     * 关联 {@link CrmCustomerDO#getId()}
     */
    private Long customerId;

    /**
     * 跟进状态
     */
    private Boolean followUpStatus;
    /**
     * 最后跟进时间
     */
    private LocalDateTime contactLastTime;
    /**
     * 下次联系时间
     */
    private LocalDateTime contactNextTime;

    /**
     * 负责人的用户编号
     *
     * 关联 AdminUserDO 的 id 字段
     */
    private Long ownerUserId;

    /**
     * 商机状态组编号
     *
     *  关联 {@link CrmBusinessStatusTypeDO#getId()}
     */
    private Long statusTypeId;
    /**
     * 商机状态编号
     *
     * 关联 {@link CrmBusinessStatusDO#getId()}
     */
    private Long statusId;
    /**
     * 结束状态
     *
     * 枚举 {@link CrmBusinessEndStatusEnum}
     */
    private Integer endStatus;
    /**
     * 结束时的备注
     */
    private String endRemark;

    /**
     * 预计成交日期
     */
    private LocalDateTime dealTime;
    /**
     * 产品总金额，单位：元
     *
     * productPrice = ∑({@link CrmBusinessProductDO#getTotalPrice()})
     */
    private BigDecimal totalProductPrice;
    /**
     * 整单折扣，百分比
     */
    private BigDecimal discountPercent;
    /**
     * 商机总金额，单位：元
     */
    private BigDecimal totalPrice;
    /**
     * 备注
     */
    private String remark;

    // ========== 多服务类型字段 ==========

    /**
     * 服务类型
     *
     * 枚举值：1-招聘 2-HR驻场 3-协助运营 4-人力外包
     */
    private Integer serviceType;

    // ========== 招聘服务字段 ==========

    /**
     * 岗位名称
     */
    private String positionName;
    /**
     * 岗位类型
     *
     * 字典类型 crm_position_type
     */
    private Integer positionType;
    /**
     * 薪资范围
     */
    private String salaryRange;
    /**
     * 岗位要求
     */
    private String requirement;
    /**
     * 招聘人数
     */
    private Integer hiringCount;
    /**
     * 紧急程度
     *
     * 字典类型 crm_urgency_level
     */
    private Integer urgencyLevel;

    // ========== HR驻场服务字段 ==========

    /**
     * 驻场人数
     */
    private Integer onsiteStaffCount;
    /**
     * 驻场岗位
     */
    private String onsitePosition;
    /**
     * 驻场要求
     */
    private String onsiteRequirement;

    // ========== 协助运营服务字段 ==========

    /**
     * 服务开始日期
     */
    private LocalDate serviceStartDate;
    /**
     * 服务结束日期
     */
    private LocalDate serviceEndDate;
    /**
     * 服务内容
     */
    private String serviceContent;
    /**
     * 交付物
     */
    private String deliverables;

    // ========== 人力外包服务字段 ==========

    /**
     * 外包人数
     */
    private Integer outsourceCount;
    /**
     * 外包岗位类型
     */
    private String outsourcePositionType;

    // ========== 公共字段 ==========

    /**
     * 相关动态
     */
    private String news;

}
