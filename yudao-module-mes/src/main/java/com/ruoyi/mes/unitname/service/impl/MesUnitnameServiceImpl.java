package com.ruoyi.mes.unitname.service.impl;

import java.util.List;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.supplier.domain.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.unitname.mapper.MesUnitnameMapper;
import com.ruoyi.mes.unitname.domain.MesUnitname;
import com.ruoyi.mes.unitname.service.IMesUnitnameService;
import com.ruoyi.common.core.text.Convert;

/**
 * 计量单位Service业务层处理
 * 
 * @author ruoyi
 * @date 2022-03-15
 */
@Service
public class MesUnitnameServiceImpl implements IMesUnitnameService 
{
    @Autowired
    private MesUnitnameMapper mesUnitnameMapper;

    /**
     * 查询计量单位
     * 
     * @param id 计量单位主键
     * @return 计量单位
     */
    @Override
    public MesUnitname selectMesUnitnameById(Long id)
    {
        return mesUnitnameMapper.selectMesUnitnameById(id);
    }

    /**
     * 查询计量单位列表
     * 
     * @param mesUnitname 计量单位
     * @return 计量单位
     */
    @Override
    public List<MesUnitname> selectMesUnitnameList(MesUnitname mesUnitname)
    {
        return mesUnitnameMapper.selectMesUnitnameList(mesUnitname);
    }

    /**
     * 新增计量单位
     * 
     * @param mesUnitname 计量单位
     * @return 结果
     */
    @Override
    public int insertMesUnitname(MesUnitname mesUnitname)
    {
        mesUnitname.setCreateTime(DateUtils.getNowDate());
        return mesUnitnameMapper.insertMesUnitname(mesUnitname);
    }

    /**
     * 修改计量单位
     * 
     * @param mesUnitname 计量单位
     * @return 结果
     */
    @Override
    public int updateMesUnitname(MesUnitname mesUnitname)
    {
        mesUnitname.setUpdateTime(DateUtils.getNowDate());
        return mesUnitnameMapper.updateMesUnitname(mesUnitname);
    }

    /**
     * 批量删除计量单位
     * 
     * @param ids 需要删除的计量单位主键
     * @return 结果
     */
    @Override
    public int deleteMesUnitnameByIds(String ids)
    {
        return mesUnitnameMapper.deleteMesUnitnameByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除计量单位信息
     * 
     * @param id 计量单位主键
     * @return 结果
     */
    @Override
    public int deleteMesUnitnameById(Long id)
    {
        return mesUnitnameMapper.deleteMesUnitnameById(id);
    }

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importData(List<MesUnitname> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (MesUnitname user : userList)
        {
            try
            {
                user.setGroupNameCode(DictUtils.getDictValue("mes_unitname_group",user.getGroupName()));
                user.setCreateBy(operName);
                this.insertMesUnitname(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + user.getUnitName() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getUnitName() + " 导入失败：";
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
