package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.mes.equipment.domain.AttachUseLog;
import com.ruoyi.mes.equipment.mapper.AttachUseLogMapper;
import com.ruoyi.mes.equipment.service.AttachUseLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttachUseLogServiceImpl implements AttachUseLogService {

    @Autowired
    private AttachUseLogMapper attachUseLogMapper;

    @Override
    public int insertSelective(AttachUseLog record) {
        return attachUseLogMapper.insertSelective(record);
    }

    @Override
    public AttachUseLog selectByPrimaryKey(Integer id) {
        return attachUseLogMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<AttachUseLog> selectAttachUseLog(AttachUseLog attachUseLog) {
        return attachUseLogMapper.selectAttachUseLog(attachUseLog);
    }
}
