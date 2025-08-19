package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.mapper.MesStockPickingMaterialMapper;
import com.ruoyi.mes.wms.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * (MesStockPickingMaterial)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:12
 */
@Service
public class MesStockPickingMaterialServiceImpl implements IMesStockPickingMaterialService {
    @Autowired
    private MesStockPickingMaterialMapper mesStockPickingMaterialMapper;

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private IMesStockPickingMaterialPickingService mesStockPickingMaterialPickingService;

    @Autowired
    private IMesStockPickingService mesStockPickingService;

    @Autowired
    private IMesStockOutService mesStockOutService;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockPickingMaterial selectById(Long id) {
        return mesStockPickingMaterialMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockPickingMaterial 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockPickingMaterial> selectList(MesStockPickingMaterial mesStockPickingMaterial) {
        return mesStockPickingMaterialMapper.selectList(mesStockPickingMaterial);
    }

    /**
     * 新增数据
     *
     * @param mesStockPickingMaterial 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockPickingMaterial mesStockPickingMaterial) {
        mesStockPickingMaterial.setCreateTime(DateUtils.getNowDate());
        return mesStockPickingMaterialMapper.insert(mesStockPickingMaterial);
    }

    /**
     * 修改数据
     *
     * @param mesStockPickingMaterial 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockPickingMaterial mesStockPickingMaterial) {
        mesStockPickingMaterial.setUpdateTime(DateUtils.getNowDate());
        int row = 0;
        if(mesStockPickingMaterial.getMaterialPickingList()!=null &&
                !"".equals(mesStockPickingMaterial.getMaterialPickingList())){

            //实际拣货动作
            List<MesStockPickingMaterialPicking> list = JSON.parseArray(mesStockPickingMaterial.getMaterialPickingList(),MesStockPickingMaterialPicking.class);
            BigDecimal pickNum = BigDecimal.ZERO;

            for (int i = 0; i < list.size(); i++) {
                MesStockPickingMaterialPicking picking = list.get(i);
                picking.setStatus("1");

                MesStock stock = mesStockService.selectMesStockById(picking.getStockId());
                if(picking.getId()==null){
                    //更新库存表中的拣货数量
                    stock.setStockPicking(stock.getStockPicking().add(picking.getPickNum()));
                    mesStockService.updateMesStock(stock);

                    mesStockPickingMaterialPickingService.insert(picking);
                }else{
                    //更新库存表中的拣货数量,先还原再更新
                    MesStockPickingMaterialPicking oldPicking = mesStockPickingMaterialPickingService.selectById(picking.getId());
                    stock.setStockPicking(stock.getStockPicking().subtract(oldPicking.getPickNum()).add(picking.getPickNum()));
                    mesStockService.updateMesStock(stock);

                    mesStockPickingMaterialPickingService.update(picking);
                }
                pickNum=pickNum.add(picking.getPickNum()); //计算拣货之和，应当与需求数量一致
            }

            //处理库存表中的预分配数据
            //2.获取物料中设置的预分配库存数据，与本次拣货数据可能不一样
            if(mesStockPickingMaterial.getPickNum().compareTo(BigDecimal.ZERO)==0){
                //不等于0时肯定已经处理过了
                String allStockId = mesStockPickingMaterial.getAllStockId();
                String allNum = mesStockPickingMaterial.getAllNum();

                MesStock mesStock = null;
                if(allStockId.indexOf(",")>-1){
                    String[] ids = allStockId.split(",");
                    String[] nums = allNum.split(",");
                    for (int i = 0; i < ids.length; i++) {
                        mesStock = mesStockService.selectMesStockById(Long.valueOf(ids[i]));
                        mesStock.setStockAllotment(mesStock.getStockAllotment().subtract(new BigDecimal(nums[i])));
                        mesStockService.updateMesStock(mesStock);
                    }
                }else{
                    mesStock = mesStockService.selectMesStockById(Long.valueOf(allStockId));
                    mesStock.setStockAllotment(mesStock.getStockAllotment().subtract(new BigDecimal(allNum)));
                    mesStockService.updateMesStock(mesStock);
                }
            }

            //更新已拣货数量
            mesStockPickingMaterial.setPickNum(pickNum);
            if(pickNum.compareTo(mesStockPickingMaterial.getNum())==0){
                mesStockPickingMaterial.setStatus("1");
                mesStockPickingMaterial.setFinishDate(DateUtils.getNowDate());
            }

            row = mesStockPickingMaterialMapper.update(mesStockPickingMaterial);

            //更新拣货单状态，所有明细全部拣货完成，才算完成
            MesStockPicking mesStockPicking = mesStockPickingService.selectById(mesStockPickingMaterial.getStockPickingId());
            MesStockPickingMaterial query = new MesStockPickingMaterial();
            query.setStockPickingId(mesStockPicking.getId());
            //获取所有明细
            List<MesStockPickingMaterial> list1 = mesStockPickingMaterialMapper.selectList(query);
            String stat = "3"; //拣货完成
            for (int i = 0; i < list1.size(); i++) {
                MesStockPickingMaterial material = list1.get(i);
                //只要有一个拣货数量小于需求数量，拣货中（2）
                if(material.getPickNum().compareTo(material.getNum())<0){
                    stat = "2";
                    break;
                }
            }
            if("3".equals(stat)){
                //拣货完成时间
                mesStockPicking.setFinishDate(DateUtils.getNowDate());
            }
            mesStockPicking.setStockPickingStatus(stat);
            mesStockPickingService.update(mesStockPicking);

            //更新出库单状态
            MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(mesStockPicking.getStockOutId());
            if("3".equals(stat)){
                //拣货完成
                mesStockOut.setStockOutStatus(stat);
                mesStockOutService.updateMesStockOut(mesStockOut);
            }
        }else{
            //普通更新动作
            row = mesStockPickingMaterialMapper.update(mesStockPickingMaterial);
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
        return mesStockPickingMaterialMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockPickingMaterialMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockPickingMaterial> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
