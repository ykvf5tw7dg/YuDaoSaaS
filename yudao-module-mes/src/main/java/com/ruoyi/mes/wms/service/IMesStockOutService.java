package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockOut;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesStockOutService 
{
    public MesStockOut selectMesStockOutById(Long id);

    public List<MesStockOut> selectMesStockOutList(MesStockOut mesStockOut);

    public int insertMesStockOut(MesStockOut mesStockOut);

    public int updateMesStockOut(MesStockOut mesStockOut);
    public int updateMesStockOut4Sales(MesStockOut mesStockOut);

    public int deleteMesStockOutByIds(String ids);

    public int deleteMesStockOutById(Long id);

    public String getMaxNo(String datetime);

    String importData(List<MesStockOut> userList, Boolean isUpdateSupport, String operName);

    public int insertMesStockOut4Plan(String salesId, Long materialId, BigDecimal stockNum);
}
