package com.ruoyi.mes.wms.mapper;

import java.util.List;
import com.ruoyi.mes.wms.domain.MesWmsStockOut;

/**
 * 领料出库Mapper接口
 * 
 * @author machi
 * @date 2024-12-25
 */
public interface MesWmsStockOutMapper 
{
    /**
     * 查询领料出库
     * 
     * @param id 领料出库主键
     * @return 领料出库
     */
    public MesWmsStockOut selectMesWmsStockOutById(Long id);

    /**
     * 查询领料出库列表
     * 
     * @param mesWmsStockOut 领料出库
     * @return 领料出库集合
     */
    public List<MesWmsStockOut> selectMesWmsStockOutList(MesWmsStockOut mesWmsStockOut);

    /**
     * 新增领料出库
     * 
     * @param mesWmsStockOut 领料出库
     * @return 结果
     */
    public int insertMesWmsStockOut(MesWmsStockOut mesWmsStockOut);

    /**
     * 修改领料出库
     * 
     * @param mesWmsStockOut 领料出库
     * @return 结果
     */
    public int updateMesWmsStockOut(MesWmsStockOut mesWmsStockOut);

    /**
     * 删除领料出库
     * 
     * @param id 领料出库主键
     * @return 结果
     */
    public int deleteMesWmsStockOutById(Long id);

    /**
     * 批量删除领料出库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesWmsStockOutByIds(String[] ids);

    /**
     * 批次新增领料出库数据
     */
    public int batchInsertMesWmsStockOut(List<MesWmsStockOut> mesWmsStockOutList);
}
