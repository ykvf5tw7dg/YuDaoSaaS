package com.ruoyi.mes.supplier.service;

import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.supplier.domain.Supplier;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface ISupplierService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Supplier selectSupplierById(Long id);

    /**
     * 查询公告列表
     *
     * @param equipment 设备信息
     * @return 设备集合
     */
    List<Supplier> selectSupplierList(Supplier equipment);

    /**
     * 新增公告
     *
     * @param equipment 设备信息
     * @return 结果
     */
    int insertSupplier(Supplier equipment);

    /**
     * 修改公告
     *
     * @param equipment 设备信息
     * @return 结果
     */
    int updateSupplier(Supplier equipment);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSupplierByIds(String ids);

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<Supplier> userList, Boolean isUpdateSupport, String operName);
}
