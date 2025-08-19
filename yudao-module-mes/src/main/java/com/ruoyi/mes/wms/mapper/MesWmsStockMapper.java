package com.ruoyi.mes.wms.mapper;

import java.util.List;
import com.ruoyi.mes.wms.domain.MesWmsStock;

/**
 * 入库Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-16
 */
public interface MesWmsStockMapper 
{
    /**
     * 查询入库
     * 
     * @param id 入库主键
     * @return 入库
     */
    public MesWmsStock selectMesWmsStockById(Long id);

    /**
     * 查询入库列表
     * 
     * @param mesWmsStock 入库
     * @return 入库集合
     */
    public List<MesWmsStock> selectMesWmsStockList(MesWmsStock mesWmsStock);

    /**
     * 新增入库
     * 
     * @param mesWmsStock 入库
     * @return 结果
     */
    public int insertMesWmsStock(MesWmsStock mesWmsStock);

    /**
     * 批量新增入库（插入同一批次）
     */
    public int batchInsertMesWmsStock(List<MesWmsStock> mesWmsStockList);

    /**
     * 修改入库
     * 
     * @param mesWmsStock 入库
     * @return 结果
     */
    public int updateMesWmsStock(MesWmsStock mesWmsStock);

    /**
     * 删除入库
     * 
     * @param id 入库主键
     * @return 结果
     */
    public int deleteMesWmsStockById(Long id);

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesWmsStockByIds(String[] ids);
}
