package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckMethod;

/**
 * 检验方法Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckMethodService 
{
    /**
     * 查询检验方法
     * 
     * @param id 检验方法主键
     * @return 检验方法
     */
    public MesCheckMethod selectMesCheckMethodById(Long id);

    /**
     * 查询检验方法列表
     * 
     * @param mesCheckMethod 检验方法
     * @return 检验方法集合
     */
    public List<MesCheckMethod> selectMesCheckMethodList(MesCheckMethod mesCheckMethod);

    /**
     * 新增检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    public int insertMesCheckMethod(MesCheckMethod mesCheckMethod);

    /**
     * 修改检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    public int updateMesCheckMethod(MesCheckMethod mesCheckMethod);

    /**
     * 批量删除检验方法
     * 
     * @param ids 需要删除的检验方法主键集合
     * @return 结果
     */
    public int deleteMesCheckMethodByIds(String ids);

    /**
     * 删除检验方法信息
     * 
     * @param id 检验方法主键
     * @return 结果
     */
    public int deleteMesCheckMethodById(Long id);
}
