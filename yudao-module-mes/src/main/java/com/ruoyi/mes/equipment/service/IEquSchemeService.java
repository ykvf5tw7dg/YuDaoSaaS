package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.EquScheme;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface IEquSchemeService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    EquScheme selectEquSchemeById(Long id);

    /**
     * 查询公告列表
     *
     * @param equScheme 设备信息
     * @return 设备集合
     */
    List<EquScheme> selectEquSchemeList(EquScheme equScheme);

    /**
     * 新增公告
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    int insertEquScheme(EquScheme equScheme);

    /**
     * 修改公告
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    int updateEquScheme(EquScheme equScheme);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteEquSchemeByIds(String ids);
}
