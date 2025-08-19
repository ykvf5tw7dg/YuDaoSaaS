package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.EquScheme;
import com.ruoyi.mes.equipment.mapper.EquSchemeMapper;
import com.ruoyi.mes.equipment.service.IEquSchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告 服务层实现
 *
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
public class EquSchemeServiceImpl implements IEquSchemeService
{
    @Autowired
    private EquSchemeMapper equSchemeMapper;

    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public EquScheme selectEquSchemeById(Long id)
    {
        return equSchemeMapper.selectEquSchemeById(id);
    }

    /**
     * 查询公告列表
     *
     * @param equScheme 设备信息
     * @return 设备集合
     */
    @Override
    public List<EquScheme> selectEquSchemeList(EquScheme equScheme)
    {
        return equSchemeMapper.selectEquSchemeList(equScheme);
    }

    /**
     * 新增公告
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    @Override
    public int insertEquScheme(EquScheme equScheme)
    {
        return equSchemeMapper.insertEquScheme(equScheme);
    }

    /**
     * 修改公告
     *
     * @param equScheme 设备信息
     * @return 结果
     */
    @Override
    public int updateEquScheme(EquScheme equScheme)
    {
        return equSchemeMapper.updateEquScheme(equScheme);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteEquSchemeByIds(String ids)
    {
        return equSchemeMapper.deleteEquSchemeByIds(Convert.toStrArray(ids));
    }
}
