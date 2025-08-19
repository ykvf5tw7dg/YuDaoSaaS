package com.ruoyi.mes.check.mapper;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckStandard;

/**
 * 检验标准Mapper接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface MesCheckStandardMapper 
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
     * 删除检验标准
     * 
     * @param id 检验标准主键
     * @return 结果
     */
    public int deleteMesCheckStandardById(Long id);

    /**
     * 批量删除检验标准
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCheckStandardByIds(String[] ids);
}
