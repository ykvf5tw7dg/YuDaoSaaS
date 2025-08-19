package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesWarehouse;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesWarehouseMapper 
{
    public MesWarehouse selectMesWarehouseById(Long id);

    public List<MesWarehouse> selectMesWarehouseList(MesWarehouse mesWarehouse);

    public int insertMesWarehouse(MesWarehouse mesWarehouse);

    public int updateMesWarehouse(MesWarehouse mesWarehouse);

    public int deleteMesWarehouseById(Long id);

    public int deleteMesWarehouseByIds(String[] ids);
}
