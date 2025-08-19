package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockIn;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesStockInService 
{
    public MesStockIn selectMesStockInById(Long id);

    public List<MesStockIn> selectMesStockInList(MesStockIn mesStockIn);

    public int insertMesStockIn(MesStockIn mesStockIn);

    public int updateMesStockIn(MesStockIn mesStockIn);

    public int updateMesStockIn4Order(MesStock mesStock);

    public int deleteMesStockInByIds(String ids);

    public int deleteMesStockInById(Long id);

    public String getMaxNo(String datetime);

    String importData(List<MesStockIn> userList, Boolean isUpdateSupport, String operName);

    //初始化箱明细
    public int initBoxList(Long id);

    //更新入库单状态
    public int updateStockInStatus(Long id);

    public int insertMesStockIn4Order(String orderId, Long materialId, BigDecimal stockNum);
}
