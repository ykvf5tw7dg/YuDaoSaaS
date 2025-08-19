package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 * mes_wms_warehouse 库房信息维护
 */
public class MesWarehouse extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 库房名称 */
    @Excel(name = "仓库名称")
    private String whseName;

    /** 仓库编码 */
    @Excel(name = "仓库编码")
    private String whseNo;

    /** 仓库管理员 */
    @Excel(name = "仓库管理员")
    private String manager;
    private String managerCode;

    /** 联系方式 */
    @Excel(name = "固定电话")
    private String contact;

    /** 管理员手机 */
    @Excel(name = "管理员手机")
    private String phone;
    /** 质检员 */
    private String inspector;
    private String inspectorCode;
    private String inspectorPhone;


    /** 仓库地址 */
    @Excel(name = "仓库地址")
    private String address;

    private List<MesArea> areas;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWhseName() {
        return whseName;
    }

    public void setWhseName(String whseName) {
        this.whseName = whseName;
    }

    public String getWhseNo() {
        return whseNo;
    }

    public void setWhseNo(String whseNo) {
        this.whseNo = whseNo;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getManagerCode() {
        return managerCode;
    }

    public void setManagerCode(String managerCode) {
        this.managerCode = managerCode;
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

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getInspectorCode() {
        return inspectorCode;
    }

    public void setInspectorCode(String inspectorCode) {
        this.inspectorCode = inspectorCode;
    }

    public String getInspectorPhone() {
        return inspectorPhone;
    }

    public void setInspectorPhone(String inspectorPhone) {
        this.inspectorPhone = inspectorPhone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<MesArea> getAreas() {
        return areas;
    }

    public void setAreas(List<MesArea> areas) {
        this.areas = areas;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("whseName", whseName)
                .append("whseNo", whseNo)
                .append("manager", manager)
                .append("contact", contact)
                .append("phone", phone)
                .append("address", address)
                .toString();
    }
}
