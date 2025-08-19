package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesPosition;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesPositionMapper 
{
    public MesPosition selectMesPositionById(Long id);

    public List<MesPosition> selectMesPositionList(MesPosition mesPosition);

    public int insertMesPosition(MesPosition mesPosition);

    public int updateMesPosition(MesPosition mesPosition);

    public int deleteMesPositionById(Long id);

    public int deleteMesPositionByIds(String[] ids);
}
