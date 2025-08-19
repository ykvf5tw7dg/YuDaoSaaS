package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckItemMapper;
import com.ruoyi.mes.check.domain.MesCheckItem;
import com.ruoyi.mes.check.service.IMesCheckItemService;
import com.ruoyi.common.core.text.Convert;

/**
 * 检验项目Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckItemServiceImpl implements IMesCheckItemService 
{
    @Autowired
    private MesCheckItemMapper mesCheckItemMapper;

    /**
     * 查询检验项目
     * 
     * @param id 检验项目主键
     * @return 检验项目
     */
    @Override
    public MesCheckItem selectMesCheckItemById(Long id)
    {
        return mesCheckItemMapper.selectMesCheckItemById(id);
    }

    /**
     * 查询检验项目列表
     * 
     * @param mesCheckItem 检验项目
     * @return 检验项目
     */
    @Override
    public List<MesCheckItem> selectMesCheckItemList(MesCheckItem mesCheckItem)
    {
        return mesCheckItemMapper.selectMesCheckItemList(mesCheckItem);
    }

    /**
     * 新增检验项目
     * 
     * @param mesCheckItem 检验项目
     * @return 结果
     */
    @Override
    public int insertMesCheckItem(MesCheckItem mesCheckItem)
    {
        mesCheckItem.setCreateBy(ShiroUtils.getLoginName());
        mesCheckItem.setCreateTime(DateUtils.getNowDate());
        return mesCheckItemMapper.insertMesCheckItem(mesCheckItem);
    }

    /**
     * 修改检验项目
     * 
     * @param mesCheckItem 检验项目
     * @return 结果
     */
    @Override
    public int updateMesCheckItem(MesCheckItem mesCheckItem)
    {
        mesCheckItem.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckItem.setUpdateTime(DateUtils.getNowDate());
        return mesCheckItemMapper.updateMesCheckItem(mesCheckItem);
    }

    /**
     * 批量删除检验项目
     * 
     * @param ids 需要删除的检验项目主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckItemByIds(String ids)
    {
        return mesCheckItemMapper.deleteMesCheckItemByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除检验项目信息
     * 
     * @param id 检验项目主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckItemById(Long id)
    {
        return mesCheckItemMapper.deleteMesCheckItemById(id);
    }
}
