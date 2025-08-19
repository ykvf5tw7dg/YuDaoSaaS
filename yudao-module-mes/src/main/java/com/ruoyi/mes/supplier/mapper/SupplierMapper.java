package com.ruoyi.mes.supplier.mapper;


import com.ruoyi.mes.supplier.domain.Supplier;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface SupplierMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Supplier selectSupplierById(Long id);

    /**
     * 查询设备列表
     *
     * @param supplier 设备信息
     * @return 设备集合
     */
    List<Supplier> selectSupplierList(Supplier supplier);

    /**
     * 新增设备
     *
     * @param supplier 设备信息
     * @return 结果
     */
    int insertSupplier(Supplier supplier);

    /**
     * 修改设备
     *
     * @param supplier 设备信息
     * @return 结果
     */
    int updateSupplier(Supplier supplier);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSupplierByIds(String[] ids);
}
