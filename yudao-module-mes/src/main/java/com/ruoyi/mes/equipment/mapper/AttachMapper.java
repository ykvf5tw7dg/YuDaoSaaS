package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.Attach;

import java.util.List;

public interface AttachMapper {
    int deleteByPrimaryKey(String[] id);

    int insertSelective(Attach record);

    Attach selectByPrimaryKey(Integer id);

    Attach selectAttachByCode(String code);

    int updateByPrimaryKeySelective(Attach record);

    List<Attach> selectAttachList(Attach attach);




}
