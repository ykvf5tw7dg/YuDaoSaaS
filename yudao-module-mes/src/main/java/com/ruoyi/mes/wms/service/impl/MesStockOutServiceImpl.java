package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockOut;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.mapper.MesStockOutMapper;
import com.ruoyi.mes.wms.mapper.MesStockOutMaterialMapper;
import com.ruoyi.mes.wms.service.IMesStockOutService;
import com.ruoyi.mes.wms.service.IMesStockService;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


@Service
public class MesStockOutServiceImpl implements IMesStockOutService 
{
    @Autowired
    private MesStockOutMapper mesStockOutMapper;

    @Autowired
    private MesStockOutMaterialMapper mesStockOutMaterialMapper;

    @Autowired
    private IMesStockService mesStockService;

    @Override
    public MesStockOut selectMesStockOutById(Long id)
    {
        return mesStockOutMapper.selectMesStockOutById(id);
    }

    @Override
    public List<MesStockOut> selectMesStockOutList(MesStockOut mesStockOut)
    {
        return mesStockOutMapper.selectMesStockOutList(mesStockOut);
    }

    @Override
    public int insertMesStockOut(MesStockOut mesStockOut)
    {
        mesStockOut.setCreateTime(DateUtils.getNowDate());

        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockOutMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockOut.setStockOutNo(no);

        int row = mesStockOutMapper.insertMesStockOut(mesStockOut);
        //处理物料明细
        List<MesStockOutMaterial> list = JSON.parseArray(mesStockOut.getMaterialList(),MesStockOutMaterial.class);
        if(list.size()>0){
            for(MesStockOutMaterial mesStockOutMaterial:list){
                mesStockOutMaterial.setStockOutId(mesStockOut.getId());
                mesStockOutMaterial.setStockOutNo(mesStockOut.getStockOutNo());
                mesStockOutMaterial.setWhseId(mesStockOut.getWarehouse().getId());
                if(mesStockOutMaterial.getParams().get("boxNum")==null) {
                    mesStockOutMaterial.setBoxNum(BigDecimal.ZERO);
                }else{
                    String sBoxNum=mesStockOutMaterial.getParams().get("boxNum").toString();
                    mesStockOutMaterial.setBoxNum(new BigDecimal(sBoxNum));
                }
                mesStockOutMaterialMapper.insertMesStockOutMaterial(mesStockOutMaterial);
                if(StringUtils.isNotNull(mesStockOutMaterial.getNum())) {
                    MesStock mesStock = mesStockService.selectMesStockByBoxId(mesStockOutMaterial.getBoxId());
                    if (StringUtils.isNotNull(mesStock)) {
                        mesStock.setStockCurrent(mesStock.getStockCurrent().subtract(mesStockOutMaterial.getNum()));
                        mesStockService.updateMesStock(mesStock);
                    }
                }
            }
        }
        return row;
    }
    @Autowired
    IMesWarehouseService iMesWarehouseService;
    @Override
    public int insertMesStockOut4Plan(String salesId,Long materialId,BigDecimal stockNum)
    {
        MesStockOut mesStockOut=new MesStockOut();
        mesStockOut.setCreateTime(DateUtils.getNowDate());

        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockOutMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockOut.setStockOutNo(no);
        mesStockOut.setItem1(salesId);
        mesStockOut.setStockOutType("20");
        mesStockOut.setStockOutStatus("0");
        mesStockOut.setWarehouse(iMesWarehouseService.selectMesWarehouseById(19L));
        mesStockOut.setCreateBy(ShiroUtils.getSysUser().getLoginName());
        if(mesStockOutMapper.insertMesStockOut(mesStockOut)>0){
            MesStock mesStock=new MesStock();
            mesStock.setMaterialId(materialId);

            //处理物料明细
            List<MesStock> list = mesStockService.selectMesStockList(mesStock);
            if(list.size()>0){
                mesStock=list.get(0);
                MesStockOutMaterial mesStockOutMaterial=new MesStockOutMaterial();
                mesStockOutMaterial.setStockOutId(mesStockOut.getId());
                mesStockOutMaterial.setStockOutNo(mesStockOut.getStockOutNo());

                mesStockOutMaterial.setBoxId(mesStock.getBoxId());
                mesStockOutMaterial.setBoxNo(Long.valueOf(mesStock.getBoxNo()));
                mesStockOutMaterial.setMaterialId(mesStock.getMaterialId());
                mesStockOutMaterial.setMaterialName(mesStock.getMaterialName());
                mesStockOutMaterial.setMaterialType(mesStock.getMaterialType());
                mesStockOutMaterial.setMaterialTypeCode(mesStock.getMaterialTypeCode());
                mesStockOutMaterial.setGroupName(mesStock.getGroupName());
                mesStockOutMaterial.setGroupNameCode(mesStock.getGroupNameCode());
                mesStockOutMaterial.setUnitName(mesStock.getUnitName());
                mesStockOutMaterial.setWhseId(19L);
                mesStockOutMaterial.setBoxNum(mesStock.getStockCurrent());
                mesStockOutMaterial.setNum(stockNum);
                mesStockOutMaterialMapper.insertMesStockOutMaterial(mesStockOutMaterial);
            }else{
                //创建库存

            }
        }
        return 1;
    }

