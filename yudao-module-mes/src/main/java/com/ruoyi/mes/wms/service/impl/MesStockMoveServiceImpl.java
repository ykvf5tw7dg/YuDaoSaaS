package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.mapper.MesStockMoveMapper;
import com.ruoyi.mes.wms.mapper.MesStockMoveMaterialMapper;
import com.ruoyi.mes.wms.mapper.MesStockOutMapper;
import com.ruoyi.mes.wms.mapper.MesStockOutMaterialMapper;
import com.ruoyi.mes.wms.service.IMesStockMoveService;
import com.ruoyi.mes.wms.service.IMesStockOutMaterialService;
import com.ruoyi.mes.wms.service.IMesStockOutService;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 设备台账表(MesStockMove)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:19
 */
@Service
public class MesStockMoveServiceImpl implements IMesStockMoveService {
    @Autowired
    private MesStockMoveMapper mesStockMoveMapper;

    @Autowired
    private MesStockMoveMaterialMapper mesStockMoveMaterialMapper;

    @Autowired
    private MesStockOutMapper mesStockOutMapper;

    @Autowired
    private MesStockOutMaterialMapper mesStockOutMaterialMapper;

    @Autowired
    private IMesWarehouseService mesWarehouseService;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockMove selectById(Long id) {
        return mesStockMoveMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockMove 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockMove> selectList(MesStockMove mesStockMove) {
        return mesStockMoveMapper.selectList(mesStockMove);
    }

    /**
     * 新增数据
     *
     * @param mesStockMove 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockMove mesStockMove) {
        mesStockMove.setCreateTime(DateUtils.getNowDate());

        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockMoveMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);
        mesStockMove.setStockMoveNo(no);

        int row = mesStockMoveMapper.insert(mesStockMove);
        List<MesStockMoveMaterial> list = JSON.parseArray(mesStockMove.getMaterialList(),MesStockMoveMaterial.class);
        if(list.size()>0){
            for (int i = 0; i < list.size(); i++) {
                MesStockMoveMaterial material = list.get(i);
                material.setStockMoveId(mesStockMove.getId());
                mesStockMoveMaterialMapper.insert(material);
            }
        }

        return row;
    }

    /**
     * 修改数据
     *
     * @param mesStockMove 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockMove mesStockMove) {
        mesStockMove.setUpdateTime(DateUtils.getNowDate());
        int row = mesStockMoveMapper.update(mesStockMove);
        List<MesStockMoveMaterial> list = JSON.parseArray(mesStockMove.getMaterialList(),MesStockMoveMaterial.class);
        if(list.size()>0){
            for (int i = 0; i < list.size(); i++) {
                MesStockMoveMaterial material = list.get(i);
                if(material.getId()==null){
                    material.setStockMoveId(mesStockMove.getId());
                    mesStockMoveMaterialMapper.insert(material);
                }else{
                    mesStockMoveMaterialMapper.update(material);
                }

            }
        }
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
        return mesStockMoveMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockMoveMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockMove> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public int activeThis(String ids) {
        if("".equals(ids)){
            return 0;
        }
        String[] idArr = ids.split(",");

        for (int i = 0; i < idArr.length; i++) {
            MesStockMove stockMove = mesStockMoveMapper.selectById(Long.valueOf(idArr[i]));
            stockMove.setStockMoveStatus("1"); //状态1已激活
            mesStockMoveMapper.update(stockMove);
            addStockOut(stockMove); //创建出库单
        }
        return idArr.length;
    }

    /**
     * 创建出库单
     * @param stockMove
     */
    public void addStockOut(MesStockMove stockMove){
        MesStockOut stockOut = new MesStockOut();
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
        stockOut.setStockOutNo(no);
        stockOut.setStockOutStatus("0");
        stockOut.setStockOutType("30"); //类型：30调拨出库
        stockOut.setStockMoveId(stockMove.getId()); //关联调拨单
        stockOut.setCreateTime(DateUtils.getNowDate());
        stockOut.setCreateBy(ShiroUtils.getSysUser().getUserName());
        //获取调出库房
        MesWarehouse warehouse = mesWarehouseService.selectMesWarehouseById(stockMove.getOutWhseId());
        stockOut.setWarehouse(warehouse);
        //获取调入库房
        MesWarehouse inWarehouse = mesWarehouseService.selectMesWarehouseById(stockMove.getInWhseId());
        stockOut.setReceiver(inWarehouse.getManager()); //收货人为调入库房管理员
        stockOut.setReceiverPhone(inWarehouse.getPhone()); //收货人电话
        stockOut.setDestination(inWarehouse.getWhseName()); //目的地为调入库房
        //保存
        mesStockOutMapper.insertMesStockOut(stockOut);
        //物料清单
        MesStockMoveMaterial query = new MesStockMoveMaterial();
        query.setStockMoveId(stockMove.getId());
        List<MesStockMoveMaterial> list = mesStockMoveMaterialMapper.selectList(query);
        for (int i = 0; i < list.size(); i++) {
            MesStockMoveMaterial material = list.get(i);
            MesStockOutMaterial outMaterial = new MesStockOutMaterial();
            outMaterial.setStockOutId(stockOut.getId());
            outMaterial.setMaterialName(material.getMaterialName());
            outMaterial.setMaterialId(material.getMaterialId());
            outMaterial.setMaterialType(material.getMaterialType());
            outMaterial.setMaterialTypeCode(material.getMaterialTypeCode());
            outMaterial.setGroupName(material.getGroupName());
            outMaterial.setGroupNameCode(material.getGroupNameCode());
            outMaterial.setUnitName(material.getUnitName());
            outMaterial.setNum(material.getNum());
            outMaterial.setWhseId(stockMove.getOutWhseId());
            mesStockOutMaterialMapper.insertMesStockOutMaterial(outMaterial);
        }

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
