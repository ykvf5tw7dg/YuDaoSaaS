package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.Arith;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.service.IMaterialService;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.mapper.MesStockInMapper;
import com.ruoyi.mes.wms.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MesStockInServiceImpl implements IMesStockInService 
{
    @Autowired
    private MesStockInMapper mesStockInMapper;

    @Autowired
    private IMesStockInMaterialService mesStockInMaterialService;

    @Autowired
    private IMesStockInMaterialBoxService mesStockInMaterialBoxService;

    @Autowired
    private IMesBatchService mesBatchService;

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private IMesStockInInspectService mesStockInInspectService;

    @Override
    public MesStockIn selectMesStockInById(Long id)
    {
        return mesStockInMapper.selectMesStockInById(id);
    }

    @Override
    public List<MesStockIn> selectMesStockInList(MesStockIn mesStockIn)
    {
        return mesStockInMapper.selectMesStockInList(mesStockIn);
    }

    @Override
    public int insertMesStockIn(MesStockIn mesStockIn)
    {
        mesStockIn.setCreateTime(DateUtils.getNowDate());
        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockInMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockIn.setStockInNo(no);
        int row = mesStockInMapper.insertMesStockIn(mesStockIn);
        //处理物料明细
        List<MesStockInMaterial> list = JSON.parseArray(mesStockIn.getMaterialList(),MesStockInMaterial.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockInMaterial mesStockInMaterial = list.get(i);
                mesStockInMaterial.setStockInId(mesStockIn.getId());
                mesStockInMaterial.setWhseId(mesStockIn.getWhseId());
                mesStockInMaterial.setWhseName(mesStockIn.getWhseName());
                mesStockInMaterialService.insertMesStockInMaterial(mesStockInMaterial);
                //不合格品判断
                addOrUpdateInspect(mesStockIn,mesStockInMaterial);
            }
        }
        //创建批次信息
        MesBatch mesBatch = new MesBatch();
        mesBatch.setStockInId(mesStockIn.getId());
        //直接将入库单编号作为批次号？
        mesBatch.setBatchNo(no);
        mesBatch.setSupplier(mesStockIn.getSupplier());
        mesBatch.setReceiveDate(mesStockIn.getReceiveDate());
        mesBatchService.insertMesBatch(mesBatch);
        return row;
    }

    @Override
    public int updateMesStockIn(MesStockIn mesStockIn)
    {
        mesStockIn.setUpdateTime(DateUtils.getNowDate());
        int row =  mesStockInMapper.updateMesStockIn(mesStockIn);
        //处理物料明细
        List<MesStockInMaterial> list = JSON.parseArray(mesStockIn.getMaterialList(),MesStockInMaterial.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockInMaterial mesStockInMaterial = list.get(i);
                mesStockInMaterial.setWhseId(mesStockIn.getWhseId());
                mesStockInMaterial.setWhseName(mesStockIn.getWhseName());
                if(mesStockInMaterial.getId()!=null){
                    //更新
                    mesStockInMaterialService.updateMesStockInMaterial(mesStockInMaterial);
                    //更新箱数据,单价，是否质检
                    MesStockInMaterialBox query = new MesStockInMaterialBox();
                    query.setStockInMaterialId(mesStockInMaterial.getId());
                    List<MesStockInMaterialBox> boxList = mesStockInMaterialBoxService.selectList(query);
                    for (int j = 0; j < boxList.size(); j++) {
                        MesStockInMaterialBox box = boxList.get(j);
                        box.setPrice(mesStockInMaterial.getPrice());
                        box.setNeedInspect(mesStockInMaterial.getNeedInspect());
                        mesStockInMaterialBoxService.update(box);
                    }
                    //不合格品判断
                    addOrUpdateInspect(mesStockIn,mesStockInMaterial);
                }else{
                    if(mesStockInMaterial.getMaterialName()!=null) {
                        //新增
                        mesStockInMaterial.setStockInId(mesStockIn.getId());
                        mesStockInMaterialService.insertMesStockInMaterial(mesStockInMaterial);
                        //不合格品判断
                        addOrUpdateInspect(mesStockIn, mesStockInMaterial);
                    }
                }
            }
        }
        //处理删除的数据
        if(!"".equals(mesStockIn.getDelIds())){
            //删除未上架的库存
            String[] ids = Convert.toStrArray(mesStockIn.getDelIds());
            for (int i = 0; i < ids.length; i++) {
                MesStockInMaterialBox query = new MesStockInMaterialBox();
                query.setStockInMaterialId(Long.valueOf(ids[i]));
                //获取装箱清单
                List<MesStockInMaterialBox> boxList= mesStockInMaterialBoxService.selectList(query);
                for (int j = 0; j < boxList.size(); j++) {
                    MesStockInMaterialBox box = boxList.get(j);
                    //根据箱id删除库存
                    mesStockService.deleteMesStockByBoxId(box.getId());
                }
            }

            //删除入库明细
            mesStockInMaterialService.deleteMesStockInMaterialByIds(mesStockIn.getDelIds());
            //删除装箱明细
            mesStockInMaterialBoxService.deleteByStockInMaterialIds(mesStockIn.getDelIds());
            //删除不合格品
            mesStockInInspectService.deleteByStockInMaterialIds(mesStockIn.getDelIds());
        }

        //更新批次信息
        MesBatch mesBatch = mesBatchService.selectMesBatchByStockInId(mesStockIn.getId());
        if(mesBatch != null){
            mesBatch.setSupplier(mesStockIn.getSupplier());
            mesBatch.setReceiveDate(mesStockIn.getReceiveDate());
            mesBatchService.updateMesBatch(mesBatch);
        }else{
            mesBatch = new MesBatch();
            mesBatch.setStockInId(mesStockIn.getId());
            mesBatch.setBatchNo(mesStockIn.getStockInNo());
            mesBatch.setSupplier(mesStockIn.getSupplier());
            mesBatch.setReceiveDate(mesStockIn.getReceiveDate());
            mesBatchService.insertMesBatch(mesBatch);
        }

        return row;
    }
    @Autowired
    IMesOrderService iMesOrderService;

    @Autowired
    ISalesService iSalesService;
    //通过生产订单，更新库存量及当前入库单状态
    @Override
    public int updateMesStockIn4Order(MesStock mesStock) {
        mesStock.setUpdateTime(DateUtils.getNowDate());
        MesStockIn mesStockIn=new MesStockIn();
        mesStockIn.setId(mesStock.getId());
        mesStockIn.setStockInStatus("3");
        mesStockIn.setSupplier("内部供应");
        int row = mesStockInMapper.updateMesStockIn(mesStockIn);
        if(row>0){
            //字段StockMoveId暂时不用，用来存储物料编码
            Long materialId=mesStock.getMaterialId();
            MesStock mesStock1 = mesStockService.selectMesStockByMaterialId(materialId);
           if (StringUtils.isNotNull(mesStock1)) {
                mesStock1.setStockCurrent(mesStock1.getStockCurrent().add(mesStock.getStockCurrent()));
                mesStock1.setStockStatus(mesStock.getStockStatus());
                mesStockService.updateMesStock(mesStock1);
           }else{
               // 生成随机数
               int randomNumber = new Random().nextInt();
               // 对随机数取余运算，范围为1000
               int threeDigitNumber = Math.abs(randomNumber % 1000);
               String boxNo = (System.currentTimeMillis()+threeDigitNumber)+"";
               mesStock.setBoxNo(boxNo);
               mesStockService.insertMesStock(mesStock);
           }

            MesOrder mesOrder=new MesOrder();
            mesOrder.setOrderCode(mesStock.getParams().get("orderCode").toString());
            mesOrder.setStatus("50");
            iMesOrderService.updateMesOrder(mesOrder);


            //关联出库单后销售订单状态改为已完成
            MesOrder mo = iMesOrderService.selectMesOrderByOne(mesOrder);
            if (StringUtils.isNotNull(mo)){
                Sales sales = new Sales();
                sales.setSalesCode(mo.getSalesCodes());
                sales.setStatus("3");
                iSalesService.updateSales(sales);
            }

        }
        return row;
    }
    //不合格品判断
    public void addOrUpdateInspect(MesStockIn mesStockIn,MesStockInMaterial mesStockInMaterial){

        MesStockInInspect mesStockInInspect = mesStockInInspectService.selectByStockInMaterialId(mesStockInMaterial.getId());
        //有不合格品数量
        if(mesStockInMaterial.getInspectNum()!=null && mesStockInMaterial.getInspectNum().compareTo(BigDecimal.ZERO)>0){
            if(mesStockInInspect == null){
                mesStockInInspect = new MesStockInInspect();
                mesStockInInspect.setStockInId(mesStockIn.getId());
                mesStockInInspect.setStockInNo(mesStockIn.getStockInNo());
                mesStockInInspect.setStockInMaterialId(mesStockInMaterial.getId());
                mesStockInInspect.setMaterialId(mesStockInMaterial.getMaterialId());
                mesStockInInspect.setMaterialName(mesStockInMaterial.getMaterialName());
                mesStockInInspect.setGroupNameCode(mesStockInMaterial.getGroupNameCode());
                mesStockInInspect.setGroupName(mesStockInMaterial.getGroupName());
                mesStockInInspect.setMaterialTypeCode(mesStockInMaterial.getMaterialTypeCode());
                mesStockInInspect.setMaterialType(mesStockInMaterial.getMaterialType());
                mesStockInInspect.setModel(mesStockInMaterial.getModel());
                mesStockInInspect.setUnitName(mesStockInMaterial.getUnitName());
                mesStockInInspect.setInspectNum(mesStockInMaterial.getInspectNum());
                mesStockInInspectService.insert(mesStockInInspect);
            }else{
                mesStockInInspect.setInspectNum(mesStockInMaterial.getInspectNum());
                mesStockInInspectService.update(mesStockInInspect);
            }
        }else{
            //不合格品数量为空
            if(mesStockInInspect != null){
                mesStockInInspectService.deleteById(mesStockInInspect.getId());
            }
        }
    }
    @Override
    public int deleteMesStockInByIds(String ids)
    {
        int row = mesStockInMapper.deleteMesStockInByIds(Convert.toStrArray(ids));
        mesStockInMaterialService.deleteMesStockInMaterialByStockInIds(ids);
        mesStockInMaterialBoxService.deleteByStockInIds(ids);
        mesStockService.deleteMesStockByStockInIds(ids);
        mesStockInInspectService.deleteByStockInIds(ids);
        return row;
    }

    @Override
    public int deleteMesStockInById(Long id)
    {
        int row = mesStockInMapper.deleteMesStockInById(id);
        mesStockInMaterialService.deleteMesStockInMaterialByStockInId(id);
        mesStockInMaterialBoxService.deleteByStockInId(id);
        mesStockService.deleteMesStockByStockInId(id);
        mesStockInInspectService.deleteByStockInId(id);
        return row;
    }

    @Override
    public String getMaxNo(String datetime) {
        return mesStockInMapper.getMaxNo(datetime);
    }

    @Override
    public String importData(List<MesStockIn> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public int initBoxList(Long id) {
        MesStockIn mesStockIn = mesStockInMapper.selectMesStockInById(id);
        MesStockInMaterial mesStockInMaterial = new MesStockInMaterial();
        mesStockInMaterial.setStockInId(id);
        //根据入库单id查询入库明细
        List<MesStockInMaterial> list = mesStockInMaterialService.selectMesStockInMaterialList(mesStockInMaterial);
        for (int i = 0; i < list.size(); i++) {
            MesStockInMaterial material = list.get(i);
            BigDecimal num = material.getNum();
            BigDecimal boxNum = material.getBoxNum()!=null ? material.getBoxNum() : BigDecimal.ZERO;
            //减法，计算剩余未装箱数量
            BigDecimal suNum = num.subtract(boxNum);
            if(suNum.compareTo(BigDecimal.ZERO)>0){
                //创建一条默认箱明细
                MesStockInMaterialBox box = new MesStockInMaterialBox();
                box.setStockInMaterialId(material.getId());
                box.setStockInId(mesStockIn.getId());
                box.setStockInNo(mesStockIn.getStockInNo());
                box.setWhseId(mesStockIn.getWhseId());
                box.setWhseName(mesStockIn.getWhseName());
                box.setMaterialId(material.getMaterialId());
                box.setMaterialName(material.getMaterialName());
                box.setMaterialType(material.getMaterialType());
                box.setMaterialTypeCode(material.getMaterialTypeCode());
                box.setGroupName(material.getGroupName());
                box.setGroupNameCode(material.getGroupNameCode());
                box.setUnitName(material.getUnitName());
                box.setStatus("0");
                box.setBoxNum(suNum);
                box.setPrice(material.getPrice());
                if(material.getPrice()!=null && !"".equals(material.getPrice())){
                    box.setAmount(suNum.multiply(material.getPrice()));
                }
                box.setNeedInspect(material.getNeedInspect());
                box.setInspectStatus("0");
                mesStockInMaterialBoxService.insert(box);

                material.setBoxNum(num);
                mesStockInMaterialService.updateMesStockInMaterial(material);
            }
        }
        return list.size();
    }

    @Override
    public int updateStockInStatus(Long id) {
        MesStockIn mesStockIn = mesStockInMapper.selectMesStockInById(id);
        MesStockInMaterialBox box = new MesStockInMaterialBox();
        box.setStockInId(mesStockIn.getId());
        //状态为初始
        box.setStatus("0");
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectList(box);
        //状态为已打标签
        box.setStatus("1");
        List<MesStockInMaterialBox> list1 = mesStockInMaterialBoxService.selectList(box);
        //状态为已收货
        box.setStatus("2");
        List<MesStockInMaterialBox> list2 = mesStockInMaterialBoxService.selectList(box);
        //状态为已上架
        box.setStatus("3");
        List<MesStockInMaterialBox> list3 = mesStockInMaterialBoxService.selectList(box);

        if(list1.size()>0){
            mesStockIn.setStockInStatus("1");
        }
        if(list2.size()>0){
            mesStockIn.setStockInStatus("2");
        }
        if(list3.size()>0){
            mesStockIn.setStockInStatus("3");
        }
        if(list1.size()==0 && list2.size()==0 && list3.size()==0){
            mesStockIn.setStockInStatus("0");
        }
        return mesStockInMapper.updateMesStockIn(mesStockIn);
    }

    /**
     * 将数值拼接成对应的位数
     * @param prefix  前缀：yyyyMMdd
     * @param nowNum  当前要生成的数字
     * @return 拼接好的流水号
     */
    public static String getCodeOfSix(String prefix,int nowNum ) {
        //需要返回的code
        StringBuilder codeSb = new StringBuilder();
        //需要拼接的数字
        StringBuilder numSb = new StringBuilder();
        //封装的数字对象，里面 value 加了 volatile关键字，保证了线程安全
        AtomicInteger count = new AtomicInteger(nowNum);

        //将数值补足为3位字符串
        if (count.get() < 10) {
            numSb.append("00").append(count.get());
        } else if(count.get() < 100){
            numSb.append("0").append(count.get());
        }else if (count.get() >= 100) {
            numSb.append(count.get());
        }

        //先拼接前缀
        codeSb.append(prefix);
        //再拼接数字
        codeSb.append(numSb);
        return codeSb.toString();
    }
    @Autowired
    IMaterialService iMaterialService;
    @Override
    public int insertMesStockIn4Order(String orderId, Long materialId, BigDecimal stockNum){
        MesStockIn mesStockIn=new MesStockIn();
        mesStockIn.setCreateTime(DateUtils.getNowDate());
        mesStockIn.setItem1(orderId);
        mesStockIn.setReceiveDate(DateUtils.getNowDate());
        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockInMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockIn.setStockInNo(no);
        mesStockIn.setCreateBy(ShiroUtils.getSysUser().getUserName());
        Material material=iMaterialService.selectMaterialById(materialId);

        if(material==null) {
            //成品库
            mesStockIn.setWhseId(19L);
            mesStockIn.setWhseName("成品库");
        }else{
            if("成品".equals(material.getGroupName())){
                mesStockIn.setWhseId(19L);
                mesStockIn.setWhseName("成品库");
            }else{
                mesStockIn.setWhseId(18L);
                mesStockIn.setWhseName("半成品库");
            }
        }
        mesStockIn.setStockInType("30");
        mesStockIn.setSupplier("内部供应");
        int row = mesStockInMapper.insertMesStockIn(mesStockIn);
        if(row>0) {
            if(material!=null){
                MesStockInMaterial mesStockInMaterial = new MesStockInMaterial();
                mesStockInMaterial.setStockInId(mesStockIn.getId());
                mesStockInMaterial.setWhseId(mesStockIn.getWhseId());
                mesStockInMaterial.setWhseName(mesStockIn.getWhseName());

                mesStockInMaterial.setMaterialType(material.getMaterialType());
                mesStockInMaterial.setMaterialTypeCode(material.getMaterialTypeCode());
                mesStockInMaterial.setMaterialName(material.getMaterialName());
                mesStockInMaterial.setMaterialId(Long.valueOf(material.getId()));
                mesStockInMaterial.setGroupName(material.getGroupName());
                mesStockInMaterial.setGroupNameCode(material.getGroupNameCode());
                mesStockInMaterial.setModel(material.getModel());
                mesStockInMaterial.setUnitName(material.getUnitName());

                mesStockInMaterial.setNeedInspect("0");
                mesStockInMaterial.setInspectNum(BigDecimal.ZERO);
                if(StringUtils.isNotNull(material.getPrice())){
                    mesStockInMaterial.setPrice(material.getPrice());
                    mesStockInMaterial.setAmount(stockNum.multiply(material.getPrice()));
                }else {
                    mesStockInMaterial.setPrice(BigDecimal.ZERO);
                    mesStockInMaterial.setAmount(BigDecimal.ZERO);
                }
                mesStockInMaterial.setNum(stockNum);
                mesStockInMaterial.setBoxNum(stockNum);

                mesStockInMaterialService.insertMesStockInMaterial(mesStockInMaterial);
            }
        }
        return row;
    }

}