    @Override
    public int updateMesStockOut(MesStockOut mesStockOut)
    {
        mesStockOut.setUpdateTime(DateUtils.getNowDate());
        int row =  mesStockOutMapper.updateMesStockOut(mesStockOut);
        //处理物料明细
        List<MesStockOutMaterial> list = JSON.parseArray(mesStockOut.getMaterialList(),MesStockOutMaterial.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockOutMaterial mesStockOutMaterial = list.get(i);
                mesStockOutMaterial.setWhseId(mesStockOut.getWarehouse().getId());
                mesStockOutMaterial.setStockOutNo(mesStockOut.getStockOutNo());
                if(mesStockOutMaterial.getId()!=null){
                    //更新
                    mesStockOutMaterialMapper.updateMesStockOutMaterial(mesStockOutMaterial);
                }else{
                    //新增
                    mesStockOutMaterial.setStockOutId(mesStockOut.getId());
                    mesStockOutMaterialMapper.insertMesStockOutMaterial(mesStockOutMaterial);
                }
//                if("1".equals(mesStockOut.getStockOutStatus())){
//                    //更新库存
//                    mesStockOutMaterialService.updateMesStock(mesStockOutMaterial);
//                }

            }
        }
        return row;
    }
    @Override
    public int updateMesStockOut4Sales(MesStockOut mesStockOut)
    {
        mesStockOut.setUpdateTime(DateUtils.getNowDate());
        int row =  mesStockOutMapper.updateMesStockOut(mesStockOut);
        if(row>0) {
            //处理物料明细
            List<MesStockOutMaterial> list = JSON.parseArray(mesStockOut.getMaterialList(), MesStockOutMaterial.class);
            if (list.size() > 0) {
                for(MesStockOutMaterial mesStockOutMaterial:list){
                    if(StringUtils.isNotNull(mesStockOutMaterial.getNum())) {
                        MesStock mesStock = mesStockService.selectMesStockByBoxId(mesStockOutMaterial.getBoxId());
                        if (StringUtils.isNotNull(mesStock)) {
                            mesStock.setStockCurrent(mesStock.getStockCurrent().subtract(mesStockOutMaterial.getNum()));
                            mesStockService.updateMesStock(mesStock);
                        }
                    }
                }
            }
        }
        return row;
    }

    @Override
    public int deleteMesStockOutByIds(String ids)
    {
        int row = mesStockOutMapper.deleteMesStockOutByIds(Convert.toStrArray(ids));
        mesStockOutMaterialMapper.deleteMesStockOutMaterialByStockOutIds(Convert.toStrArray(ids));
        return row;
    }

    @Override
    public int deleteMesStockOutById(Long id)
    {
        int row = mesStockOutMapper.deleteMesStockOutById(id);
        mesStockOutMaterialMapper.deleteMesStockOutMaterialByStockOutId(id);
        return row;
    }

    @Override
    public String getMaxNo(String datetime) {
        return mesStockOutMapper.getMaxNo(datetime);
    }

    @Override
    public String importData(List<MesStockOut> userList, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    /**
     * 将数值拼接成对应的位数
     * @param prefix  前缀："LSH"+yyyyMMdd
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
}
