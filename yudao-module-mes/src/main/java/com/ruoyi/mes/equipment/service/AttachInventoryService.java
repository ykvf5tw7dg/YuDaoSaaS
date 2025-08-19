package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.AttachInventory;

import java.util.List;

public interface AttachInventoryService {

    int deleteByPrimaryKey(String id);

    int insertSelective(AttachInventory record);

    AttachInventory selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(AttachInventory record);

    List<AttachInventory> selectAttachInventoryList(AttachInventory attachInventory);
    int updAttachInventoryIsDelete(AttachInventory attachInventory);

}
