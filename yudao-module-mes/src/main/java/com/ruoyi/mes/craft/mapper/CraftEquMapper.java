package com.ruoyi.mes.craft.mapper;

import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftEqu;

import java.util.List;

/**
 * 工艺管理Mapper接口
 * 
 * @author robin
 * @date 2022-03-16
 */
public interface CraftEquMapper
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
     * @param craft 工艺管理
     * @return 结果
     */
    public int updateCraft(CraftEqu craft);

    /**
     * 删除工艺管理
     * 
     * @param id 工艺管理主键
     * @return 结果
     */
    public int deleteCraftById(Long id);

    /**
     * 批量删除工艺管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCraftByIds(String[] ids);


    public int deleteCraftByCode(String processCode);

}
