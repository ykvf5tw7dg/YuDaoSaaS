package com.ruoyi.mes.mission.service;

import com.ruoyi.mes.mission.domain.MissionPdf;

import java.util.List;

public interface MissionPdfService {

    List<MissionPdf> listMissionPdf(MissionPdf pdf);

    int insertMissionPdf(MissionPdf missionPdf);

    int deleteMissionPdf(String ids);

    MissionPdf getMissionPdfById(Long id);

}
