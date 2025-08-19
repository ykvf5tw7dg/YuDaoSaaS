package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockPickingMaterial;

import java.util.List;

/**
 * (MesStockPickingMaterial)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:12
 */
public interface MesStockPickingMaterialMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockPickingMaterial selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesStockPickingMaterial 查询条件
     * @return 对象列表
     */
    List<MesStockPickingMaterial> selectList(MesStockPickingMaterial mesStockPickingMaterial);

    /**
     * 新增数据
     *
     * @param mesStockPickingMaterial 实例对象
     * @return 影响行数
     */
    int insert(MesStockPickingMaterial mesStockPickingMaterial);

    /**
     * 修改数据
     *
     * @param mesStockPickingMaterial 实例对象
     * @return 影响行数
     */
    int update(MesStockPickingMaterial mesStockPickingMaterial);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 通批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String[] ids);


    public String getMaxNo(String datetime);
}

