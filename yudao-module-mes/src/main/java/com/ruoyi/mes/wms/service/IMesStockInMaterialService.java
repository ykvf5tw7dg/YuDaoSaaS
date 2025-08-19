package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesStockInMaterialService
{
    public MesStockInMaterial selectMesStockInMaterialById(Long id);

    public List<MesStockInMaterial> selectMesStockInMaterialList(MesStockInMaterial mesStockInMaterial);

    public int insertMesStockInMaterial(MesStockInMaterial mesStockInMaterial);

    public int updateMesStockInMaterial(MesStockInMaterial mesStockInMaterial);

    public int deleteMesStockInMaterialByIds(String ids);

    public int deleteMesStockInMaterialByStockInIds(String ids);

    public int deleteMesStockInMaterialById(Long id);

    public int deleteMesStockInMaterialByStockInId(Long id);

    public int addMesStock(MesStockInMaterial mesStockInMaterial);

    public List<ReportStockInMaterial> listReportStockInMaterial(ReportStockInMaterial reportStockInMaterial);

    String importData(List<MesStockInMaterial> userList, Boolean isUpdateSupport, String operName);
}
