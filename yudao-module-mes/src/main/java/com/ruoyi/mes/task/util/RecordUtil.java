package com.ruoyi.mes.task.util;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.bom.domain.MesBom;
import com.ruoyi.mes.bom.service.IMesBomService;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class RecordUtil {

    private static final Logger logger = LoggerFactory.getLogger(RecordUtil.class);

    @Autowired
    private IMesBomService mesBomService;

    @Autowired
    private ISalesService salesService;

    @Autowired
    private IMesOrderService mesOrderService;

    @Autowired
    private IMesTaskService mesTaskService;

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public RecordUtil(){}
    public static RecordUtil recordUtil;

    @PostConstruct
    public void init(){
        recordUtil = this;
    }


    public static void updateTask(){
        //目前默认当天产品下线检验合格数量为实际产出，拆分的订单当天搞完
        //后面以产品序号
        /*List<MesBom> bomList = recordUtil.mesBomService.selectMesBomList(null);
        for (MesBom bom : bomList){
            //bom.getMaterialCode();
            List<Map<String,Object>> list = recordUtil.jdbcTemplate.queryForList("select r.id from mes_material_haoyue h left join mes_tb_record r on h.haoyue_id = r.cInvCode where to_days(r.recordTime) = to_days(now()) and h.material_id = '" + bom.getMaterialCode() + "'");
            if (list != null && list.size() > 0){
                //查询未完成订单，并更新加工任务实际产量
                List<Map<String,Object>> orderList = recordUtil.jdbcTemplate.queryForList("select order_code from mes_order where to_days(create_time) = to_days(now()) and material_code = '" + bom.getMaterialCode() + "'");

                for (Map<String,Object> map : orderList){
                    //map.get("order_code").toString();

                    List<Map<String,Object>> list2 = recordUtil.jdbcTemplate.queryForList(" select plan_output as 'planOutput' from mes_task where order_code = '" + map.get("order_code").toString() + "'");
                    if (list2 != null && list2.size() > 0){
                        String planOutput = list2.get(0).get("planOutput").toString();
                        if (!StringUtils.isEmpty(planOutput)){
                            BigDecimal po = new BigDecimal(planOutput);
                            BigDecimal ro = new BigDecimal(list.size());
                            if (po.compareTo(ro) == 0){
                                //计划产量=实际产量
                                List<Object[]> objectList=new ArrayList<>();
                                Object[] objects = {list.size(),"4",map.get("order_code").toString()};
                                objectList.add(objects);
                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ? where order_code = ? ",objectList);
                            } else {
                                //计划产量 > 实际产量
                                List<Object[]> objectList=new ArrayList<>();
                                Object[] objects = {list.size(),"2",map.get("order_code").toString()};
                                objectList.add(objects);
                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ? where order_code = ? ",objectList);
                            }
                        }
                    }

                }

            }
        }*/


        //生产中工单
        Sales sales = new Sales();
        sales.setStatus("2");
        List<Sales> salesList = recordUtil.salesService.selectSalesList(sales);

        if (salesList != null && salesList.size() > 0){
            for (Sales s : salesList){
                String erpOrder = s.getErpOrder();//订单
                String sortSeq = s.getSortSeq();//行号
                String salesCode = s.getSalesCode();
                //工单下的拆分订单 status=30已下达，40待出库，50已完成
                MesOrder mesOrder = new MesOrder();
                mesOrder.setSalesCodes(s.getSalesCode());
                mesOrder.setStatus("30");
                List<MesOrder> mesOrderList = recordUtil.mesOrderService.selectMesOrderList(mesOrder);

                if (mesOrderList != null && mesOrderList.size() > 0){
                    for (MesOrder mo : mesOrderList){
                        BigDecimal planOutput = mo.getPlanOutput();
                        MesTask mesTask = new MesTask();
                        mesTask.setOrderCode(mo.getOrderCode());
                        List<MesTask> mesTaskList = recordUtil.mesTaskService.selectMesTaskList(mesTask);
                        if (mesTaskList != null && mesTaskList.size() > 0){
                            String overTime = mesTaskList.get(0).getOverTime();
                            BigDecimal realOutput = mesTaskList.get(0).getRealOutput();

                            //查询调拨单tvcode
                            List<Map<String,Object>> mapList = recordUtil.jdbcTemplate.queryForList("select cTVCode from mes_db_detail where MoCode = '" + erpOrder + "' and SortSeq = '" + sortSeq + "'");
                            if (mapList != null && mapList.size() > 0){
                                List<String> tempList = new ArrayList<>();
                                for (Map<String,Object> map : mapList){
                                    String cTVCode = map.get("cTVCode") + "";
                                    if (StringUtils.isNotEmpty(cTVCode)){
                                        cTVCode = "0"+cTVCode;
                                        if (!tempList.contains(cTVCode)){
                                            tempList.add(cTVCode);
                                        }
                                    }
                                }
                                if (tempList != null && tempList.size() > 0){
                                    //查询质检表
                                    BigDecimal total = new BigDecimal(0);//计数
                                    for (String cTVCode : tempList){
                                        List<Map<String,Object>> recordList = recordUtil.jdbcTemplate.queryForList("select checkResult,cInvCode from mes_tb_record where checkResult = '合格' and DBD_bh = '" + cTVCode + "'");
                                        if (recordList != null && recordList.size() > 0){
                                            total = total.add(new BigDecimal(recordList.size()));
                                        }
                                    }
                                    //报工
                                    if (total.compareTo(new BigDecimal(0)) == 1){
                                        if (planOutput.compareTo(total) == 0){
                                            //计划产量=实际产量
                                            List<Object[]> objectList=new ArrayList<>();
                                            Object[] objects = {total,"4",DateUtils.getDate(),mo.getOrderCode()};
                                            objectList.add(objects);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                            //更新订单状态
                                            List<Object[]> ooList=new ArrayList<>();
                                            Object[] objectsss = {"40",DateUtils.getDate(),mo.getOrderCode()};
                                            ooList.add(objectsss);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_order set status = ?,real_enddate = ? where order_code = ? ",ooList);

                                            //更新工单状态
                                            List<Object[]> hhList=new ArrayList<>();
                                            Object[] objecthh = {"3",salesCode};
                                            hhList.add(objecthh);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",hhList);

                                        } else if (planOutput.compareTo(total) == 1){
                                            if (StringUtils.isEmpty(overTime)){
                                                //计划产量>实际产量
                                                List<Object[]> objectList=new ArrayList<>();
                                                Object[] objects = {total,"2", DateUtils.getDate(),DateUtils.getDate(),mo.getOrderCode()};
                                                objectList.add(objects);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,over_time=?,update_time = ? where order_code = ? ",objectList);

                                                List<Object[]> ooList=new ArrayList<>();
                                                Object[] objectsss = {DateUtils.getDate(),mo.getOrderCode()};
                                                ooList.add(objectsss);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_order set real_startdate = ? where order_code = ? ",ooList);


                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);

                                            } else {
                                                //计划产量>实际产量
                                                List<Object[]> objectList=new ArrayList<>();
                                                Object[] objects = {total,"2",DateUtils.getDate(),mo.getOrderCode()};
                                                objectList.add(objects);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                                /*if (total.compareTo(realOutput) == 0){
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"5",salesCode};
                                                    ssList.add(obj);
                                                    recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                } else {
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"2",salesCode};
                                                    ssList.add(obj);
                                                    recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                }*/

                                            }
                                        } else if (total.compareTo(planOutput) == 1){
                                            //计划产量<实际产量
                                            List<Object[]> objectList=new ArrayList<>();
                                            Object[] objects = {planOutput,"4",DateUtils.getDate(),mo.getOrderCode()};
                                            objectList.add(objects);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                            //更新订单状态
                                            List<Object[]> ooList=new ArrayList<>();
                                            Object[] objectsss = {"40",DateUtils.getDate(),mo.getOrderCode()};
                                            ooList.add(objectsss);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_order set status = ?,real_enddate = ? where order_code = ? ",ooList);

                                            //更新工单状态
                                            List<Object[]> hhList=new ArrayList<>();
                                            Object[] objecthh = {"3",salesCode};
                                            hhList.add(objecthh);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",hhList);
                                        }
                                    } else if (total.compareTo(new BigDecimal(0)) == 0){
                                        /*if (StringUtils.isEmpty(overTime)){
                                            if (total.compareTo(realOutput) == 0){
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"5",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            } else {
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            }
                                        }*/
                                    }

                                }

                            }

                        }

                    }
                }

            }
        }




        Sales sales2 = new Sales();
        sales2.setStatus("5");
        List<Sales> salesList2 = recordUtil.salesService.selectSalesList(sales2);

        if (salesList2 != null && salesList2.size() > 0){
            for (Sales s : salesList2){
                String erpOrder = s.getErpOrder();//订单
                String sortSeq = s.getSortSeq();//行号
                String salesCode = s.getSalesCode();
                //工单下的拆分订单 status=30已下达，40待出库，50已完成
                MesOrder mesOrder = new MesOrder();
                mesOrder.setSalesCodes(s.getSalesCode());
                mesOrder.setStatus("30");
                List<MesOrder> mesOrderList = recordUtil.mesOrderService.selectMesOrderList(mesOrder);

                if (mesOrderList != null && mesOrderList.size() > 0){
                    for (MesOrder mo : mesOrderList){
                        BigDecimal planOutput = mo.getPlanOutput();
                        MesTask mesTask = new MesTask();
                        mesTask.setOrderCode(mo.getOrderCode());
                        List<MesTask> mesTaskList = recordUtil.mesTaskService.selectMesTaskList(mesTask);
                        if (mesTaskList != null && mesTaskList.size() > 0){
                            String overTime = mesTaskList.get(0).getOverTime();
                            BigDecimal realOutput = mesTaskList.get(0).getRealOutput();

                            //查询调拨单tvcode
                            List<Map<String,Object>> mapList = recordUtil.jdbcTemplate.queryForList("select cTVCode from mes_db_detail where MoCode = '" + erpOrder + "' and SortSeq = '" + sortSeq + "'");
                            if (mapList != null && mapList.size() > 0){
                                List<String> tempList = new ArrayList<>();
                                for (Map<String,Object> map : mapList){
                                    String cTVCode = map.get("cTVCode") + "";
                                    if (StringUtils.isNotEmpty(cTVCode)){
                                        cTVCode = "0"+cTVCode;
                                        if (!tempList.contains(cTVCode)){
                                            tempList.add(cTVCode);
                                        }
                                    }
                                }
                                if (tempList != null && tempList.size() > 0){
                                    //查询质检表
                                    BigDecimal total = new BigDecimal(0);//计数
                                    for (String cTVCode : tempList){
                                        List<Map<String,Object>> recordList = recordUtil.jdbcTemplate.queryForList("select checkResult,cInvCode from mes_tb_record where checkResult = '合格' and DBD_bh = '" + cTVCode + "'");
                                        if (recordList != null && recordList.size() > 0){
                                            total = total.add(new BigDecimal(recordList.size()));
                                        }
                                    }
                                    //报工
                                    if (total.compareTo(new BigDecimal(0)) == 1){
                                        if (planOutput.compareTo(total) == 0){
                                            //计划产量=实际产量
                                            List<Object[]> objectList=new ArrayList<>();
                                            Object[] objects = {total,"4",DateUtils.getDate(),mo.getOrderCode()};
                                            objectList.add(objects);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                            //更新订单状态
                                            List<Object[]> ooList=new ArrayList<>();
                                            Object[] objectsss = {"40",DateUtils.getDate(),mo.getOrderCode()};
                                            ooList.add(objectsss);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_order set status = ?,real_enddate = ? where order_code = ? ",ooList);

                                            //更新工单状态
                                            List<Object[]> hhList=new ArrayList<>();
                                            Object[] objecthh = {"3",salesCode};
                                            hhList.add(objecthh);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",hhList);

                                        } else if (planOutput.compareTo(total) == 1){
                                            if (StringUtils.isEmpty(overTime)){
                                                //计划产量>实际产量
                                                List<Object[]> objectList=new ArrayList<>();
                                                Object[] objects = {total,"2", DateUtils.getDate(),DateUtils.getDate(),mo.getOrderCode()};
                                                objectList.add(objects);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,over_time=?,update_time = ? where order_code = ? ",objectList);

                                                List<Object[]> ooList=new ArrayList<>();
                                                Object[] objectsss = {DateUtils.getDate(),mo.getOrderCode()};
                                                ooList.add(objectsss);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_order set real_startdate = ? where order_code = ? ",ooList);


                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);

                                            } else {
                                                //计划产量>实际产量
                                                List<Object[]> objectList=new ArrayList<>();
                                                Object[] objects = {total,"2",DateUtils.getDate(),mo.getOrderCode()};
                                                objectList.add(objects);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                                if (total.compareTo(realOutput) == 1){
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"2",salesCode};
                                                    ssList.add(obj);
                                                    recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                }
                                                /*if (total.compareTo(realOutput) == 0){
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"5",salesCode};
                                                    ssList.add(obj);
                                                    recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                } else {
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"2",salesCode};
                                                    ssList.add(obj);
                                                    recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                }*/

                                            }
                                        } else if (total.compareTo(planOutput) == 1){
                                            //计划产量<实际产量
                                            List<Object[]> objectList=new ArrayList<>();
                                            Object[] objects = {planOutput,"4",DateUtils.getDate(),mo.getOrderCode()};
                                            objectList.add(objects);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_task set real_output = ?,status = ?,update_time = ? where order_code = ? ",objectList);

                                            //更新订单状态
                                            List<Object[]> ooList=new ArrayList<>();
                                            Object[] objectsss = {"40",DateUtils.getDate(),mo.getOrderCode()};
                                            ooList.add(objectsss);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_order set status = ?,real_enddate = ? where order_code = ? ",ooList);

                                            //更新工单状态
                                            List<Object[]> hhList=new ArrayList<>();
                                            Object[] objecthh = {"3",salesCode};
                                            hhList.add(objecthh);
                                            recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",hhList);
                                        }
                                    } else if (total.compareTo(new BigDecimal(0)) == 0){
                                        /*if (StringUtils.isEmpty(overTime)){
                                            if (total.compareTo(realOutput) == 0){
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"5",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            } else {
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                recordUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            }
                                        }*/
                                    }

                                }

                            }

                        }

                    }
                }

            }
        }




    }

}
