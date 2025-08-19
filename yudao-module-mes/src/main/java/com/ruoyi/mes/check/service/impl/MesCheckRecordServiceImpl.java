package com.ruoyi.mes.check.service.impl;

import com.ruoyi.mes.check.domain.MesCheckRecord;
import com.ruoyi.mes.check.mapper.MesCheckRecordMapper;
import com.ruoyi.mes.check.service.IMesCheckRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesCheckRecordServiceImpl implements IMesCheckRecordService {

    @Autowired
    MesCheckRecordMapper mesCheckRecordMapper;


    @Override
    public List<MesCheckRecord> selectMesCheckRecordList(MesCheckRecord mesCheckRecord) {
        return mesCheckRecordMapper.selectMesCheckRecordList(mesCheckRecord);
    }
}
