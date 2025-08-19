package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesArea;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesAreaMapper 
{
    public MesArea selectMesAreaById(Long id);

    public List<MesArea> selectMesAreaList(MesArea mesArea);

    public int insertMesArea(MesArea mesArea);

    public int updateMesArea(MesArea mesArea);

    public int deleteMesAreaById(Long id);

    public int deleteMesAreaByIds(String[] ids);
}
