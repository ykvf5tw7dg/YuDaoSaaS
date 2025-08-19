package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.vo.ReportStock;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesStockService 
{
    public MesStock selectMesStockById(Long id);

    public MesStock selectMesStockByMaterialId(Long materialId);

    public MesStock selectMesStockByBoxId(Long boxId);

    public List<MesStock> selectMesStockList(MesStock mesStock);

    public List<MesStock> selectMesStockListReceive(MesStock mesStock);

    public List<MesStock> selectMesStockListShelves(MesStock mesStock);

    public int insertMesStock(MesStock mesStock);

    public int updateMesStock(MesStock mesStock);

    public int deleteMesStockByIds(String ids);

    public int deleteMesStockById(Long id);
    public int deleteMesStockByStockInId(Long id);
    public int deleteMesStockByStockInIds(String ids);

    public int deleteMesStockByBoxId(Long id);

    String importData(List<MesStock> userList, Boolean isUpdateSupport, String operName);

    MesStock getStockSumByOutMaterial(MesStockOutMaterial material);
    public List<MesStock> selectMesStockListByOutMaterial(MesStockOutMaterial material);
    public List<ReportStock> listReportStock(ReportStock reportStock);
}
