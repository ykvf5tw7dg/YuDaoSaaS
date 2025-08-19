package com.ruoyi.mes.tbrecord.service.impl;

import com.ruoyi.mes.tbrecord.domain.TbRecord;
import com.ruoyi.mes.tbrecord.mapper.TbRecordMapper;
import com.ruoyi.mes.tbrecord.service.TbRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TbRecordServiceImpl implements TbRecordService {

    @Autowired
    private TbRecordMapper tbRecordMapper;


    @Override
    public List<TbRecord> selectTbRecordList(TbRecord tbRecord) {
        return tbRecordMapper.selectTbRecordList(tbRecord);
    }
}
