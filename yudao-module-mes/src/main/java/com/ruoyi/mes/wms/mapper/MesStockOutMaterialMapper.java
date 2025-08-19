package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;
import com.ruoyi.mes.wms.vo.ReportStockOutMaterial;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-08-06
 */
public interface MesStockOutMaterialMapper 
{
    public MesStockOutMaterial selectMesStockOutMaterialById(Long id);

    public List<MesStockOutMaterial> selectMesStockOutMaterialList(MesStockOutMaterial mesStockOutMaterial);

    public int insertMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial);

    public int updateMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial);

    public int deleteMesStockOutMaterialById(Long id);

    public int deleteMesStockOutMaterialByIds(String[] ids);

    public int deleteMesStockOutMaterialByStockOutId(Long id);

    public int deleteMesStockOutMaterialByStockOutIds(String[] ids);
    public List<ReportStockOutMaterial> listReportStockOutMaterial(ReportStockOutMaterial reportStockOutMaterial);
}
