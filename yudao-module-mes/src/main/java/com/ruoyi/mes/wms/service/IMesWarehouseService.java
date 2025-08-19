package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesWarehouse;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesWarehouseService 
{
    public MesWarehouse selectMesWarehouseById(Long id);

    public List<MesWarehouse> selectMesWarehouseList(MesWarehouse mesWarehouse);

    public int insertMesWarehouse(MesWarehouse mesWarehouse);

    public int updateMesWarehouse(MesWarehouse mesWarehouse);

    public int deleteMesWarehouseByIds(String ids);

    public int deleteMesWarehouseById(Long id);

    String importData(List<MesWarehouse> userList, Boolean isUpdateSupport, String operName);
}
