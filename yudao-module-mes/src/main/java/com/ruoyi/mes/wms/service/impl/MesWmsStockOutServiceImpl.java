package com.ruoyi.mes.wms.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeInfoMapper;
import com.ruoyi.mes.wms.domain.MesWmsStock;
import com.ruoyi.mes.wms.mapper.MesWmsStockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.wms.mapper.MesWmsStockOutMapper;
import com.ruoyi.mes.wms.domain.MesWmsStockOut;
import com.ruoyi.mes.wms.service.IMesWmsStockOutService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.util.NumberUtils;

/**
 * 领料出库Service业务层处理
 * 
 * @author machi
 * @date 2024-12-25
 */
@Service
public class MesWmsStockOutServiceImpl implements IMesWmsStockOutService 
{
    @Autowired
    private MesWmsStockOutMapper mesWmsStockOutMapper;

    @Autowired
    private MesQrcodeInfoMapper mesQrcodeInfoMapper;

    @Autowired
    private MesWmsStockMapper mesWmsStockMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询领料出库
     * 
     * @param id 领料出库主键
     * @return 领料出库
     */
    @Override
    public MesWmsStockOut selectMesWmsStockOutById(Long id)
    {
        return mesWmsStockOutMapper.selectMesWmsStockOutById(id);
    }

    /**
     * 查询领料出库列表
     * 
     * @param mesWmsStockOut 领料出库
     * @return 领料出库
     */
    @Override
    public List<MesWmsStockOut> selectMesWmsStockOutList(MesWmsStockOut mesWmsStockOut)
    {
        return mesWmsStockOutMapper.selectMesWmsStockOutList(mesWmsStockOut);
    }

    /**
     * 新增领料出库
     * 
     * @param mesWmsStockOut 领料出库
     * @return 结果
     */
    @Override
    public int insertMesWmsStockOut(MesWmsStockOut mesWmsStockOut)
    {
//        mesWmsStockOut.setCreateTime(DateUtils.getNowDate());
//        mesWmsStockOut.setOutNumber();
        return mesWmsStockOutMapper.insertMesWmsStockOut(mesWmsStockOut);
    }

    /**
     * 修改领料出库
     * 
     * @param mesWmsStockOut 领料出库
     * @return 结果
     */
    @Override
    public int updateMesWmsStockOut(MesWmsStockOut mesWmsStockOut)
    {
        mesWmsStockOut.setUpdateTime(DateUtils.getNowDate());
        return mesWmsStockOutMapper.updateMesWmsStockOut(mesWmsStockOut);
    }

    /**
     * 批量删除领料出库
     * 
     * @param ids 需要删除的领料出库主键
     * @return 结果
     */
    @Override
    public int deleteMesWmsStockOutByIds(String ids)
    {
        return mesWmsStockOutMapper.deleteMesWmsStockOutByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除领料出库信息
     * 
     * @param id 领料出库主键
     * @return 结果
     */
    @Override
    public int deleteMesWmsStockOutById(Long id)
    {
        return mesWmsStockOutMapper.deleteMesWmsStockOutById(id);
    }

    @Override
    public int batchInsertMesWmsStockOut(String code) {
        MesQrcodeInfo mesQrcodeInfo = new MesQrcodeInfo();
        mesQrcodeInfo.setCode(code);
        List<MesQrcodeInfo> mesQrcodeInfoList = mesQrcodeInfoMapper.selectMesQrcodeInfoList(mesQrcodeInfo);
        List<MesWmsStockOut> mesWmsStockOutList = new ArrayList<>();
        if (mesQrcodeInfoList != null && mesQrcodeInfoList.size() > 0){
            String qrCode = mesQrcodeInfoList.get(0).getQrCode();
            List<MesQrcodeInfo> mesQrcodeInfoList1 = mesQrcodeInfoMapper.selectMesQrcodeInfoByQrcode(qrCode);
            MesWmsStockOut mesWmsStockOut = new MesWmsStockOut();
            mesWmsStockOut.setQrCode(qrCode);
            List<MesWmsStockOut> mesWmsStockOutList1 = mesWmsStockOutMapper.selectMesWmsStockOutList(mesWmsStockOut);
            if (mesWmsStockOutList1.size() > 0){
                throw new RuntimeException("该批次产品已经出库！");
            }
            if (mesQrcodeInfoList1 != null && mesQrcodeInfoList1.size() > 0){
                for (MesQrcodeInfo mesQrcodeInfo1 : mesQrcodeInfoList1) {
                    mesWmsStockOut = new MesWmsStockOut();
                    mesWmsStockOut.setProductCode(mesQrcodeInfo1.getCode());
                    mesWmsStockOut.setProductType(mesQrcodeInfo1.getProductType());
                    mesWmsStockOut.setQrCode(qrCode);
                    // 入库之后维护修改二维码中的入库字段
                    jdbcTemplate.update("update mes_qrcode_info set is_claimed = 1 where code =?", mesQrcodeInfo1.getCode());
                    mesWmsStockOutList.add(mesWmsStockOut);
                }
            }
            return mesWmsStockOutMapper.batchInsertMesWmsStockOut(mesWmsStockOutList);
        }
        return 0;
    }
}
