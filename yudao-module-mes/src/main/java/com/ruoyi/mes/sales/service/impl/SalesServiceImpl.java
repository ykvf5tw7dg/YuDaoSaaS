package com.ruoyi.mes.sales.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.mapper.SalesMapper;
import com.ruoyi.mes.sales.service.IMesSalesMaterialService;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.wms.service.IMesStockOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalesServiceImpl implements ISalesService {

    @Autowired
    private SalesMapper salesMapper;

    @Autowired
    private IMesSalesMaterialService mesSalesMaterialService;

    @Override
    public Sales selectSalesById(Long id)
    {
        return salesMapper.selectSalesById(id);
    }

    /**
     * 查询公告信息
     *
     * @param code 设备Code
     * @return 设备信息
     */
    @Override
    public Sales selectSalesByCode(String code)
    {
        return salesMapper.selectSalesByCode(code);
    }

    /**
     * 查询公告列表
     *
     * @param sales 设备信息
     * @return 设备集合
     */
    @Override
    public List<Sales> selectSalesList(Sales sales)
    {
        return salesMapper.selectSalesList(sales);
    }

    /**
     * 新增公告
     *
     * @param sales 设备信息
     * @return 结果
     */
    @Override
    public int insertSales(Sales sales)
    {
        mesSalesMaterialService.batchUpdate(sales.getMaterialList());
        return salesMapper.insertSales(sales);
    }

    /**
     * 修改公告
     *
     * @param sales 设备信息
     * @return 结果
     */
    @Override
    public int updateSales(Sales sales)
    {
        mesSalesMaterialService.batchUpdate(sales.getMaterialList());
        return salesMapper.updateSales(sales);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteSalesByIds(String ids)
    {
        return salesMapper.deleteSalesByIds(Convert.toStrArray(ids));
    }

    @Autowired
    JdbcTemplate jdbcTemplate;
    public void updateStock(String salesId,Long materialId,BigDecimal stockNum){
        Sales sales=salesMapper.selectSalesByCode(salesId);
        if(sales!=null){
            String strMaterial=sales.getMaterialList();
            if(StringUtils.startsWith(strMaterial,"[") && StringUtils.endsWith(strMaterial,"]")){
                List<JSONObject> list= JSON.parseArray(strMaterial, JSONObject.class);
                if(list.size()>0) {
                    List<Object[]> objectList=new ArrayList<>();
                    String status="0";
                    //产品计数器
                    int nodeCount=0;
                    //状态计数器
                    int statusCount=0;
                    int pid=0;
                    for (JSONObject object : list) {
                        boolean isSave=false;
                        boolean isParent=false;
                        if(object.containsKey("pid")){
                            if(object.getInteger("pid")==0){
                                isParent=true;
                            }
                        }else{
                            isParent=true;
                        }
                        if (isParent) {
                            if(materialId==object.getLongValue("mid")){
                                pid=object.getInteger("mid");
                                isSave=true;
                            }else{
                                if(object.getBigDecimal("unfinishNum").compareTo(BigDecimal.ZERO)==0){
                                    statusCount++;
                                }
                            }
                            nodeCount++;
                        }else{
                            if(pid==object.getInteger("pid")) {
                                isSave=true;
                            }
                        }
                        if(isSave) {
                            //比例值
                            BigDecimal bl = object.getBigDecimal("materialNum");
                            BigDecimal finishNum = bl.multiply(stockNum);

                            BigDecimal unfinishNum = object.getBigDecimal("unfinishNum");
                            BigDecimal newUnfinishNum = unfinishNum.subtract(finishNum);

                            BigDecimal oldFinishNum=object.getBigDecimal("finishNum");

                            finishNum= finishNum.add(oldFinishNum);
                            object.put("finishNum", finishNum);
                            object.put("unfinishNum", newUnfinishNum);
                            if(isParent) {
                                 if (newUnfinishNum.compareTo(BigDecimal.ZERO)==0) {
                                    status = "1";
                                    statusCount++;
                                }
                            }
                            Object[] objects = {finishNum, newUnfinishNum, status, salesId, object.getLongValue("mid")};
                            objectList.add(objects);
                        }
                    }
                    jdbcTemplate.batchUpdate("update mes_sales_material set finish_num=?,unfinish_num=?,status=? where sales_id=? and mid=?", objectList);
                    sales.setMaterialList(JSON.toJSONString(list));

                    if(statusCount==nodeCount) {
                        //2销售单中所有产品都完成
                        sales.setStatus("2");
                    }else{
                        //1销售单中部分产品完成或正常生产中
                        sales.setStatus("1");
                    }
                    salesMapper.updateSales(sales);
                }
            }
        }
    }
    /**
     * 批量更新销售物料的数量
     *
     * @param salesMaterial 需要删除的数据ID
     * @return 结果
     */
    @Autowired
    IMesStockOutService iMesStockOutService;
    @Override
    public void updateSalesMaterial(String salesMaterial){
        if(StringUtils.startsWith(salesMaterial,"[") && StringUtils.endsWith(salesMaterial,"]")) {
            List<JSONObject> listSalesMaterial = JSON.parseArray(salesMaterial, JSONObject.class);
            if(listSalesMaterial.size()>0) {
                for(JSONObject json:listSalesMaterial) {
                    String strSalesCodes=json.getString("salesCodes");
                    Long materialId=json.getLongValue("materialCode");
                    String[] arrSalesId=strSalesCodes.split(strSalesCodes.indexOf(",")>0?",":"，");
                    //生产计划中的计划产量数量
                    BigDecimal planOutput = json.getBigDecimal("planOutput");
                    //销售订单号的顺序就是物料处理的优先级，计划产量是多个销售订单中物料的总和
                    for(String salesId:arrSalesId) {
                        Sales sales = salesMapper.selectSalesByCode(salesId);
                        if (sales != null) {
                            String strMaterial = sales.getMaterialList();
                            if (StringUtils.startsWith(strMaterial, "[") && StringUtils.endsWith(strMaterial, "]")) {
                                List<JSONObject> list = JSON.parseArray(strMaterial, JSONObject.class);
                                if (list.size() > 0) {
                                    List<Object[]> objectList = new ArrayList<>();
                                    String status = "1";
                                    int pid = 0;
                                    BigDecimal stockNum =BigDecimal.ZERO;
                                    for (JSONObject object : list) {
                                        boolean isSave = false;
                                        BigDecimal unfinishNum = object.getBigDecimal("unfinishNum");
                                        if (unfinishNum == null){
                                            continue;
                                        }
                                        boolean isParent=false;
                                        if(object.containsKey("pid")){
                                            if(object.getInteger("pid")==0){
                                                isParent=true;
                                            }
                                        }else{
                                            isParent=true;
                                        }
                                        if (isParent) {
                                            if (materialId == object.getLongValue("mid")) {
                                                pid = object.getInteger("mid");
                                                isSave = true;
                                                planOutput=planOutput.subtract(unfinishNum);
                                                //计划产量减去未生成的数量
                                                // 如果小于零，说明还有未完成数量需要生产，否则当前物品已经全部生产完毕
                                                if(planOutput.compareTo(BigDecimal.ZERO)<0) {
                                                    //等于剩余的计划产量
                                                    stockNum = planOutput.abs();
                                                }else{
                                                    stockNum = unfinishNum;
                                                }
                                                if (stockNum == unfinishNum){
                                                    status = "2";
                                                }
                                                //此处生成初始化状态的出库单，再通过人工进行提交
                                                iMesStockOutService.insertMesStockOut4Plan(salesId,materialId,stockNum);
                                            }
                                        } else {
                                            if (pid == object.getInteger("pid")) {
                                                isSave = true;
                                            }
                                        }
                                        if (isSave) {
                                            //if(planOutput>=0) {
                                                //比例值
                                                /*BigDecimal bl = object.getBigDecimal("materialNum");
                                                //BigDecimal finishNum = bl.multiply(stockNum);
                                                BigDecimal a = stockNum.abs().multiply(bl);
                                                BigDecimal finishNum = unfinishNum.subtract(a);
                                                BigDecimal newUnfinishNum = unfinishNum.subtract(finishNum);
                                                BigDecimal oldFinishNum = object.getBigDecimal("finishNum");

                                                finishNum = finishNum.add(oldFinishNum);
                                                object.put("finishNum", finishNum);
                                                object.put("unfinishNum", newUnfinishNum);

                                                Object[] objects = {finishNum, newUnfinishNum, status, salesId, object.getLongValue("mid")};
                                                objectList.add(objects);*/
                                            //}
                                            if (isParent){
                                                object.put("finishNum", 0);
                                                object.put("unfinishNum", stockNum);
                                                Object[] objects1 = {0,stockNum,status,salesId, object.getLongValue("mid")};
                                                objectList.add(objects1);
                                            }
                                        }
                                    }
                                    if(objectList.size()>0) {
                                        jdbcTemplate.batchUpdate("update mes_sales_material set finish_num=?,unfinish_num=?,status=? where sales_id=? and mid=?", objectList);
                                        sales.setMaterialList(JSON.toJSONString(list));
                                        if ("0".equals(sales.getStatus())) {
                                            sales.setStatus("1");
                                        }
                                        salesMapper.updateSales(sales);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    @Override
    public void updateSales4Order(MesOrder mesOrder){
        String[] salesIds=mesOrder.getSalesCodes().split(",");
        if(salesIds.length>0){
            for(String salesId:salesIds){
                Sales sales=this.selectSalesByCode(salesId);
                if(sales!=null){
                    String strMaterial = sales.getMaterialList();
                    if (StringUtils.startsWith(strMaterial, "[") && StringUtils.endsWith(strMaterial, "]")) {
                        List<JSONObject> list = JSON.parseArray(strMaterial, JSONObject.class);
                        if (list.size() > 0) {
                            Long materialId=Long.valueOf(mesOrder.getMaterialCode());
                            //产品计数器
                            int nodeCount=0;
                            //状态计数器
                            int statusCount=0;
                            int pid = 0;
                            List<Object[]> objectList = new ArrayList<>();
                            for (JSONObject object : list) {
                                boolean isSave = false;
                                boolean isParent=false;
                                if(object.containsKey("pid")){
                                    if(object.getInteger("pid")==0){
                                        isParent=true;
                                    }
                                }else{
                                    isParent=true;
                                }
                                if (isParent) {
                                    if (materialId == object.getLongValue("mid")) {
                                        pid = object.getInteger("mid");
                                    }
                                    BigDecimal unfinishNum = object.getBigDecimal("unfinishNum");
                                    if(unfinishNum.compareTo(BigDecimal.ZERO)==0){

                                    }else{
                                        statusCount++;
                                    }
                                    nodeCount++;
                                }else {
                                    if (pid == object.getInteger("pid")) {
                                        isSave = true;
                                    }
                                }
                                if (isSave) {
                                    Object[] objects = {"1", salesId, object.getLongValue("mid")};
                                    objectList.add(objects);
                                }
                            }

                            if(objectList.size()>0) {
                                jdbcTemplate.batchUpdate("update mes_sales_material set status=? where sales_id=? and mid=?", objectList);
                            }

                            if(statusCount==nodeCount) {
                                //2销售单中所有产品都完成
                                sales.setStatus("2");
                                salesMapper.updateSales(sales);
                            }

                            //入库单

                        }
                    }
                }
            }
        }
    }


    @Override
    public int queren(String ids)
    {
        return salesMapper.queren(ids);
    }


}
