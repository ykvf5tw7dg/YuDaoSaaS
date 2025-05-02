package com.jyc.module.pms.dal.dataobject;


import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.jyc.module.pms.enums.DictTypeConstants;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * PMS项目基本信息DO
 */
@TableName("pms_project")
@KeySequence("pms_project") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PmsProjectDO extends BaseDO {
    /**
     * 编号，主键自增
     */
    @TableId
    private Long id;

    /**
     * 项目编号
     */
    private String num;

    /**
     * 项目名称
     */
    private String name;

    /**
     * 项目类型
     * 对应字典 {@link DictTypeConstants#PMS_PROJECT_TYPE}
     */
    private String type;

    /**
     * 客户编号
     */
    private Long customerId;

    /**
     * 客户名称
     */
    private String customer;

    /**
     * 项目状态
     */
    private String status;
    /**
     * 项目预计启动日期
     */
    private Date estBeginDate;

    /**
     * 项目实际启动日期
     */
    private Date actBeginDate;

    /**
     * 项目预计结项日期
     */
    private Date estEndDate;

    /**
     * 项目实际结项日期
     */
    private Date actEndDate;

    /**
     * 预估项目收入
     */
    private BigDecimal estAmount;

    /**
     * 预估项目费用
     */
    private BigDecimal estFee;
    /**
     * 项目负责人
     */
    private Long leaderId;

    /**
     * PD
     */
    private Long pdId;

    /**
     *
     */
    private Long pmId;

    /**
     *
     */
    private Long bdId;

    /**
     *
     */
    private Long expertId;

    /**
     * 项目简介
     */
    private String description;
}
