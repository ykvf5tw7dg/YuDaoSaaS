package com.ruoyi.mes.equipment.mapper;


import com.ruoyi.mes.equipment.domain.Repair;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface RepairMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Repair selectRepairById(Long id);

    /**
     * 查询设备列表
     *
     * @param repair 设备信息
     * @return 设备集合
     */
    List<Repair> selectRepairList(Repair repair);

    /**
     * 新增设备
     *
     * @param repair 设备信息
     * @return 结果
     */
    int insertRepair(Repair repair);

    /**
     * 修改设备
     *
     * @param repair 设备信息
     * @return 结果
     */
    int updateRepair(Repair repair);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteRepairByIds(String[] ids);
}
