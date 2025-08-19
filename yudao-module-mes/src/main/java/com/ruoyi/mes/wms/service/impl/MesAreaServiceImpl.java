package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesArea;
import com.ruoyi.mes.wms.mapper.MesAreaMapper;
import com.ruoyi.mes.wms.service.IMesAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesAreaServiceImpl implements IMesAreaService 
{
    @Autowired
    private MesAreaMapper mesAreaMapper;

    @Override
    public MesArea selectMesAreaById(Long id)
    {
        return mesAreaMapper.selectMesAreaById(id);
    }

    @Override
    public List<MesArea> selectMesAreaList(MesArea mesArea)
    {
        return mesAreaMapper.selectMesAreaList(mesArea);
    }

    @Override
    public int insertMesArea(MesArea mesArea)
    {
        mesArea.setCreateTime(DateUtils.getNowDate());
        return mesAreaMapper.insertMesArea(mesArea);
    }

    @Override
    public int updateMesArea(MesArea mesArea)
    {
        mesArea.setUpdateTime(DateUtils.getNowDate());
        return mesAreaMapper.updateMesArea(mesArea);
    }

    @Override
    public int deleteMesAreaByIds(String ids)
    {
        return mesAreaMapper.deleteMesAreaByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesAreaById(Long id)
    {
        return mesAreaMapper.deleteMesAreaById(id);
    }

    @Override
    public String importData(List<MesArea> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
