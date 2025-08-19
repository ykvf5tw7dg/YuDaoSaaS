package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.Repair;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface IRepairService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Repair selectRepairById(Long id);

    /**
     * 查询公告列表
     *
     * @param repair 设备信息
     * @return 设备集合
     */
    List<Repair> selectRepairList(Repair repair);

    /**
     * 新增公告
     *
     * @param repair 设备信息
     * @return 结果
     */
    int insertRepair(Repair repair);

    /**
     * 修改公告
     *
     * @param repair 设备信息
     * @return 结果
     */
    int updateRepair(Repair repair);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteRepairByIds(String ids);
}
