package com.ruoyi.mes.line.inventory.mapper;


import com.ruoyi.mes.line.inventory.domain.LineInventory;

import java.util.List;


public interface LineInventoryMapper
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public LineInventory selectById(Long id);

    /**
     * 查询
     * 
     * @param lineInventory
     * @return
     */
    public List<LineInventory> selectList(LineInventory lineInventory);

    /**
     * 新增
     * 
     * @param lineInventory
     * @return 结果
     */
    public int insert(LineInventory lineInventory);

    /**
     * 修改
     * 
     * @param lineInventory
     * @return 结果
     */
    public int update(LineInventory lineInventory);

    /**
     * 删除
     * 
     * @param id 主键
     * @return 结果
     */
    public int deleteById(Long id);

    /**
     * 批量删除
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteByIds(String[] ids);



}
