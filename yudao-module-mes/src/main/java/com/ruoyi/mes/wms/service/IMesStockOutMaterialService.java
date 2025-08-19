package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;
import com.ruoyi.mes.wms.vo.ReportStockOutMaterial;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-08-06
 */
public interface IMesStockOutMaterialService
{
    public MesStockOutMaterial selectMesStockOutMaterialById(Long id);

    public List<MesStockOutMaterial> selectMesStockOutMaterialList(MesStockOutMaterial mesStockOutMaterial);

    public int insertMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial);

    public int updateMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial);

    public int deleteMesStockOutMaterialByIds(String ids);

    public int deleteMesStockOutMaterialByStockOutIds(String ids);

    public int deleteMesStockOutMaterialById(Long id);

    public int deleteMesStockOutMaterialByStockOutId(Long id);

    public int updateMesStock(MesStockOutMaterial mesStockOutMaterial);

    String importData(List<MesStockOutMaterial> userList, Boolean isUpdateSupport, String operName);

    public List<ReportStockOutMaterial> listReportStockOutMaterial(ReportStockOutMaterial reportStockOutMaterial);
}
