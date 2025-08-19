package com.ruoyi.mes.mission.mapper;

import com.ruoyi.mes.mission.domain.MissionPdf;

import java.util.List;

public interface MesMissionPdfMapper {

    List<MissionPdf> listMissionPdf(MissionPdf missionPdf);

    MissionPdf getMissionPdfById(Long id);

    int insertMissionPdf(MissionPdf missionPdf);

    int deleteMissionPdf(String[] ids);

}
