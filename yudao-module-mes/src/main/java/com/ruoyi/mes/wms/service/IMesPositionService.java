package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesPosition;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesPositionService 
{
    public MesPosition selectMesPositionById(Long id);

    public List<MesPosition> selectMesPositionList(MesPosition mesPosition);

    public int insertMesPosition(MesPosition mesPosition);

    public int updateMesPosition(MesPosition mesPosition);

    public int deleteMesPositionByIds(String ids);

    public int deleteMesPositionById(Long id);

    String importData(List<MesPosition> userList, Boolean isUpdateSupport, String operName);
}
