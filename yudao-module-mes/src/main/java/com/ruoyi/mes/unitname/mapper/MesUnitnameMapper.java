package com.ruoyi.mes.unitname.mapper;

import java.util.List;
import com.ruoyi.mes.unitname.domain.MesUnitname;

/**
 * 计量单位Mapper接口
 * 
 * @author ruoyi
 * @date 2022-03-15
 */
public interface MesUnitnameMapper 
{
    /**
     * 查询计量单位
     * 
     * @param id 计量单位主键
     * @return 计量单位
     */
    public MesUnitname selectMesUnitnameById(Long id);

    /**
     * 查询计量单位列表
     * 
     * @param mesUnitname 计量单位
     * @return 计量单位集合
     */
    public List<MesUnitname> selectMesUnitnameList(MesUnitname mesUnitname);

    /**
     * 新增计量单位
     * 
     * @param mesUnitname 计量单位
     * @return 结果
     */
    public int insertMesUnitname(MesUnitname mesUnitname);

    /**
     * 修改计量单位
     * 
     * @param mesUnitname 计量单位
     * @return 结果
     */
    public int updateMesUnitname(MesUnitname mesUnitname);

    /**
     * 删除计量单位
     * 
     * @param id 计量单位主键
     * @return 结果
     */
    public int deleteMesUnitnameById(Long id);

    /**
     * 批量删除计量单位
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesUnitnameByIds(String[] ids);
}
