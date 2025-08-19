package com.ruoyi.mes.task.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.mapper.MesOrderMapper;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.plan.mapper.MesPlanMapper;
import com.ruoyi.mes.sales.domain.ProductDetail;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.mapper.ProductDetailMapper;
import com.ruoyi.mes.sales.mapper.SalesMapper;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.task.domain.MesTaskLog;
import com.ruoyi.mes.task.service.IMesTaskLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.task.mapper.MesTaskMapper;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import com.ruoyi.common.core.text.Convert;

/**
 * 加工任务Service业务层处理
 * 
 * @author robin
 * @date 2022-03-21
 */
@Service
public class MesTaskServiceImpl implements IMesTaskService 
{
    @Autowired
    private MesTaskMapper mesTaskMapper;

    /**
     * 查询加工任务
     * 
     * @param id 加工任务主键
     * @return 加工任务
     */
    @Override
    public MesTask selectMesTaskById(Long id)
    {
        return mesTaskMapper.selectMesTaskById(id);
    }

    /**
     * 查询加工任务列表
     * 
     * @param mesTask 加工任务
     * @return 加工任务
     */
    @Override
    public List<MesTask> selectMesTaskList(MesTask mesTask)
    {
        return mesTaskMapper.selectMesTaskList(mesTask);
    }

