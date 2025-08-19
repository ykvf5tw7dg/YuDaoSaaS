package com.ruoyi.mes.mission.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.mission.domain.MissionPdf;
import com.ruoyi.mes.mission.mapper.MesMissionPdfMapper;
import com.ruoyi.mes.mission.service.MissionPdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class MissionPdfServiceImpl implements MissionPdfService {

    @Autowired
    private MesMissionPdfMapper mesMissionPdfMapper;

    @Override
    public List<MissionPdf> listMissionPdf(MissionPdf pdf) {
        return mesMissionPdfMapper.listMissionPdf(pdf);
    }

    @Override
    public int insertMissionPdf(MissionPdf missionPdf) {
        return mesMissionPdfMapper.insertMissionPdf(missionPdf);
    }

    @Override
    public int deleteMissionPdf(String ids) {
        String[] strArray = Convert.toStrArray(ids);
        for (String s : strArray) {
            MissionPdf missionPdfById = mesMissionPdfMapper.getMissionPdfById(Long.valueOf(s));
            if (ObjectUtil.isNotNull(missionPdfById)) {
                String path = missionPdfById.getPath();
                if (!ObjectUtil.isEmpty(path)) {
                    File file = new File(path);
                    if (file.exists()) {
                        if (file.delete()) {
                            System.out.println("文件删除成功: " + path);
                        } else {
                            System.out.println("文件删除失败: " + path);
                        }
                    } else {
                        System.out.println("文件不存在: " + path);
                    }
                }
            }
        }
        return mesMissionPdfMapper.deleteMissionPdf(strArray);
    }

    @Override
    public MissionPdf getMissionPdfById(Long id) {
        return mesMissionPdfMapper.getMissionPdfById(id);
    }
}
