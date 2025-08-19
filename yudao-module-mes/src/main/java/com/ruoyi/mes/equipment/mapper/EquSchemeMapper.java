package com.ruoyi.mes.equipment.mapper;


import com.ruoyi.mes.equipment.domain.EquScheme;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface EquSchemeMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    EquScheme selectEquSchemeById(Long id);

    /**
     * 查询设备列表
     *
     * @param equScheme 设备信息
     * @return 设备集合
     */
    List<EquScheme> selectEquSchemeList(EquScheme equScheme);

    /**
     * 新增设备
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    int insertEquScheme(EquScheme equScheme);

    /**
     * 修改设备
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    int updateEquScheme(EquScheme equScheme);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteEquSchemeByIds(String[] ids);
}
