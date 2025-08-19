package com.ruoyi.mes.craft.service;

import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftEqu;

import java.util.List;

/**
 * 工艺管理Service接口
 * 
 * @author robin
 * @date 2022-03-16
 */
public interface ICraftEquService
{
    /**
     * 查询工艺管理
     * 
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    public CraftEqu selectCraftById(Long id);

    /**
     * 查询工艺管理列表
     * 
     * @param craftEqu 工艺管理
     * @return 工艺管理集合
     */
    public List<CraftEqu> selectCraftList(CraftEqu craftEqu);

    /**
     * 新增工艺管理
     * 
     * @param craftEqu 工艺管理
     * @return 结果
     */
    public int insertCraft(CraftEqu craftEqu);

    /**
     * 修改工艺管理
     * 
     * @param craftEqu 工艺管理
     * @return 结果
     */
    public int updateCraft(CraftEqu craftEqu);

    /**
     * 批量删除工艺管理
     * 
     * @param ids 需要删除的工艺管理主键集合
     * @return 结果
     */
    public int deleteCraftByIds(String ids);

    /**
     * 删除工艺管理信息
     * 
     * @param id 工艺管理主键
     * @return 结果
     */
    public int deleteCraftById(Long id);


    public int deleteCraftByCode(String processCode);

}
