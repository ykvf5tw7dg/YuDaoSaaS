package com.ruoyi.mes.equipment.mapper;


import com.ruoyi.mes.equipment.domain.SpotCheck;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface SpotCheckMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    SpotCheck selectSpotCheckById(Long id);

    /**
     * 查询设备列表
     *
     * @param spotCheck 设备信息
     * @return 设备集合
     */
    List<SpotCheck> selectSpotCheckList(SpotCheck spotCheck);

    /**
     * 新增设备
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    int insertSpotCheck(SpotCheck spotCheck);

    /**
     * 修改设备
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    int updateSpotCheck(SpotCheck spotCheck);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSpotCheckByIds(String[] ids);

    /**
     * 根据点检单号查询
     * @param orderCode
     * @return
     */
    SpotCheck getSpotCheckByOrderCode(String orderCode);

    /**
     * 查询最后一条记录
     * @return
     */
    SpotCheck getSpotCheckByTime();
    /**
     * 一件审批
     */
    int updStatus(List<Integer> ids);
}
