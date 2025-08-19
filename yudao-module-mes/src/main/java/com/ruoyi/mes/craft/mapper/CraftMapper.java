package com.ruoyi.mes.craft.mapper;

import java.util.List;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftMaterial;
import org.apache.ibatis.annotations.Param;

/**
 * 工艺管理Mapper接口
 * 
 * @author robin
 * @date 2022-03-16
 */
public interface CraftMapper 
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


    void insertFittings(@Param("fittingList") List<CraftMaterial> fittingList);

    void deleteFittingsById(Long id);


    public List<CraftMaterial> selectCraftMaterial(Long craftId);


}
