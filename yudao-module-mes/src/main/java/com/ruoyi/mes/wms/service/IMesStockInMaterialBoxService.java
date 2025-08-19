package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockInMaterialBox;
import com.ruoyi.mes.wms.vo.ReportStockInInspect;

import java.util.List;

/**
 * (MesStockInMaterialBox)表服务接口
 *
 * @author 薛光泽
 * @since 2022-08-21 21:37:45
 */
public interface IMesStockInMaterialBoxService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockInMaterialBox selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesStockInMaterialBox 筛选条件
     * @return 查询结果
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

    /** 批量插入 */
    int insertBatch(List<MesStockInMaterialBox> list);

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
     * 批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String ids);

    /**
     * 批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByStockInMaterialIds(String ids);
    int deleteByStockInIds(String ids);
    int deleteByStockInId(Long id);

    public MesStock addMesStock(MesStockInMaterialBox mesStockInMaterialBox);

    String importData(List<MesStockInMaterialBox> list, Boolean isUpdateSupport, String operName);

    public List<ReportStockInInspect> listReportStockInInspect(ReportStockInInspect reportStockInInspect);
}
