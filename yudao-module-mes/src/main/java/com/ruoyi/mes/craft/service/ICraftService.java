package com.ruoyi.mes.craft.service;

import java.util.List;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftMaterial;
import com.ruoyi.mes.order.domain.MesOrder;

/**
 * 工艺管理Service接口
 * 
 * @author robin
 * @date 2022-03-16
 */
public interface ICraftService 
{
    /**
     * 查询工艺管理
     * 
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    public Craft selectCraftById(Long id);

    /**
     * 查询工艺管理列表
     * 
     * @param craft 工艺管理
     * @return 工艺管理集合
     */
    public List<Craft> selectCraftList(Craft craft);

    /**
     * 新增工艺管理
     * 
     * @param craft 工艺管理
     * @return 结果
     */
    public int insertCraft(Craft craft);

    /**
     * 修改工艺管理
     * 
     * @param craft 工艺管理
     * @return 结果
     */
    public int updateCraft(Craft craft);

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

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<Craft> userList, Boolean isUpdateSupport, String operName);



    public int bindingMaterial(Craft craft);


    public List<CraftMaterial> selectCraftMaterial(Long craftId);
}
