package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.SpotCheck;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface ISpotCheckService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    SpotCheck selectSpotCheckById(Long id);

    /**
     * 查询公告列表
     *
     * @param spotCheck 设备信息
     * @return 设备集合
     */
    List<SpotCheck> selectSpotCheckList(SpotCheck spotCheck);

    /**
     * 新增公告
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    int insertSpotCheck(SpotCheck spotCheck);

    /**
     * 修改公告
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    int updateSpotCheck(SpotCheck spotCheck);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSpotCheckByIds(String ids);

    /**
     * 一键审批
     * @param ids
     * @return
     */
    int updStatus(List<Integer> ids);
}
