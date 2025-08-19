package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.vo.ReportStock;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesStockMapper 
{
    public MesStock selectMesStockById(Long id);

    public MesStock selectMesStockByMaterialId(Long materialId);

    public MesStock selectMesStockByBoxId(Long boxId);

    public List<MesStock> selectMesStockList(MesStock mesStock);

    public List<MesStock> selectMesStockListReceive(MesStock mesStock);

    public List<MesStock> selectMesStockListShelves(MesStock mesStock);

    public int insertMesStock(MesStock mesStock);

    public int updateMesStock(MesStock mesStock);

    public int deleteMesStockById(Long id);

    public int deleteMesStockByIds(String[] ids);

    public int deleteMesStockByStockInId(Long id);
    public int deleteMesStockByStockInIds(String[] ids);

    public int deleteMesStockByBoxId(Long id);

    MesStock getStockSumByOutMaterial(MesStockOutMaterial material);
    public List<MesStock> selectMesStockListByOutMaterial(MesStockOutMaterial material);
    public List<ReportStock> listReportStock(ReportStock reportStock);
}