    /**
     * 新增加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    @Override
    public int insertMesTask(MesTask mesTask)
    {
        mesTask.setCreateTime(DateUtils.getNowDate());
        return mesTaskMapper.insertMesTask(mesTask);
    }

    /**
     * 修改加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    @Override
    public int updateMesTask(MesTask mesTask)
    {
        mesTask.setUpdateTime(DateUtils.getNowDate());
        return mesTaskMapper.updateMesTask(mesTask);
    }

    /**
     * 批量删除加工任务
     * 
     * @param ids 需要删除的加工任务主键
     * @return 结果
     */
    @Override
    public int deleteMesTaskByIds(String ids)
    {
        return mesTaskMapper.deleteMesTaskByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除加工任务信息
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    @Override
    public int deleteMesTaskById(Long id)
    {
        return mesTaskMapper.deleteMesTaskById(id);
    }

    /**
     * 修改加工任务
     *
     * @param mesTaskLogList 加工任务
     * @return 结果
     */
    @Autowired
    IMesOrderService iMesOrderService;
    @Autowired
    IMesTaskLogService iMesTaskLogService;
    @Override
    public int updateMesTask4Log(MesTaskLog mesTaskLog)
    {
        String taskId=mesTaskLog.getTaskId();
        MesTaskLog taskLog=new MesTaskLog();
        taskLog.setTaskId(taskId);
        taskLog.setStatus("1");
        //获取所有已完成的总报工产量
        List<MesTaskLog> logList=iMesTaskLogService.selectMesTaskLogList(taskLog);
        BigDecimal realOut=BigDecimal.ZERO;
        if(logList.size()>0){
            //统计实际产量
            for(MesTaskLog mesLog:logList){
                realOut=realOut.add(mesLog.getRealOutput());
            }
        }
        MesTask mesTask=mesTaskMapper.selectMesTaskById(Long.valueOf(taskId));
        if(mesTask==null) {
        }else{
            //是否需要检测生产订单
            boolean isCheckOrder=false;
            //实际产量大于等于计划产量，表示该任务已完成。每次任务完成后，检查任务所属的订单是否存在其他任务，需要检测
            if(realOut.compareTo(mesTask.getPlanOutput())>-1){
                mesTask.setStatus("4");
                isCheckOrder=true;
            }
            //更新任务单中实际产量
            mesTask.setRealOutput(realOut);
            mesTask.setUpdateTime(DateUtils.getNowDate());
            if(mesTaskMapper.updateMesTask(mesTask)>0) {
                if (isCheckOrder) {
                    //检测对应的生产订单的情况
                    iMesOrderService.updateMesOrder4Task(mesTask);
                }
                return 1;
            }
        }
        return 0;
    }


    @Autowired
    private SalesMapper salesMapper;

    @Autowired
    private ProductDetailMapper productDetailMapper;

    @Override
    public int addOrderSave(MesTask mesTask) {
        List<MesTask> list = mesTaskMapper.selectMesTaskList(mesTask);
        if (list!= null && list.size() >0){
            String status = list.get(0).getSaleOrderStatus();
            if (status.equals("2")) {
                mesTask.setSaleOrderStatus("3");
            } else {
                mesTask.setSaleOrderStatus(list.get(0).getSaleOrderStatus());
            }
            mesTask.setPlanOutput(list.get(0).getPlanOutput().add(mesTask.getAddOrderNum()));
            //mesTask.setRealOutput(BigDecimal.ZERO);
            mesTask.setStatus("1");
            mesTask.setLoss("");
            mesTaskMapper.updateMesTaskByCode(mesTask);
        } else {
            mesTask.setCraft("装箱");
            mesTask.setStatus("1");
            mesTask.setPlanOutput(mesTask.getAddOrderNum());
            mesTask.setRealOutput(BigDecimal.ZERO);
            mesTask.setOrderCode("");
            mesTaskMapper.insertMesTask(mesTask);
        }

        ProductDetail productDetail = new ProductDetail();
        productDetail.setSaleOrderCode(mesTask.getSaleOrderCode());
        List<ProductDetail> detailList = productDetailMapper.selectList(productDetail);
        String model = "";
        if (detailList!= null && detailList.size() > 0){
            ProductDetail d = detailList.get(0);
            d.setQuantity(mesTask.getAddOrderNum().toString());
            model = d.getProductModel();
            productDetailMapper.insert(d);
        }

        Sales sales = new Sales();
        sales.setSaleOrderCode(mesTask.getSaleOrderCode());
        List<Sales> salesList = salesMapper.selectSalesList(sales);
        if (salesList!= null && salesList.size() > 0){
            Sales sales1 = salesList.get(0);
            List<JSONObject> jsonObjectList = JSON.parseArray(sales1.getMaterialList(),JSONObject.class);
            if (!jsonObjectList.isEmpty()){
                for (JSONObject j : jsonObjectList){
                    if (j.getBooleanValue("isParent") == true){
                        j.put("salesNum",j.getBigDecimal("salesNum").add(mesTask.getAddOrderNum()));
                        j.put("unfinishNum",j.getBigDecimal("unfinishNum").add(mesTask.getAddOrderNum()));
                        //j.put("finishNum",j.getBigDecimal("finishNum").subtract(list.get(0).getPlanOutput()));
                        sales1.setStatus("2");
                    }
                }
            }
            sales1.setMaterialList(jsonObjectList.toString());

            if (StringUtils.isNotEmpty(model)){
                model = model.replaceAll("[a-zA-Z]", "");
                String[] arr = model.split("\\*");
                if (arr != null && arr.length == 2 && org.apache.commons.lang3.StringUtils.isNotBlank(arr[0])
                        && org.apache.commons.lang3.StringUtils.isNotBlank(arr[1])){
                    String b1 = arr[0].replaceAll("φ", "").trim();
                    String c1 = arr[1].replaceAll("φ", "").trim();
                    if (StringUtils.isNotEmpty(b1) && StringUtils.isNotEmpty(c1)){
                        BigDecimal b = new BigDecimal(b1);
                        BigDecimal c = new BigDecimal(c1);
                        BigDecimal res = mesTask.getTotalNum().multiply(new BigDecimal(1000000))
                                .divide(b,2,BigDecimal.ROUND_HALF_UP)
                                .divide(c,2,BigDecimal.ROUND_HALF_UP);

                        if (StringUtils.isNotEmpty(sales1.getPreNum())){
                            sales1.setPreNum(new BigDecimal(sales1.getPreNum()).add(res).toString());
                        }
                    }
                }
            }

            salesMapper.updateSales(sales1);

        }


        return 1;
    }


}
