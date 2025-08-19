package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.Attach;
import com.ruoyi.mes.equipment.mapper.AttachMapper;
import com.ruoyi.mes.equipment.service.AttachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AttachServiceImpl implements AttachService {
    @Autowired
    private AttachMapper attachMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return attachMapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }

    @Override
    public int insertSelective(Attach record) {
        String attachCode = record.getAttachCode();
        Attach attach = attachMapper.selectAttachByCode(attachCode);
        if (attach == null){
            return attachMapper.insertSelective(record);
        }else {
            throw new ServiceException("已存在相同备件，请入库");
        }
    }

    @Override
    public Attach selectByPrimaryKey(Integer id) {
        return attachMapper.selectByPrimaryKey(id);
    }

    @Override
    public Attach selectAttachByCode(String code) {
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(Attach record) {
        return attachMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<Attach> selectAttachList(Attach attach) {
        return attachMapper.selectAttachList(attach);
    }

    @Override
    public String importData(List<Attach> userList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Attach user : userList)
        {
            try
            {
                user.setCreateBy(operName);
                user.setStatus("0");
                this.insertSelective(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据导入失败：";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }
}
