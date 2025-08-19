package com.ruoyi.mes.material.mapper;


import com.ruoyi.mes.material.domain.Material;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface MaterialMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Material selectMaterialById(Long id);

    /**
     * 查询设备列表
     *
     * @param material 设备信息
     * @return 设备集合
     */
    List<Material> selectMaterialList(Material material);

    List<Material> selectMaterialListWithBatchAndSupplier(Material material);
    /**
     * 新增设备
     *
     * @param material 设备信息
     * @return 结果
     */
    int insertMaterial(Material material);

    /**
     * 修改设备
     *
     * @param material 设备信息
     * @return 结果
     */
    int updateMaterial(Material material);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteMaterialByIds(String[] ids);
    
    List<Material> selectGroupNameList();


    List<Material> getHaoyueIds(Material material);
}
