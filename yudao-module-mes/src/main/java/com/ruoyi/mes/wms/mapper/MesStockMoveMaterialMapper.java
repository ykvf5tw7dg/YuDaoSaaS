package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockMoveMaterial;

import java.util.List;

/**
 * (MesStockMoveMaterial)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:44
 */
public interface MesStockMoveMaterialMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockMoveMaterial selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesStockMoveMaterial 查询条件
     * @return 对象列表
     */
    List<MesStockMoveMaterial> selectList(MesStockMoveMaterial mesStockMoveMaterial);

    /**
     * 新增数据
     *
     * @param mesStockMoveMaterial 实例对象
     * @return 影响行数
     */
    int insert(MesStockMoveMaterial mesStockMoveMaterial);

    /**
     * 修改数据
     *
     * @param mesStockMoveMaterial 实例对象
     * @return 影响行数
     */
    int update(MesStockMoveMaterial mesStockMoveMaterial);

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
}

