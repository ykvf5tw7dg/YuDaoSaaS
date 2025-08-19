package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesStockInMaterialMapper 
{
    public MesStockInMaterial selectMesStockInMaterialById(Long id);

    public List<MesStockInMaterial> selectMesStockInMaterialList(MesStockInMaterial mesStockInMaterial);

    public int insertMesStockInMaterial(MesStockInMaterial mesStockInMaterial);

    public int updateMesStockInMaterial(MesStockInMaterial mesStockInMaterial);

    public int deleteMesStockInMaterialById(Long id);

    public int deleteMesStockInMaterialByIds(String[] ids);

    public int deleteMesStockInMaterialByStockInId(Long id);

    public int deleteMesStockInMaterialByStockInIds(String[] ids);
    public List<ReportStockInMaterial> listReportStockInMaterial(ReportStockInMaterial reportStockInMaterial);
}
