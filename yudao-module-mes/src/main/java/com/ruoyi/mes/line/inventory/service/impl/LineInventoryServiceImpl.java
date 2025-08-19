package com.ruoyi.mes.line.inventory.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.line.inventory.domain.LineInventory;
import com.ruoyi.mes.line.inventory.mapper.LineInventoryMapper;
import com.ruoyi.mes.line.inventory.service.ILineInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LineInventoryServiceImpl implements ILineInventoryService
{
    @Autowired
    private LineInventoryMapper lineInventoryMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public LineInventory selectById(Long id)
    {
        return lineInventoryMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param lineInventory
     * @return
     */
    @Override
    public List<LineInventory> selectList(LineInventory lineInventory)
    {
        return lineInventoryMapper.selectList(lineInventory);
    }

    /**
     * 新增
     * 
     * @param lineInventory
     * @return 结果
     */
    @Override
    public int insert(LineInventory lineInventory)
    {
        lineInventory.setCreateTime(DateUtils.getNowDate());
        return lineInventoryMapper.insert(lineInventory);
    }

    /**
     * 修改
     * 
     * @param lineInventory
     * @return 结果
     */
    @Override
    public int update(LineInventory lineInventory)
    {
        lineInventory.setUpdateTime(DateUtils.getNowDate());
        return lineInventoryMapper.update(lineInventory);
    }

    /**
     * 批量删除
     * 
     * @param ids 需要删除的主键
     * @return 结果
     */
    @Override
    public int deleteByIds(String ids)
    {
        return lineInventoryMapper.deleteByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除信息
     * 
     * @param id 主键
     * @return 结果
     */
    @Override
    public int deleteById(Long id)
    {
        return lineInventoryMapper.deleteById(id);
    }





}
