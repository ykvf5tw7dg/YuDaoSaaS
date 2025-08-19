package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.mapper.MesStockFinishMapper;
import com.ruoyi.mes.wms.mapper.MesStockInMapper;
import com.ruoyi.mes.wms.mapper.MesStockInMaterialMapper;
import com.ruoyi.mes.wms.mapper.MesStockOutMaterialMapper;
import com.ruoyi.mes.wms.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 出库交接(MesStockFinish)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-10-16 00:29:08
 */
@Service
public class MesStockFinishServiceImpl implements IMesStockFinishService {
    @Autowired
    private MesStockFinishMapper mesStockFinishMapper;

    @Autowired
    private IMesStockOutService mesStockOutService;

    @Autowired
    MesStockOutMaterialMapper mesStockOutMaterialMapper;

    @Autowired
    private IMesStockPickingService mesStockPickingService;

    @Autowired
    private IMesStockPickingMaterialPickingService mesStockPickingMaterialPickingService;

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private MesStockInMapper mesStockInMapper;

    @Autowired
    private MesStockInMaterialMapper mesStockInMaterialMapper;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockFinish selectById(Long id) {
        return mesStockFinishMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockFinish 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockFinish> selectList(MesStockFinish mesStockFinish) {
        return mesStockFinishMapper.selectList(mesStockFinish);
    }

    /**
     * 新增数据
     *
     * @param mesStockFinish 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockFinish mesStockFinish) {
        mesStockFinish.setCreateTime(DateUtils.getNowDate());
        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockFinishMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockFinish.setStockFinishNo(no);
        //获取出库单
        MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(mesStockFinish.getStockOutId().longValue());
        //获取拣货单
        MesStockPicking mesStockPicking = mesStockPickingService.selectByStockOutId(mesStockFinish.getStockOutId().longValue());
        //获取拣货明细
        MesStockPickingMaterialPicking query = new MesStockPickingMaterialPicking();
        query.setStockPickingId(mesStockPicking.getId());
        List<MesStockPickingMaterialPicking> list = mesStockPickingMaterialPickingService.selectList(query);
        if(list.size()>0){
            for (int i = 0; i < list.size(); i++) {
                MesStockPickingMaterialPicking picking = list.get(i);
                if(picking.getStockId()!=null){
                    MesStock mesStock = mesStockService.selectMesStockById(picking.getStockId());
                    mesStock.setStockCurrent(mesStock.getStockCurrent().subtract(picking.getPickNum()));
                    mesStock.setStockPicking(mesStock.getStockPicking().subtract(picking.getPickNum()));
                    mesStockService.updateMesStock(mesStock);
                }
            }
        }
        mesStockOut.setStockOutStatus("4"); //最终状态：已完成
        mesStockOutService.updateMesStockOut(mesStockOut);

        //是否调拨出库
        if(mesStockOut.getStockMoveId()!=null){
            //创建入库单
            addStockIn(mesStockOut);
        }
        return mesStockFinishMapper.insert(mesStockFinish);
    }

    //创建调拨入库
    public void addStockIn(MesStockOut mesStockOut){
        MesStockIn mesStockIn = new MesStockIn();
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
        mesStockIn.setStockInStatus("0");
        mesStockIn.setStockInType("40");//类型40调拨入库
        mesStockIn.setReceiveDate(DateUtils.getNowDate());
        mesStockIn.setCreateBy(mesStockOut.getReceiver());
        mesStockIn.setStockMoveId(mesStockOut.getStockMoveId());
        mesStockInMapper.insertMesStockIn(mesStockIn);
        //物料清单
        MesStockOutMaterial query = new MesStockOutMaterial();
        query.setStockOutId(mesStockOut.getId());
        List<MesStockOutMaterial> list = mesStockOutMaterialMapper.selectMesStockOutMaterialList(query);
        for (int i = 0; i < list.size(); i++) {
            MesStockOutMaterial material = list.get(i);
            MesStockInMaterial inMaterial = new MesStockInMaterial();
            inMaterial.setStockInId(mesStockIn.getId());
            inMaterial.setMaterialName(material.getMaterialName());
            inMaterial.setMaterialId(material.getMaterialId());
            inMaterial.setMaterialType(material.getMaterialType());
            inMaterial.setMaterialTypeCode(material.getMaterialTypeCode());
            inMaterial.setGroupName(material.getGroupName());
            inMaterial.setGroupNameCode(material.getGroupNameCode());
            inMaterial.setUnitName(material.getUnitName());
            inMaterial.setNum(material.getNum());
            mesStockInMaterialMapper.insertMesStockInMaterial(inMaterial);
        }
    }
    /**
     * 修改数据
     *
     * @param mesStockFinish 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockFinish mesStockFinish) {
        mesStockFinish.setUpdateTime(DateUtils.getNowDate());
        return mesStockFinishMapper.update(mesStockFinish);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockFinishMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockFinishMapper.deleteByIds(Convert.toStrArray(ids));
    }

    @Override
    public String getMaxNo(String datetime) {
        return mesStockFinishMapper.getMaxNo(datetime);
    }

    @Override
    public String importData(List<MesStockFinish> list, Boolean isUpdateSupport, String operName)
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
