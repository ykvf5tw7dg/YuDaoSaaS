package com.ruoyi.mes.check.mapper;

import com.ruoyi.mes.check.domain.MesCheckRecord;

import java.util.List;

public interface MesCheckRecordMapper {

    List<MesCheckRecord> selectMesCheckRecordList(MesCheckRecord mesCheckRecord);

}
