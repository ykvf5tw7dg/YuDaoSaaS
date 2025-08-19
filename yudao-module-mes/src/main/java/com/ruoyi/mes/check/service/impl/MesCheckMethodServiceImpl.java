package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckMethodMapper;
import com.ruoyi.mes.check.domain.MesCheckMethod;
import com.ruoyi.mes.check.service.IMesCheckMethodService;
import com.ruoyi.common.core.text.Convert;

/**
 * 检验方法Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckMethodServiceImpl implements IMesCheckMethodService 
{
    @Autowired
    private MesCheckMethodMapper mesCheckMethodMapper;

    /**
     * 查询检验方法
     * 
     * @param id 检验方法主键
     * @return 检验方法
     */
    @Override
    public MesCheckMethod selectMesCheckMethodById(Long id)
    {
        return mesCheckMethodMapper.selectMesCheckMethodById(id);
    }

    /**
     * 查询检验方法列表
     * 
     * @param mesCheckMethod 检验方法
     * @return 检验方法
     */
    @Override
    public List<MesCheckMethod> selectMesCheckMethodList(MesCheckMethod mesCheckMethod)
    {
        return mesCheckMethodMapper.selectMesCheckMethodList(mesCheckMethod);
    }

    /**
     * 新增检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    @Override
    public int insertMesCheckMethod(MesCheckMethod mesCheckMethod)
    {
        mesCheckMethod.setCreateBy(ShiroUtils.getLoginName());
        mesCheckMethod.setCreateTime(DateUtils.getNowDate());
        return mesCheckMethodMapper.insertMesCheckMethod(mesCheckMethod);
    }

    /**
     * 修改检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    @Override
    public int updateMesCheckMethod(MesCheckMethod mesCheckMethod)
    {
        mesCheckMethod.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckMethod.setUpdateTime(DateUtils.getNowDate());
        return mesCheckMethodMapper.updateMesCheckMethod(mesCheckMethod);
    }

    /**
     * 批量删除检验方法
     * 
     * @param ids 需要删除的检验方法主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckMethodByIds(String ids)
    {
        return mesCheckMethodMapper.deleteMesCheckMethodByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除检验方法信息
     * 
     * @param id 检验方法主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckMethodById(Long id)
    {
        return mesCheckMethodMapper.deleteMesCheckMethodById(id);
    }
}
