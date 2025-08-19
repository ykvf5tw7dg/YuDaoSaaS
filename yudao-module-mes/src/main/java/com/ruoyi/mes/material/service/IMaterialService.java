package com.ruoyi.mes.material.service;

import com.ruoyi.mes.material.domain.Material;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface IMaterialService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Material selectMaterialById(Long id);

    /**
     * 查询公告列表
     *
     * @param material 设备信息
     * @return 设备集合
     */
    List<Material> selectMaterialList(Material material);

    List<Material> selectMaterialListWithBatchAndSupplier(Material material);
    /**
     * 新增公告
     *
     * @param material 设备信息
     * @return 结果
     */
    int insertMaterial(Material material);

    /**
     * 修改公告
     *
     * @param material 设备信息
     * @return 结果
     */
    int updateMaterial(Material material);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteMaterialByIds(String ids);

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<Material> userList, Boolean isUpdateSupport, String operName);
    
    /**
     * 查询分组
     * @return 分组list
     */
    List<Material> selectGroupNameList();



    List<Material> getHaoyueIds(Material material);
}
