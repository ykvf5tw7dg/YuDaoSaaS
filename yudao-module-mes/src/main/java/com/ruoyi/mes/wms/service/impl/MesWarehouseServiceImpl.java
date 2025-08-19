package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.mapper.MesWarehouseMapper;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesWarehouseServiceImpl implements IMesWarehouseService 
{
    @Autowired
    private MesWarehouseMapper mesWarehouseMapper;

    @Override
    public MesWarehouse selectMesWarehouseById(Long id)
    {
        return mesWarehouseMapper.selectMesWarehouseById(id);
    }

    @Override
    public List<MesWarehouse> selectMesWarehouseList(MesWarehouse mesWarehouse)
    {
        return mesWarehouseMapper.selectMesWarehouseList(mesWarehouse);
    }

    @Override
    public int insertMesWarehouse(MesWarehouse mesWarehouse)
    {
        mesWarehouse.setCreateTime(DateUtils.getNowDate());
        return mesWarehouseMapper.insertMesWarehouse(mesWarehouse);
    }

    @Override
    public int updateMesWarehouse(MesWarehouse mesWarehouse)
    {
        mesWarehouse.setUpdateTime(DateUtils.getNowDate());
        return mesWarehouseMapper.updateMesWarehouse(mesWarehouse);
    }

    @Override
    public int deleteMesWarehouseByIds(String ids)
    {
        return mesWarehouseMapper.deleteMesWarehouseByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesWarehouseById(Long id)
    {
        return mesWarehouseMapper.deleteMesWarehouseById(id);
    }

    @Override
    public String importData(List<MesWarehouse> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
