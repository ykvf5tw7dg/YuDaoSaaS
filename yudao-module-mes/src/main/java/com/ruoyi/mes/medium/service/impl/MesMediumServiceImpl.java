package com.ruoyi.mes.medium.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.medium.domain.MesMedium;
import com.ruoyi.mes.medium.mapper.MesMediumMapper;
import com.ruoyi.mes.medium.service.MesMediumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MesMediumServiceImpl implements MesMediumService {

    @Autowired
    private MesMediumMapper mesMediumMapper;

    @Override
    public List<MesMedium> listMedium(MesMedium mesMedium) {
        return mesMediumMapper.listMedium(mesMedium);
    }

    @Override
    public MesMedium getMediumById(Long id) {
        return mesMediumMapper.getMediumById(id);
    }

    @Override
    public int insertMedium(MesMedium mesMedium) {
        return mesMediumMapper.insertMedium(mesMedium);
    }

    @Override
    public int updateMedium(MesMedium mesMedium) {
        return mesMediumMapper.updateMedium(mesMedium);
    }

    @Override
    public int deleteMedium(Long id) {
        return mesMediumMapper.deleteMedium(id);
    }

    @Override
    public int deleteMediumByIds(String ids) {
        return mesMediumMapper.deleteByIds(Convert.toStrArray(ids));
    }
}
