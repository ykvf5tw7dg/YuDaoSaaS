package com.ruoyi.mes.check.service;

import com.ruoyi.mes.check.domain.MesCheckRecord;

import java.util.List;

public interface IMesCheckRecordService {

    public List<MesCheckRecord> selectMesCheckRecordList(MesCheckRecord mesCheckRecord);

}
