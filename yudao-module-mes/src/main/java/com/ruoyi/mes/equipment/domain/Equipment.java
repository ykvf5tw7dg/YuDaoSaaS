package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class Equipment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 设备名称 */
    @Excel(name = "设备名称")
    private String equName;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private String equType;
    /** 设备类型编码 */
    private String equTypeCode;

    /** 设备型号 */
    @Excel(name = "设备型号")
    private String equModel;

    /** 设备位置 */
    private String equLocation;
    /** 设备位置编码 */
    private String equLocationCode;

    /** 设备状态（0正常 1停用） */
    private String status;
    /** 分组编码 */
    private String groupNameCode;
    /** 分组名称 */
    private String groupName;
    /** 负责人 */
    @Excel(name = "负责人")
    private String contact;
    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;
    /** 生产国家 */
    private String country;
    /** 生产厂商编码 */
    private String factoryCode;
    /** 生产厂商 */
    @Excel(name = "生产厂商")
    private String factory;
    /** 供应厂商 */
    private String supplierCode;
    /** 供应厂商 */
    private String supplier;
    /** 出厂日期 */
    private String outDate;
    /** 安装日期 */
    private String setupDate;
    /** 启用日期 */
    private String startDate;
    /** 出厂代码 */
    private String outCode;

    private String sensorCode;

    private String sensor;

    private String equImg;

    private String equCode;

    private String avgCapacity;

    public String getAvgCapacity() {
        return avgCapacity;
    }

    public void setAvgCapacity(String avgCapacity) {
        this.avgCapacity = avgCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getEquTypeCode() {
        return equTypeCode;
    }

    public void setEquTypeCode(String equTypeCode) {
        this.equTypeCode = equTypeCode;
    }

    public String getEquModel() {
        return equModel;
    }

    public void setEquModel(String equModel) {
        this.equModel = equModel;
    }

    public String getEquLocationCode() {
        return equLocationCode;
    }

    public void setEquLocationCode(String equLocationCode) {
        this.equLocationCode = equLocationCode;
    }

    public String getEquType() {
        return equType;
    }

    public void setEquType(String equType) {
        this.equType = equType;
    }

    public String getEquLocation() {
        return equLocation;
    }

    public void setEquLocation(String equLocation) {
        this.equLocation = equLocation;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public String getGroupNameCode() {
        return groupNameCode;
    }

    public void setGroupNameCode(String groupNameCode) {
        this.groupNameCode = groupNameCode;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getFactoryCode() {
        return factoryCode;
    }

    public void setFactoryCode(String factoryCode) {
        this.factoryCode = factoryCode;
    }

    public String getFactory() {
        return factory;
    }

    public void setFactory(String factory) {
        this.factory = factory;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getOutDate() {
        return outDate;
    }

    public void setOutDate(String outDate) {
        this.outDate = outDate;
    }

    public String getSetupDate() {
        return setupDate;
    }

    public void setSetupDate(String setupDate) {
        this.setupDate = setupDate;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getOutCode() {
        return outCode;
    }

    public void setOutCode(String outCode) {
        this.outCode = outCode;
    }

    public String getSensorCode() {
        return sensorCode;
    }

    public void setSensorCode(String sensorCode) {
        this.sensorCode = sensorCode;
    }

    public String getSensor() {
        return sensor;
    }

    public void setSensor(String sensor) {
        this.sensor = sensor;
    }

    public String getEquImg() {
        return equImg;
    }

    public void setEquImg(String equImg) {
        this.equImg = equImg;
    }

    public String getEquCode() {
        return equCode;
    }

    public void setEquCode(String equCode) {
        this.equCode = equCode;
    }
}
