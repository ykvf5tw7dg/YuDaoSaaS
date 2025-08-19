package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.AttachUseLog;

import java.util.List;

public interface AttachUseLogMapper {

    int insertSelective(AttachUseLog record);

    AttachUseLog selectByPrimaryKey(Integer id);

    List<AttachUseLog> selectAttachUseLog(AttachUseLog attachUseLog);

}
