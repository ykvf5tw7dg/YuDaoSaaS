package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockIn;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesStockInMapper
{
    public MesStockIn selectMesStockInById(Long id);

    public List<MesStockIn> selectMesStockInList(MesStockIn mesStockIn);

    public int insertMesStockIn(MesStockIn mesStockIn);

    public int updateMesStockIn(MesStockIn mesStockIn);

    public int deleteMesStockInById(Long id);

    public int deleteMesStockInByIds(String[] ids);

    public String getMaxNo(String datetime);
}
