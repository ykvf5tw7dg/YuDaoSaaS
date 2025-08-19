package com.ruoyi.mes.wms.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.QRcode.domain.MesQrcode;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeInfoMapper;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.wms.mapper.MesWmsStockMapper;
import com.ruoyi.mes.wms.domain.MesWmsStock;
import com.ruoyi.mes.wms.service.IMesWmsStockService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-16
 */
@Service
public class MesWmsStockServiceImpl implements IMesWmsStockService {
    @Autowired
    private MesWmsStockMapper mesWmsStockMapper;

    @Autowired
    private MesQrcodeInfoMapper mesQrcodeInfoMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询入库
     *
     * @param id 入库主键
     * @return 入库
     */
    @Override
    public MesWmsStock selectMesWmsStockById(Long id) {
        return mesWmsStockMapper.selectMesWmsStockById(id);
    }

    /**
     * 查询入库列表
     *
     * @param mesWmsStock 入库
     * @return 入库
     */
    @Override
    public List<MesWmsStock> selectMesWmsStockList(MesWmsStock mesWmsStock) {
        return mesWmsStockMapper.selectMesWmsStockList(mesWmsStock);
    }

    /**
     * 新增入库
     *
     * @param mesWmsStock 入库
     * @return 结果
     */
    @Override
    public int insertMesWmsStock(MesWmsStock mesWmsStock) {
        return mesWmsStockMapper.insertMesWmsStock(mesWmsStock);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchInsertMesWmsStock(String code) {
        MesQrcodeInfo mesQrcodeInfo = new MesQrcodeInfo();
        mesQrcodeInfo.setCode(code);
        List<MesQrcodeInfo> mesQrcodeInfoList = mesQrcodeInfoMapper.selectMesQrcodeInfoList(mesQrcodeInfo);
        List<MesWmsStock> mesWmsStockList = new ArrayList<>();
        if (mesQrcodeInfoList != null && mesQrcodeInfoList.size() > 0) {
            String qrCode = mesQrcodeInfoList.get(0).getQrCode();
            MesWmsStock mesWmsStock = new MesWmsStock();
            mesWmsStock.setQrCode(qrCode);
            List<MesWmsStock> mesWmsStocks = mesWmsStockMapper.selectMesWmsStockList(mesWmsStock);
            if (mesWmsStocks.size() > 0) {
                throw new RuntimeException("该批次产品已经入库！");
            }
            List<MesQrcodeInfo> mesQrcodeInfoList1 = mesQrcodeInfoMapper.selectMesQrcodeInfoByQrcode(qrCode);
            if (mesQrcodeInfoList1 != null && mesQrcodeInfoList1.size() > 0) {
                try {
                    for (MesQrcodeInfo mesQrcodeInfo1 : mesQrcodeInfoList1) {
                        mesWmsStock = new MesWmsStock();
                        mesWmsStock.setProductCode(mesQrcodeInfo1.getCode());
                        mesWmsStock.setProductType(mesQrcodeInfo1.getProductType());
                        mesWmsStock.setQrCode(qrCode);
                        mesWmsStockList.add(mesWmsStock);
                    }
                    // 入库之后维护修改二维码中的入库字段
                    jdbcTemplate.update("update mes_qrcode_info set is_in_stock = 1 where qrCode =?", qrCode);
                }catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return mesWmsStockMapper.batchInsertMesWmsStock(mesWmsStockList);
        }
        return 0;
    }

    /**
     * 扫码批次入库
     */

    /**
     * 修改入库
     *
     * @param mesWmsStock 入库
     * @return 结果
     */
    @Override
    public int updateMesWmsStock(MesWmsStock mesWmsStock) {
        return mesWmsStockMapper.updateMesWmsStock(mesWmsStock);
    }

    /**
     * 批量删除入库
     *
     * @param ids 需要删除的入库主键
     * @return 结果
     */
    @Override
    public int deleteMesWmsStockByIds(String ids) {
        return mesWmsStockMapper.deleteMesWmsStockByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除入库信息
     *
     * @param id 入库主键
     * @return 结果
     */
    @Override
    public int deleteMesWmsStockById(Long id) {
        return mesWmsStockMapper.deleteMesWmsStockById(id);
    }
}
