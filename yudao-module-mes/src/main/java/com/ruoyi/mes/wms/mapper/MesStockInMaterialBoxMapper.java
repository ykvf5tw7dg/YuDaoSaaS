package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockInMaterialBox;
import com.ruoyi.mes.wms.vo.ReportStockInInspect;

import java.util.List;

/**
 * (MesStockInMaterialBox)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-08-21 21:37:45
 */
public interface MesStockInMaterialBoxMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockInMaterialBox selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesStockInMaterialBox 查询条件
     * @return 对象列表
     */
    List<MesStockInMaterialBox> selectList(MesStockInMaterialBox mesStockInMaterialBox);
    List<MesStockInMaterialBox> selectListInspect(MesStockInMaterialBox mesStockInMaterialBox);

    /**
     * 新增数据
     *
     * @param mesStockInMaterialBox 实例对象
     * @return 影响行数
     */
    int insert(MesStockInMaterialBox mesStockInMaterialBox);

    /**
     * 修改数据
     *
     * @param mesStockInMaterialBox 实例对象
     * @return 影响行数
     */
    int update(MesStockInMaterialBox mesStockInMaterialBox);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 通过主键批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String[] ids);

    /**
     * 通过入库明细批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByStockInMaterialIds(String[] ids);
    int deleteByStockInIds(String[] ids);
    int deleteByStockInId(Long id);

    List<ReportStockInInspect> listReportStockInInspect(ReportStockInInspect reportStockInInspect);
}

