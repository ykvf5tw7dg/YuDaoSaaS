package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.AttachUseLog;

import java.util.List;

public interface AttachUseLogService {

    int insertSelective(AttachUseLog record);

    AttachUseLog selectByPrimaryKey(Integer id);

    List<AttachUseLog> selectAttachUseLog(AttachUseLog attachUseLog);

}
