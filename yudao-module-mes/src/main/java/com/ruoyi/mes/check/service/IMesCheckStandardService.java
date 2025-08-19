package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckStandard;

/**
 * 检验标准Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckStandardService 
{
    /**
     * 查询检验标准
     * 
     * @param id 检验标准主键
     * @return 检验标准
     */
    public MesCheckStandard selectMesCheckStandardById(Long id);

    /**
     * 查询检验标准列表
     * 
     * @param mesCheckStandard 检验标准
     * @return 检验标准集合
     */
    public List<MesCheckStandard> selectMesCheckStandardList(MesCheckStandard mesCheckStandard);

    /**
     * 新增检验标准
     * 
     * @param mesCheckStandard 检验标准
     * @return 结果
     */
    public int insertMesCheckStandard(MesCheckStandard mesCheckStandard);

    /**
     * 修改检验标准
     * 
     * @param mesCheckStandard 检验标准
     * @return 结果
     */
    public int updateMesCheckStandard(MesCheckStandard mesCheckStandard);

    /**
     * 批量删除检验标准
     * 
     * @param ids 需要删除的检验标准主键集合
     * @return 结果
     */
    public int deleteMesCheckStandardByIds(String ids);

    /**
     * 删除检验标准信息
     * 
     * @param id 检验标准主键
     * @return 结果
     */
    public int deleteMesCheckStandardById(Long id);
}
