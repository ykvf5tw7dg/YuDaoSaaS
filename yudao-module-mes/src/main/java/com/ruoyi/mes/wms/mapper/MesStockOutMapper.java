package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockOut;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesStockOutMapper 
{
    public MesStockOut selectMesStockOutById(Long id);

    public List<MesStockOut> selectMesStockOutList(MesStockOut mesStockOut);

    public int insertMesStockOut(MesStockOut mesStockOut);

    public int updateMesStockOut(MesStockOut mesStockOut);

    public int deleteMesStockOutById(Long id);

    public int deleteMesStockOutByIds(String[] ids);

    public String getMaxNo(String datetime);
}
