package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.Attach;
import com.ruoyi.mes.equipment.domain.AttachInventory;
import com.ruoyi.mes.equipment.domain.AttachUseLog;
import com.ruoyi.mes.equipment.mapper.AttachInventoryMapper;
import com.ruoyi.mes.equipment.mapper.AttachMapper;
import com.ruoyi.mes.equipment.mapper.AttachUseLogMapper;
import com.ruoyi.mes.equipment.service.AttachInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
@Service
@Transactional
public class AttachInventoryServiceImpl implements AttachInventoryService {
    @Autowired
    private AttachInventoryMapper attachInventoryMapper;
    @Autowired
    private AttachMapper attachMapper;
    @Autowired
    private AttachUseLogMapper attachUseLogMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return attachInventoryMapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }


    @Override
    public int insertSelective(AttachInventory record) {

        Attach attach = attachMapper.selectByPrimaryKey(record.getAttachId());
        Integer attachNumber = attach.getAttachNumber();
        int num = attachNumber + Integer.parseInt(record.getInventoryQuantity());
        attach.setAttachNumber(num);
        int i1 = attachMapper.updateByPrimaryKeySelective(attach);
        if (i1<1){
            return 0;
        }else {
            return attachInventoryMapper.insertSelective(record);
        }
    }

    @Override
    public AttachInventory selectByPrimaryKey(Integer id) {
        return attachInventoryMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(AttachInventory record) {
        return attachInventoryMapper.updateByPrimaryKeySelective(record);
    }
    @Override
    public List<AttachInventory> selectAttachInventoryList(AttachInventory attachInventory) {
        return attachInventoryMapper.selectAttachInventoryList(attachInventory);
    }

    @Override
    public int updAttachInventoryIsDelete(AttachInventory attachInventory) {

        // AttachInventory attachInventory = attachInventoryMapper.selectByPrimaryKey(id);
        String inventoryQuantity = attachInventory.getInventoryQuantity();
        Integer attachId = attachInventory.getAttachId();
        Attach attach = attachMapper.selectByPrimaryKey(attachId);
        if (attach!=null){
            Integer attachNumber = attach.getAttachNumber();
            int num = attachNumber - Integer.parseInt(inventoryQuantity);
            if (num>=0){
                attach.setAttachNumber(num);
                int i1 = attachMapper.updateByPrimaryKeySelective(attach);
                if (i1<1){
                    //throw new RuntimeException("备件删除失败，请重新尝试");
                    throw new ServiceException("备件数量写入失败，请重新尝试");
                }
            }else {
                throw new ServiceException("备件数量不足");
            }
            AttachUseLog attachUseLog = new AttachUseLog();
            attachUseLog.setUseType(1);
            attachUseLog.setUseNumber(Integer.parseInt(inventoryQuantity));
            attachUseLog.setAttachId(attachId);
            SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
            String format = sdf.format(new Date());
            attachUseLog.setUseTime(format);
            attachUseLog.setPicker(attachInventory.getCreateBy());
            attachUseLog.setAttachNumber(attach.getAttachNumber());
            attachUseLog.setAttachName(attach.getAttachName());
            attachUseLog.setPicker(ShiroUtils.getLoginName());
            int i = attachUseLogMapper.insertSelective(attachUseLog);
            if (i<0){
                throw new ServiceException("备件使用信息添加失败");
            }
        }
        return attachInventoryMapper.updAttachInventoryIsDelete(attachInventory);
    }
}
