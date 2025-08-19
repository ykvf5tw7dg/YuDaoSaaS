package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.QRCodeUtil;
import com.ruoyi.mes.wms.domain.MesBatch;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockIn;
import com.ruoyi.mes.wms.domain.MesStockInMaterialBox;
import com.ruoyi.mes.wms.mapper.MesBatchMapper;
import com.ruoyi.mes.wms.mapper.MesStockInMapper;
import com.ruoyi.mes.wms.mapper.MesStockInMaterialBoxMapper;
import com.ruoyi.mes.wms.mapper.MesStockMapper;
import com.ruoyi.mes.wms.service.IMesStockInMaterialBoxService;
import com.ruoyi.mes.wms.vo.ReportStockInInspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * (MesStockInMaterialBox)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-08-21 21:37:45
 */
@Service
public class MesStockInMaterialBoxServiceImpl implements IMesStockInMaterialBoxService {
    @Autowired
    private MesStockInMaterialBoxMapper mesStockInMaterialBoxMapper;

    @Autowired
    private MesStockInMapper mesStockInMapper;

    @Autowired
    private MesStockMapper mesStockMapper;

    @Autowired
    private MesBatchMapper mesBatchMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockInMaterialBox selectById(Long id) {
        return mesStockInMaterialBoxMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockInMaterialBox 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockInMaterialBox> selectList(MesStockInMaterialBox mesStockInMaterialBox) {
        return mesStockInMaterialBoxMapper.selectList(mesStockInMaterialBox);
    }

    @Override
    public List<MesStockInMaterialBox> selectListInspect(MesStockInMaterialBox mesStockInMaterialBox) {
        return mesStockInMaterialBoxMapper.selectListInspect(mesStockInMaterialBox);
    }

    /**
     * 新增数据
     *
     * @param mesStockInMaterialBox 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockInMaterialBox mesStockInMaterialBox) {
        mesStockInMaterialBox.setCreateTime(DateUtils.getNowDate());
        if("0".equals(mesStockInMaterialBox.getNeedInspect())){
            //无需质检的默认质检合格
            mesStockInMaterialBox.setInspectResult("1");
        }
        return mesStockInMaterialBoxMapper.insert(mesStockInMaterialBox);
    }

    /**
     * 批量新增数据
     *
     * @param list 批量插入数据
     * @return 影响行数
     */
    @Override
    public int insertBatch(List<MesStockInMaterialBox> list) {
        int row = 0;
        for (int i = 0; i < list.size(); i++) {
            MesStockInMaterialBox box = list.get(i);
            if(box.getId()==null){
                box.setStatus("0");
                mesStockInMaterialBoxMapper.insert(box);
            }else if("0".equals(box.getStatus())){
                //只有状态为初始的才更新，已打标签、已收货、已上架的不处理
                mesStockInMaterialBoxMapper.update(box);
            }
            row++;
        }
        return row;
    }

    /**
     * 修改数据
     *
     * @param mesStockInMaterialBox 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockInMaterialBox mesStockInMaterialBox) {
        mesStockInMaterialBox.setUpdateTime(DateUtils.getNowDate());
/*
        if("1".equals(mesStockInMaterialBox.getNeedInspect())
                && mesStockInMaterialBox.getInspectResult() != null
                && !"".equals(mesStockInMaterialBox.getInspectResult())){

            mesStockInMaterialBox.setInspectStatus("1");//质检完成
        }

 */
        int row = mesStockInMaterialBoxMapper.update(mesStockInMaterialBox);
/*
        //需要质检，且质检结果不为空，创建库存（即使不通过也创建库存，后期可以走退货流程）
        if("1".equals(mesStockInMaterialBox.getNeedInspect())
                && mesStockInMaterialBox.getInspectResult() != null
                && !"".equals(mesStockInMaterialBox.getInspectResult())){

            //重新获取一下箱数据，防止页面数据不全
            MesStockInMaterialBox box = mesStockInMaterialBoxMapper.selectById(mesStockInMaterialBox.getId());
            MesStock mesStock = mesStockMapper.selectMesStockByBoxId(mesStockInMaterialBox.getId());
            if(mesStock==null){
                //创建待收货库存
                mesStock = addMesStock(box);
                //创建二维码
                try {
                    QRCodeUtil.encode(JSON.toJSONString(mesStock), RuoYiConfig.getUploadPath()+"/"+mesStock.getBoxNo()+".jpg");
                    //打印二维码，连接驱动

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }else{
                mesStock.setInspectResult(mesStockInMaterialBox.getInspectResult());
                mesStock.setInspectDate(mesStockInMaterialBox.getInspectDate());
                mesStock.setInspectRemark(mesStockInMaterialBox.getInspectRemark());
                mesStock.setStockFrozen(mesStockInMaterialBox.getInspectNum());//不合格数量冻结
                mesStockMapper.updateMesStock(mesStock);
            }
        }
 */
        return row;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockInMaterialBoxMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockInMaterialBoxMapper.deleteByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteByStockInMaterialIds(String ids) {
        return mesStockInMaterialBoxMapper.deleteByStockInMaterialIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteByStockInIds(String ids) {
        return mesStockInMaterialBoxMapper.deleteByStockInIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteByStockInId(Long id) {
        return mesStockInMaterialBoxMapper.deleteByStockInId(id);
    }

    @Override
    public MesStock addMesStock(MesStockInMaterialBox mesStockInMaterialBox) {
        MesStock mesStock = new MesStock();
        mesStock.setWhseId(mesStockInMaterialBox.getWhseId());
        mesStock.setWhseName(mesStockInMaterialBox.getWhseName());
        mesStock.setMaterialId(mesStockInMaterialBox.getMaterialId());
        mesStock.setMaterialName(mesStockInMaterialBox.getMaterialName());
        mesStock.setMaterialType(mesStockInMaterialBox.getMaterialType());
        mesStock.setMaterialTypeCode(mesStockInMaterialBox.getMaterialTypeCode());
        mesStock.setGroupName(mesStockInMaterialBox.getGroupName());
        mesStock.setGroupNameCode(mesStockInMaterialBox.getGroupNameCode());
        mesStock.setUnitName(mesStockInMaterialBox.getUnitName());
        mesStock.setStockStatus("0");//库存状态：0待收货
        mesStock.setStockCurrent(mesStockInMaterialBox.getBoxNum()); //库存数量
        mesStock.setPrice(mesStockInMaterialBox.getPrice()); //单价
        mesStock.setAmount(mesStockInMaterialBox.getAmount()); //金额
        mesStock.setBoxId(mesStockInMaterialBox.getId());
        mesStock.setBoxNo(mesStockInMaterialBox.getBoxNo());
        mesStock.setNeedInspect(mesStockInMaterialBox.getNeedInspect());
        mesStock.setInspectResult(mesStockInMaterialBox.getInspectResult());
        mesStock.setInspectDate(mesStockInMaterialBox.getInspectDate());
        mesStock.setInspectRemark(mesStockInMaterialBox.getInspectRemark());
        mesStock.setStockFrozen(mesStockInMaterialBox.getInspectNum()); //锁定金额


        MesStockIn mesStockIn = mesStockInMapper.selectMesStockInById(mesStockInMaterialBox.getStockInId());
        mesStock.setStockInId(mesStockIn.getId());
        mesStock.setStockInNo(mesStockIn.getStockInNo());
        mesStock.setSupplier(mesStockIn.getSupplier());
        mesStock.setSupplierCode(mesStockIn.getSupplierCode());

        MesBatch mesBatch = mesBatchMapper.selectMesBatchByStockInId(mesStockIn.getId());
        if(mesBatch!=null){
            mesStock.setBatchId(mesBatch.getId());
            mesStock.setBatchNo(mesBatch.getBatchNo());
        }

        mesStockMapper.insertMesStock(mesStock);
        return mesStock;
    }

    @Override
    public String importData(List<MesStockInMaterialBox> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public List<ReportStockInInspect> listReportStockInInspect(ReportStockInInspect reportStockInInspect) {
        return mesStockInMaterialBoxMapper.listReportStockInInspect(reportStockInInspect);
    }
}
