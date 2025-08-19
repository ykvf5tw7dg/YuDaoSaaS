package com.ruoyi.mes.sensor.mapper;

import java.util.List;
import com.ruoyi.mes.sensor.domain.MesSensor;

/**
 * 传感器Mapper接口
 * 
 * @author robin
 * @date 2022-04-07
 */
public interface MesSensorMapper 
{
    /**
     * 查询传感器
     * 
     * @param id 传感器主键
     * @return 传感器
     */
    public MesSensor selectMesSensorById(Long id);

    /**
     * 查询传感器列表
     * 
     * @param mesSensor 传感器
     * @return 传感器集合
     */
    public List<MesSensor> selectMesSensorList(MesSensor mesSensor);

    /**
     * 新增传感器
     * 
     * @param mesSensor 传感器
     * @return 结果
     */
    public int insertMesSensor(MesSensor mesSensor);

    /**
     * 修改传感器
     * 
     * @param mesSensor 传感器
     * @return 结果
     */
    public int updateMesSensor(MesSensor mesSensor);

    /**
     * 删除传感器
     * 
     * @param id 传感器主键
     * @return 结果
     */
    public int deleteMesSensorById(Long id);

    /**
     * 批量删除传感器
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesSensorByIds(String[] ids);
}
