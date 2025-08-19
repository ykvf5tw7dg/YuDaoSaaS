package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockPickingMaterial;
import java.util.List;

/**
 * (MesStockPickingMaterial)表服务接口
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:12
 */
public interface IMesStockPickingMaterialService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockPickingMaterial selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesStockPickingMaterial 筛选条件
     * @return 查询结果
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
     * 批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String ids);

    String importData(List<MesStockPickingMaterial> list, Boolean isUpdateSupport, String operName);
}
