package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesPosition;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.mapper.MesStockMapper;
import com.ruoyi.mes.wms.service.IMesPositionService;
import com.ruoyi.mes.wms.service.IMesStockService;
import com.ruoyi.mes.wms.vo.ReportStock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesStockServiceImpl implements IMesStockService 
{
    @Autowired
    private MesStockMapper mesStockMapper;

    @Autowired
    private IMesPositionService positionService;

    @Override
    public MesStock selectMesStockById(Long id)
    {
        return mesStockMapper.selectMesStockById(id);
    }

    @Override
    public MesStock selectMesStockByMaterialId(Long materialId) {
        return mesStockMapper.selectMesStockByMaterialId(materialId);
    }

    @Override
    public MesStock selectMesStockByBoxId(Long boxId) {
        return mesStockMapper.selectMesStockByBoxId(boxId);
    }

    @Override
    public List<MesStock> selectMesStockList(MesStock mesStock)
    {
        return mesStockMapper.selectMesStockList(mesStock);
    }

    @Override
    public List<MesStock> selectMesStockListReceive(MesStock mesStock) {
        return mesStockMapper.selectMesStockListReceive(mesStock);
    }

    @Override
    public List<MesStock> selectMesStockListShelves(MesStock mesStock) {
        return mesStockMapper.selectMesStockListShelves(mesStock);
    }

    @Override
    public int insertMesStock(MesStock mesStock)
    {
        mesStock.setCreateTime(DateUtils.getNowDate());
        return mesStockMapper.insertMesStock(mesStock);
    }

    @Override
    public int updateMesStock(MesStock mesStock)
    {
        if(mesStock.getPosId()!=null){
            MesPosition position = positionService.selectMesPositionById(mesStock.getPosId());
            if(position!=null){
                mesStock.setWhseId(Long.valueOf(position.getWarehouse().getId()));
                mesStock.setAreaId(position.getArea().getId());
            }
        }
        mesStock.setUpdateTime(DateUtils.getNowDate());
        return mesStockMapper.updateMesStock(mesStock);
    }

    @Override
    public int deleteMesStockByIds(String ids)
    {
        return mesStockMapper.deleteMesStockByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockById(Long id)
    {
        return mesStockMapper.deleteMesStockById(id);
    }

    @Override
    public int deleteMesStockByStockInId(Long id) {
        return mesStockMapper.deleteMesStockByStockInId(id);
    }

    @Override
    public int deleteMesStockByStockInIds(String ids) {
        return mesStockMapper.deleteMesStockByStockInIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteMesStockByBoxId(Long id) {
        return mesStockMapper.deleteMesStockByBoxId(id);
    }

    @Override
    public String importData(List<MesStock> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public MesStock getStockSumByOutMaterial(MesStockOutMaterial material) {
        return mesStockMapper.getStockSumByOutMaterial(material);
    }

    @Override
    public List<MesStock> selectMesStockListByOutMaterial(MesStockOutMaterial material) {
        return mesStockMapper.selectMesStockListByOutMaterial(material);
    }

    @Override
    public List<ReportStock> listReportStock(ReportStock reportStock) {
        return mesStockMapper.listReportStock(reportStock);
    }
}
