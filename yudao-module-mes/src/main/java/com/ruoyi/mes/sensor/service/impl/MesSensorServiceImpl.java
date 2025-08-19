package com.ruoyi.mes.sensor.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.sensor.mapper.MesSensorMapper;
import com.ruoyi.mes.sensor.domain.MesSensor;
import com.ruoyi.mes.sensor.service.IMesSensorService;
import com.ruoyi.common.core.text.Convert;

/**
 * 传感器Service业务层处理
 * 
 * @author robin
 * @date 2022-04-07
 */
@Service
public class MesSensorServiceImpl implements IMesSensorService 
{
    @Autowired
    private MesSensorMapper mesSensorMapper;

    /**
     * 查询传感器
     * 
     * @param id 传感器主键
     * @return 传感器
     */
    @Override
    public MesSensor selectMesSensorById(Long id)
    {
        return mesSensorMapper.selectMesSensorById(id);
    }

    /**
     * 查询传感器列表
     * 
     * @param mesSensor 传感器
     * @return 传感器
     */
    @Override
    public List<MesSensor> selectMesSensorList(MesSensor mesSensor)
    {
        return mesSensorMapper.selectMesSensorList(mesSensor);
    }

    /**
     * 新增传感器
     * 
     * @param mesSensor 传感器
     * @return 结果
     */
    @Override
    public int insertMesSensor(MesSensor mesSensor)
    {
        mesSensor.setCreateTime(DateUtils.getNowDate());
        return mesSensorMapper.insertMesSensor(mesSensor);
    }

    /**
     * 修改传感器
     * 
     * @param mesSensor 传感器
     * @return 结果
     */
    @Override
    public int updateMesSensor(MesSensor mesSensor)
    {
        mesSensor.setUpdateTime(DateUtils.getNowDate());
        return mesSensorMapper.updateMesSensor(mesSensor);
    }

    /**
     * 批量删除传感器
     * 
     * @param ids 需要删除的传感器主键
     * @return 结果
     */
    @Override
    public int deleteMesSensorByIds(String ids)
    {
        return mesSensorMapper.deleteMesSensorByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除传感器信息
     * 
     * @param id 传感器主键
     * @return 结果
     */
    @Override
    public int deleteMesSensorById(Long id)
    {
        return mesSensorMapper.deleteMesSensorById(id);
    }
}
