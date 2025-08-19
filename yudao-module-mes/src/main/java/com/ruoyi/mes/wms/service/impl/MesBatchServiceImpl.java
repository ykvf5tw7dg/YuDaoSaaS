package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesBatch;
import com.ruoyi.mes.wms.mapper.MesBatchMapper;
import com.ruoyi.mes.wms.service.IMesBatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesBatchServiceImpl implements IMesBatchService 
{
    @Autowired
    private MesBatchMapper mesBatchMapper;

    @Override
    public MesBatch selectMesBatchById(Long id)
    {
        return mesBatchMapper.selectMesBatchById(id);
    }

    @Override
    public MesBatch selectMesBatchByStockInId(Long id) {
        return mesBatchMapper.selectMesBatchByStockInId(id);
    }

    @Override
    public List<MesBatch> selectMesBatchList(MesBatch mesBatch)
    {
        return mesBatchMapper.selectMesBatchList(mesBatch);
    }

    @Override
    public int insertMesBatch(MesBatch mesBatch)
    {
        mesBatch.setCreateTime(DateUtils.getNowDate());
        return mesBatchMapper.insertMesBatch(mesBatch);
    }

    @Override
    public int updateMesBatch(MesBatch mesBatch)
    {
        mesBatch.setUpdateTime(DateUtils.getNowDate());
        return mesBatchMapper.updateMesBatch(mesBatch);
    }

    @Override
    public int deleteMesBatchByIds(String ids)
    {
        return mesBatchMapper.deleteMesBatchByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesBatchById(Long id)
    {
        return mesBatchMapper.deleteMesBatchById(id);
    }

    @Override
    public String importData(List<MesBatch> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
