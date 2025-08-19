package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesPosition;
import com.ruoyi.mes.wms.mapper.MesPositionMapper;
import com.ruoyi.mes.wms.service.IMesPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesPositionServiceImpl implements IMesPositionService 
{
    @Autowired
    private MesPositionMapper mesPositionMapper;

    @Override
    public MesPosition selectMesPositionById(Long id)
    {
        return mesPositionMapper.selectMesPositionById(id);
    }

    @Override
    public List<MesPosition> selectMesPositionList(MesPosition mesPosition)
    {
        return mesPositionMapper.selectMesPositionList(mesPosition);
    }

    @Override
    public int insertMesPosition(MesPosition mesPosition)
    {
        mesPosition.setCreateTime(DateUtils.getNowDate());
        return mesPositionMapper.insertMesPosition(mesPosition);
    }

    @Override
    public int updateMesPosition(MesPosition mesPosition)
    {
        mesPosition.setUpdateTime(DateUtils.getNowDate());
        return mesPositionMapper.updateMesPosition(mesPosition);
    }

    @Override
    public int deleteMesPositionByIds(String ids)
    {
        return mesPositionMapper.deleteMesPositionByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesPositionById(Long id)
    {
        return mesPositionMapper.deleteMesPositionById(id);
    }

    @Override
    public String importData(List<MesPosition> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
