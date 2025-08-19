package com.ruoyi.mes.unitname.service;

import java.util.List;

import com.ruoyi.mes.supplier.domain.Supplier;
import com.ruoyi.mes.unitname.domain.MesUnitname;

/**
 * 计量单位Service接口
 * 
 * @author ruoyi
 * @date 2022-03-15
 */
public interface IMesUnitnameService 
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
     * 批量删除计量单位
     * 
     * @param ids 需要删除的计量单位主键集合
     * @return 结果
     */
    public int deleteMesUnitnameByIds(String ids);

    /**
     * 删除计量单位信息
     * 
     * @param id 计量单位主键
     * @return 结果
     */
    public int deleteMesUnitnameById(Long id);
    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<MesUnitname> userList, Boolean isUpdateSupport, String operName);
}
