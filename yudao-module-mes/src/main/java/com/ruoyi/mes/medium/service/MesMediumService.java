package com.ruoyi.mes.medium.service;

import com.ruoyi.mes.medium.domain.MesMedium;

import java.util.List;

public interface MesMediumService {

    List<MesMedium> listMedium(MesMedium mesMedium);

    MesMedium getMediumById(Long id);

    int insertMedium(MesMedium mesMedium);

    int updateMedium(MesMedium mesMedium);

    int deleteMedium(Long id);

    int deleteMediumByIds(String ids);

}
