package com.ruoyi.mes.task.util;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.bom.service.IMesBomService;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class UpdateSaleStatusUtil {

    @Autowired
    private ISalesService salesService;

    @Autowired
    private IMesOrderService mesOrderService;

    @Autowired
    private IMesTaskService mesTaskService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public UpdateSaleStatusUtil(){}
    public static UpdateSaleStatusUtil updateSaleStatusUtil;

    @PostConstruct
    public void init(){
        updateSaleStatusUtil = this;
    }

    public static void updateSaleStatus(){
        Sales sales = new Sales();
        sales.setStatus("2");
        List<Sales> salesList = updateSaleStatusUtil.salesService.selectSalesList(sales);

        if (salesList != null && salesList.size() > 0){
            for (Sales s : salesList){
                String erpOrder = s.getErpOrder();//订单
                String sortSeq = s.getSortSeq();//行号
                String salesCode = s.getSalesCode();
                //工单下的拆分订单 status=30已下达，40待出库，50已完成
                MesOrder mesOrder = new MesOrder();
                mesOrder.setSalesCodes(s.getSalesCode());
                mesOrder.setStatus("30");
                List<MesOrder> mesOrderList = updateSaleStatusUtil.mesOrderService.selectMesOrderList(mesOrder);
                if (mesOrderList != null && mesOrderList.size() > 0){
                    for (MesOrder mo : mesOrderList){
                        BigDecimal planOutput = mo.getPlanOutput();
                        MesTask mesTask = new MesTask();
                        mesTask.setOrderCode(mo.getOrderCode());
                        List<MesTask> mesTaskList = updateSaleStatusUtil.mesTaskService.selectMesTaskList(mesTask);
                        if (mesTaskList != null && mesTaskList.size() > 0){
                            String overTime = mesTaskList.get(0).getOverTime();
                            BigDecimal realOutput = mesTaskList.get(0).getRealOutput();

                            //查询调拨单tvcode
                            List<Map<String,Object>> mapList = updateSaleStatusUtil.jdbcTemplate.queryForList("select cTVCode from mes_db_detail where MoCode = '" + erpOrder + "' and SortSeq = '" + sortSeq + "'");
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
                                        List<Map<String,Object>> recordList = updateSaleStatusUtil.jdbcTemplate.queryForList("select checkResult,cInvCode from mes_tb_record where checkResult = '合格' and DBD_bh = '" + cTVCode + "'");
                                        if (recordList != null && recordList.size() > 0){
                                            total = total.add(new BigDecimal(recordList.size()));
                                        }
                                    }
                                    //报工
                                    if (total.compareTo(new BigDecimal(0)) == 1){
                                        if (planOutput.compareTo(total) == 0){


                                        } else if (planOutput.compareTo(total) == 1){
                                            if (StringUtils.isEmpty(overTime)){
                                                //计划产量>实际产量

                                            } else {
                                                //计划产量>实际产量

                                                if (total.compareTo(realOutput) == 0){
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"5",salesCode};
                                                    ssList.add(obj);
                                                    updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                } else {
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"2",salesCode};
                                                    ssList.add(obj);
                                                    updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                }

                                            }
                                        }
                                    } else if (total.compareTo(new BigDecimal(0)) == 0){
                                        if (StringUtils.isEmpty(overTime)){
                                            if (total.compareTo(realOutput) == 0){
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"5",salesCode};
                                                ssList.add(obj);
                                                updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            } else {
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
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



        Sales sales2 = new Sales();
        sales2.setStatus("5");
        List<Sales> salesList2 = updateSaleStatusUtil.salesService.selectSalesList(sales2);

        if (salesList2 != null && salesList2.size() > 0){
            for (Sales s : salesList2){
                String erpOrder = s.getErpOrder();//订单
                String sortSeq = s.getSortSeq();//行号
                String salesCode = s.getSalesCode();
                //工单下的拆分订单 status=30已下达，40待出库，50已完成
                MesOrder mesOrder = new MesOrder();
                mesOrder.setSalesCodes(s.getSalesCode());
                mesOrder.setStatus("30");
                List<MesOrder> mesOrderList = updateSaleStatusUtil.mesOrderService.selectMesOrderList(mesOrder);

                if (mesOrderList != null && mesOrderList.size() > 0){
                    for (MesOrder mo : mesOrderList){
                        BigDecimal planOutput = mo.getPlanOutput();
                        MesTask mesTask = new MesTask();
                        mesTask.setOrderCode(mo.getOrderCode());
                        List<MesTask> mesTaskList = updateSaleStatusUtil.mesTaskService.selectMesTaskList(mesTask);
                        if (mesTaskList != null && mesTaskList.size() > 0){
                            String overTime = mesTaskList.get(0).getOverTime();
                            BigDecimal realOutput = mesTaskList.get(0).getRealOutput();

                            //查询调拨单tvcode
                            List<Map<String,Object>> mapList = updateSaleStatusUtil.jdbcTemplate.queryForList("select cTVCode from mes_db_detail where MoCode = '" + erpOrder + "' and SortSeq = '" + sortSeq + "'");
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
                                        List<Map<String,Object>> recordList = updateSaleStatusUtil.jdbcTemplate.queryForList("select checkResult,cInvCode from mes_tb_record where checkResult = '合格' and DBD_bh = '" + cTVCode + "'");
                                        if (recordList != null && recordList.size() > 0){
                                            total = total.add(new BigDecimal(recordList.size()));
                                        }
                                    }
                                    //报工
                                    if (total.compareTo(new BigDecimal(0)) == 1){
                                        if (planOutput.compareTo(total) == 0){

                                        } else if (planOutput.compareTo(total) == 1){
                                            if (StringUtils.isEmpty(overTime)){


                                            } else {
                                                //计划产量>实际产量

                                                if (total.compareTo(realOutput) == 0){
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"5",salesCode};
                                                    ssList.add(obj);
                                                    updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                } else {
                                                    List<Object[]> ssList=new ArrayList<>();
                                                    Object[] obj = {"2",salesCode};
                                                    ssList.add(obj);
                                                    updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                                }

                                            }
                                        }
                                    } else if (total.compareTo(new BigDecimal(0)) == 0){
                                        if (StringUtils.isEmpty(overTime)){
                                            if (total.compareTo(realOutput) == 0){
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"5",salesCode};
                                                ssList.add(obj);
                                                updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
                                            } else {
                                                List<Object[]> ssList=new ArrayList<>();
                                                Object[] obj = {"2",salesCode};
                                                ssList.add(obj);
                                                updateSaleStatusUtil.jdbcTemplate.batchUpdate("update mes_sales set status = ? where sales_code = ? ",ssList);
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



    }

}
