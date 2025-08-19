package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockIn;
import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.mapper.MesStockInMapper;
import com.ruoyi.mes.wms.mapper.MesStockInMaterialMapper;
import com.ruoyi.mes.wms.mapper.MesStockMapper;
import com.ruoyi.mes.wms.service.IMesStockInMaterialService;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MesStockInMaterialServiceImpl implements IMesStockInMaterialService
{
    @Autowired
    private MesStockInMapper mesStockInMapper;

    @Autowired
    private MesStockInMaterialMapper mesStockInMaterialMapper;

    @Autowired
    private MesStockMapper mesStockMapper;


    @Override
    public MesStockInMaterial selectMesStockInMaterialById(Long id) {
        return mesStockInMaterialMapper.selectMesStockInMaterialById(id);
    }

    @Override
    public List<MesStockInMaterial> selectMesStockInMaterialList(MesStockInMaterial mesStockInMaterial) {
        return mesStockInMaterialMapper.selectMesStockInMaterialList(mesStockInMaterial);
    }

    @Override
    public int insertMesStockInMaterial(MesStockInMaterial mesStockInMaterial) {
        return mesStockInMaterialMapper.insertMesStockInMaterial(mesStockInMaterial);
    }

    @Override
    public int updateMesStockInMaterial(MesStockInMaterial mesStockInMaterial) {
        return mesStockInMaterialMapper.updateMesStockInMaterial(mesStockInMaterial);
    }

    @Override
    public int deleteMesStockInMaterialByIds(String ids) {

        return mesStockInMaterialMapper.deleteMesStockInMaterialByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockInMaterialByStockInIds(String ids) {
        return mesStockInMaterialMapper.deleteMesStockInMaterialByStockInIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockInMaterialById(Long id) {
        return mesStockInMaterialMapper.deleteMesStockInMaterialById(id);
    }

    @Override
    public int deleteMesStockInMaterialByStockInId(Long id) {
        return mesStockInMaterialMapper.deleteMesStockInMaterialByStockInId(id);
    }

    @Override
    public int addMesStock(MesStockInMaterial mesStockInMaterial) {
        MesStock mesStock= mesStockMapper.selectMesStockByMaterialId(mesStockInMaterial.getMaterialId());
        int row = 0;
        if(mesStock!=null){
            mesStock.setStockCurrent(mesStock.getStockCurrent().add(mesStockInMaterial.getNum()));
            row = mesStockMapper.updateMesStock(mesStock);
        }else{
            mesStock = new MesStock();
            mesStock.setMaterialId(mesStockInMaterial.getMaterialId());
            mesStock.setMaterialName(mesStockInMaterial.getMaterialName());
            mesStock.setMaterialType(mesStockInMaterial.getMaterialType());
            mesStock.setGroupName(mesStockInMaterial.getGroupName());
            mesStock.setStockCurrent(mesStockInMaterial.getNum());
            MesStockIn mesStockIn = mesStockInMapper.selectMesStockInById(mesStockInMaterial.getStockInId());
            mesStock.setSupplier(mesStockIn.getSupplier());
            mesStock.setSupplierCode(mesStockIn.getSupplierCode());
            row = mesStockMapper.insertMesStock(mesStock);
        }
        return row;
    }

    @Override
    public List<ReportStockInMaterial> listReportStockInMaterial(ReportStockInMaterial reportStockInMaterial) {
        return mesStockInMaterialMapper.listReportStockInMaterial(reportStockInMaterial);
    }

    @Override
    public String importData(List<MesStockInMaterial> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
