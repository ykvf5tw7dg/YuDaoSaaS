package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockOut;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.mapper.MesStockOutMapper;
import com.ruoyi.mes.wms.mapper.MesStockOutMaterialMapper;
import com.ruoyi.mes.wms.mapper.MesStockMapper;
import com.ruoyi.mes.wms.service.IMesStockOutMaterialService;
import com.ruoyi.mes.wms.vo.ReportStockOutMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MesStockOutMaterialServiceImpl implements IMesStockOutMaterialService
{

    @Autowired
    private MesStockOutMaterialMapper mesStockOutMaterialMapper;

    @Autowired
    private MesStockMapper mesStockMapper;


    @Override
    public MesStockOutMaterial selectMesStockOutMaterialById(Long id) {
        return mesStockOutMaterialMapper.selectMesStockOutMaterialById(id);
    }

    @Override
    public List<MesStockOutMaterial> selectMesStockOutMaterialList(MesStockOutMaterial mesStockOutMaterial) {
        return mesStockOutMaterialMapper.selectMesStockOutMaterialList(mesStockOutMaterial);
    }

    @Override
    public int insertMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial) {
        return mesStockOutMaterialMapper.insertMesStockOutMaterial(mesStockOutMaterial);
    }

    @Override
    public int updateMesStockOutMaterial(MesStockOutMaterial mesStockOutMaterial) {
        return mesStockOutMaterialMapper.updateMesStockOutMaterial(mesStockOutMaterial);
    }

    @Override
    public int deleteMesStockOutMaterialByIds(String ids) {
        return mesStockOutMaterialMapper.deleteMesStockOutMaterialByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockOutMaterialByStockOutIds(String ids) {
        return mesStockOutMaterialMapper.deleteMesStockOutMaterialByStockOutIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockOutMaterialById(Long id) {
        return mesStockOutMaterialMapper.deleteMesStockOutMaterialById(id);
    }

    @Override
    public int deleteMesStockOutMaterialByStockOutId(Long id) {
        return mesStockOutMaterialMapper.deleteMesStockOutMaterialByStockOutId(id);
    }

    @Override
    public int updateMesStock(MesStockOutMaterial mesStockOutMaterial) {
        MesStock mesStock= mesStockMapper.selectMesStockByMaterialId(mesStockOutMaterial.getMaterialId());
        int row = 0;
        if(mesStock!=null){
            mesStock.setStockCurrent(mesStock.getStockCurrent().subtract(mesStockOutMaterial.getNum()));
            row = mesStockMapper.updateMesStock(mesStock);
        }else{
//            mesStock = new MesStock();
//            mesStock.setMaterialId(mesStockOutMaterial.getMaterialId());
//            mesStock.setMaterialName(mesStockOutMaterial.getMaterialName());
//            mesStock.setMaterialType(mesStockOutMaterial.getMaterialType());
//            mesStock.setGroupName(mesStockOutMaterial.getGroupName());
//            mesStock.setStockCurrent(mesStockOutMaterial.getNum());
//            row = mesStockMapper.insertMesStock(mesStock);
        }
        return row;
    }

    @Override
    public String importData(List<MesStockOutMaterial> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public List<ReportStockOutMaterial> listReportStockOutMaterial(ReportStockOutMaterial reportStockOutMaterial) {
        return mesStockOutMaterialMapper.listReportStockOutMaterial(reportStockOutMaterial);
    }
}
