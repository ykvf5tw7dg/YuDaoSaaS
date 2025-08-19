package com.ruoyi.mes.medium.mapper;

import com.ruoyi.mes.medium.domain.MesMedium;

import java.util.List;

public interface MesMediumMapper {

    List<MesMedium> listMedium(MesMedium mesMedium);

    MesMedium getMediumById(Long id);

    int insertMedium(MesMedium mesMedium);

    int updateMedium(MesMedium mesMedium);

    int deleteMedium(Long id);

    int deleteByIds(String[] ids);
}
