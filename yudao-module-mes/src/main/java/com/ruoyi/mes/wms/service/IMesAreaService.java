package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesArea;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesAreaService 
{
    public MesArea selectMesAreaById(Long id);

    public List<MesArea> selectMesAreaList(MesArea mesArea);

    public int insertMesArea(MesArea mesArea);

    public int updateMesArea(MesArea mesArea);

    public int deleteMesAreaByIds(String ids);

    public int deleteMesAreaById(Long id);

    String importData(List<MesArea> userList, Boolean isUpdateSupport, String operName);
}
