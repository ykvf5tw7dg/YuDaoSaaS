package com.ruoyi.mes.customer.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
@Data
public class Customer extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /** ID */
    private Long id;

    /** 全称 */
    @Excel(name = "客户全称")
    private String fullName;

    /** 简称 */
    @Excel(name = "客户简称")
    private String shortName;
    /** 英文名 */
    private String enName;

    /** 区域 */

    @Excel(name = "区域")
    private String area;

    /** 地址 */
    @Excel(name = "地址")
    private String address;
    /** 联系人 */
    @Excel(name = "联系人")
    private String contact;

    /** 手机 */
    @Excel(name = "手机号")
    private String phone;
    /** 邮箱 */
    private String email;

    /** 客户类型 */
    private String clientType;

    /** 邮箱 */
    private String clientTypeCode;

    private String clientLevel;

    private String clientLevelCode;

    private String industry;

    private String industryCode;
    /** 产权单位标识 */
    @Excel(name = "产权单位标识")
    private String ownershipUnit;


}
