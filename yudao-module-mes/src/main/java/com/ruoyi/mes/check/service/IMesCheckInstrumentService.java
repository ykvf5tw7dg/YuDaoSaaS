package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckInstrument;

/**
 * 检验仪器Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckInstrumentService 
{
    /**
     * 查询检验仪器
     * 
     * @param id 检验仪器主键
     * @return 检验仪器
     */
    public MesCheckInstrument selectMesCheckInstrumentById(Long id);

    /**
     * 查询检验仪器列表
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 检验仪器集合
     */
    public List<MesCheckInstrument> selectMesCheckInstrumentList(MesCheckInstrument mesCheckInstrument);

    /**
     * 新增检验仪器
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 结果
     */
    public int insertMesCheckInstrument(MesCheckInstrument mesCheckInstrument);

    /**
     * 修改检验仪器
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 结果
     */
    public int updateMesCheckInstrument(MesCheckInstrument mesCheckInstrument);

    /**
     * 批量删除检验仪器
     * 
     * @param ids 需要删除的检验仪器主键集合
     * @return 结果
     */
    public int deleteMesCheckInstrumentByIds(String ids);

    /**
     * 删除检验仪器信息
     * 
     * @param id 检验仪器主键
     * @return 结果
     */
    public int deleteMesCheckInstrumentById(Long id);
}
