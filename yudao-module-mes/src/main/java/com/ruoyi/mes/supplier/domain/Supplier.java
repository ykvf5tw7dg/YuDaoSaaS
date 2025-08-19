package com.ruoyi.mes.supplier.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class Supplier extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /** ID */
    private Long id;

    /** 全称 */
    @Excel(name = "供应商全称")
    private String fullName;

    /** 简称 */
    @Excel(name = "供应商简称")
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getEnName() {
        return enName;
    }

    public void setEnName(String enName) {
        this.enName = enName;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
