package com.ruoyi.mes.shengchan;


import com.fasterxml.jackson.databind.node.BigIntegerNode;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mes/shengchan")
public class ShengChanController {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    //生产中间区域
    @RequestMapping("/getMiddleArea")
    public Map<String,Object> getMiddleArea(){
        Map<String,Object> map = new HashMap<>();
        //本月生产工单条数
        Map<String,Object> body1 = jdbcTemplate.queryForMap(" select count(1) as 'orderNum' from mes_sales WHERE MONTH(create_time) = MONTH(NOW()) ");
        //本月完成生产工单条数
        Map<String,Object> body2 = jdbcTemplate.queryForMap(" select count(1) as 'orderNumComplete' from mes_sales where status = '3' and MONTH(update_time) = MONTH(NOW()) ");
        //本月计划数
        Map<String,Object> body3 = jdbcTemplate.queryForMap(" select count(1) as 'planNum' from mes_plan where MONTH(create_time) = MONTH(NOW()) ");
        //今日员工数
        Map<String,Object> body4 = jdbcTemplate.queryForMap(" select count(DISTINCT craft_code) as 'workerNum' from mes_task where to_days(create_time) = to_days(NOW()) ");
        //今日完成任务
        Map<String,Object> body5 = jdbcTemplate.queryForMap(" select count(1) as 'taskNumComplete' from mes_task where status = '4' and update_time BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");
        //今日加工任务
        Map<String,Object> body6 = jdbcTemplate.queryForMap(" select count(1) as 'taskNum' from mes_task where update_time BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");

        //今日完成数
        Map<String,Object> body7 = jdbcTemplate.queryForMap(" select count(1) as 'taskLogNum' from mes_tb_record where recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");

        //今日不良数
        Map<String,Object> body8 = jdbcTemplate.queryForMap(" select count(1) as 'wasteNum' from mes_tb_record where checkResult = '不合格' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");

        //不良率
        String res = "";
        BigDecimal a = new BigDecimal(body7.get("taskLogNum").toString());
        BigDecimal b = new BigDecimal(body8.get("wasteNum").toString());
        if (b.compareTo(new BigDecimal(0)) == 0){
            res = "0%";
        } else {
            res = b.divide(a,4,RoundingMode.HALF_UP).multiply(new BigDecimal(100)).toString().substring(0,4) + "%";
        }


        //待检数量
        //Map<String,Object> body9 = jdbcTemplate.queryForMap(" select count(1) as 'uncheckNum' from mes_tb_record  where checkResult = '' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");
        Map<String,Object> body9 = jdbcTemplate.queryForMap(" select count(1) as 'a' from mes_offline where offlineTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");
        Map<String,Object> body100 = jdbcTemplate.queryForMap(" select count(1) as 'b' from mes_offline e inner join mes_tb_record d on e.product_xh = d.productNum where e.offlineTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");
        BigDecimal uncheckNum = new BigDecimal(0);
        if (body9 != null && body100 !=null){
            uncheckNum = new BigDecimal(body9.get("a")+"").subtract(new BigDecimal(body100.get("b")+""));
        }

        //已检数量
        Map<String,Object> body10 = jdbcTemplate.queryForMap(" select count(1) as 'checkNum' from mes_tb_record where checkResult != '' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");


        //合格数
        Map<String,Object> body11 = jdbcTemplate.queryForMap(" select count(1) as 'passNum' from mes_tb_record where checkResult = '合格' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ");


        map.put("orderNum",body1.get("orderNum")+"");
        map.put("orderNumComplete",body2.get("orderNumComplete")+"");
        map.put("planNum",body3.get("planNum")+"");
        map.put("workerNum",body4.get("workerNum")+"");
        map.put("taskNumComplete",body5.get("taskNumComplete")+"");
        map.put("taskNum",body6.get("taskNum")+"");
        map.put("taskLogNum",body7.get("taskLogNum")+"");
        map.put("wasteNum",body8.get("wasteNum")+"");
        map.put("res",res);


        map.put("uncheckNum",uncheckNum);
        map.put("checkNum",body10.get("checkNum")+"");
        map.put("passNum",body11.get("passNum")+"");

        return map;
    }


    //实时报工
    @RequestMapping("/getTaskList")
    public List<Map<String,Object>> getTaskList(){
        /*String sql = " select DATE_FORMAT(update_time,'%Y-%m-%d') as 'updateTime',station as 'workerName','生产汇报' as 'type', " +
                " material as 'materialName',real_output as 'realOutput' from mes_task order by update_time desc limit 300 ";*/

        /*String sql2 = "select t.craft as 'workerName',IFNULL(SUM(k.real_output), 0) as 'realOutput' from mes_craft t " +
                " left join mes_task k on t.station = k.station " +
                " where k.update_time BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') " +
                " GROUP BY t.craft ";*/
        String sql2 = " select craft as 'workerName', station from mes_craft ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql2);
        if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                String sql3 = " select SUM(real_output) as 'realOutput' from mes_task " +
                        " where update_time BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') and station = '" + map.get("station") +"' group by station ";
                List<Map<String,Object>> list3 = jdbcTemplate.queryForList(sql3);
                if (list3 !=null && list3.size() > 0){
                    map.put("realOutput",list3.get(0).get("realOutput"));
                } else {
                    map.put("realOutput",0);
                }
            }
        }
        return list;
    }



    //工单进度
    @RequestMapping("/getOrderList")
    public List<Map<String,Object>> getOrderList(){
        /*String sql = " select order_code as 'orderCode', material as 'materialName', plan_output as 'planOutput', " +
                " real_output as 'realOutput', status as 'status' from mes_task order by update_time desc limit 50 ";*/
        String sql = " select s.erp_order as 'orderCode',s.sort_seq as 'sortSeq',IFNULL(s.customer,'') as 'customer', " +
                " m.chanping_code as 'chanpingCode', m.material_name as 'materialName', m.sales_num as 'planOutput', " +
                " o.order_code as 'param', s.status as 'status', m.invadd_code as 'invaddCode' " +
                " from mes_sales s " +
                " left join mes_sales_material m on s.sales_code = m.sales_id " +
                " left join mes_order o on s.sales_code = o.sales_codes " +
                " where m.pid is null and s.status != '3' " +
                " order by s.status desc limit 200 ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                String param = map.get("param")+"";
                if (StringUtils.isNotEmpty(param)){
                    List<Map<String,Object>> mapList = jdbcTemplate.queryForList(" select real_output as 'realOutput' from mes_task where order_code= '" + param + "'");
                    if (mapList != null && mapList.size() > 0){
                        map.put("realOutput",mapList.get(0).get("realOutput"));
                    }
                }
                String chanpingCode = map.get("chanpingCode") + "";
                String invaddCode = map.get("invaddCode") + "";
                try {
                    Map<String,Object> body1 = jdbcTemplate.queryForMap(" select count(1) as 'totalNum' from mes_tb_record where cInvCode = '" + chanpingCode + "'" + " and cInvAddCode = '" + invaddCode + "'");
                    map.put("totalNum",body1.get("totalNum"));
                    Map<String,Object> body2 = jdbcTemplate.queryForMap(" select count(1) as 'checkNum' from mes_tb_record where checkResult != '' and cInvCode = '" + chanpingCode + "'" + " and cInvAddCode = '" + invaddCode + "'");
                    map.put("checkNum",body2.get("checkNum"));
                    Map<String,Object> body3 = jdbcTemplate.queryForMap(" select count(1) as 'unPassNum' from mes_tb_record where checkResult = '不合格' and cInvCode = '" + chanpingCode + "'" + " and cInvAddCode = '" + invaddCode + "'");
                    map.put("unPassNum",body3.get("unPassNum"));
                } catch (EmptyResultDataAccessException e){

                }
            }
        }

        return list;
    }



    //实时产量统计
    @RequestMapping("/getTimeProduction")
    public List<Map<String,Object>> getTimeProduction(){
        //String sql = " select station, real_output as 'realOutput' from mes_task where to_days(create_time) = to_days(NOW()) ";
        String sql = " select count(1) as qty,status from mes_sales where DATE_FORMAT(create_time,'%Y-%m') = DATE_FORMAT(NOW(),'%Y-%m') group by status ";
        return jdbcTemplate.queryForList(sql);
    }



    //下线成品数量
    @RequestMapping("/getFinishNum")
    public List<Map<String,Object>> getFinishNum(){
        String sql = " select count(cInvName) as qty,cInvName from mes_tb_record where recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') group by cInvName ";

        return jdbcTemplate.queryForList(sql);
    }


    //实时不良率统计
    @RequestMapping("/getUnqualifiedPercent")
    public List<Map<String,Object>> getUnqualifiedPercent(){
        String sql1 = " select count(checkResult) as qty,checkResult,recordDate from mes_tb_record where checkResult = '合格' group by checkResult,recordDate order by recordDate desc  ";
        String sql2 = " select count(checkResult) as qty,checkResult,recordDate from mes_tb_record where checkResult = '不合格' group by checkResult,recordDate order by recordDate desc  ";
        List<Map<String,Object>> list1 =jdbcTemplate.queryForList(sql1);
        List<Map<String,Object>> list2 =jdbcTemplate.queryForList(sql2);
        List<Map<String,Object>> resList = new ArrayList<>();
        for (Map<String,Object> map1 : list1){
            String recordDate1 = map1.get("recordDate").toString();
            String qty1 = map1.get("qty").toString();
            for (Map<String,Object> map2 : list2){
                String recordDate2 = map2.get("recordDate").toString();
                String qty2 = map2.get("qty").toString();
                if (recordDate1.equals(recordDate2)){
                    Map<String,Object> body = new HashMap<>();
                    BigDecimal total = new BigDecimal(qty1).add(new BigDecimal(qty2));
                    if (total.compareTo(new BigDecimal(0)) == 0){
                        body.put("recordDate",recordDate2);
                        body.put("res","0%");
                    } else {
                        body.put("recordDate",recordDate2);
                        body.put("res",new BigDecimal(qty2).divide(total,4, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).toString().substring(0,4) + "%");
                    }
                    resList.add(body);
                }
            }
        }

        return resList;
    }



    //不良原因统计
    @RequestMapping("/getUnqualifiedReason")
    public List<Map<String,Object>> getUnqualifiedReason(){
        String sql1 = " select count(faultDescription) as qty,faultDescription from mes_tb_record where checkResult = '不合格' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') group by faultDescription ";
        String sql2 = " select count(1) as qty from mes_tb_record where checkResult = '不合格' and recordTime BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql1);
        Map<String,Object> body = jdbcTemplate.queryForMap(sql2);
        String total = body.get("qty").toString();
        List<Map<String,Object>> resList = new ArrayList<>();
        if (!total.equals("0")){
            if (list != null && list.size() > 0){
                for (Map<String,Object> map : list){
                    Map<String,Object> m = new HashMap<>();
                    String qty = map.get("qty").toString();
                    String res = new BigDecimal(qty)
                                .divide(new BigDecimal(total),4, BigDecimal.ROUND_HALF_EVEN)
                                .multiply(new BigDecimal(100)).stripTrailingZeros().toPlainString() + "%";
                    m.put("faultDescription",map.get("faultDescription").toString());
                    m.put("res",res);
                    resList.add(m);
                }
            }
        } else {
            Map<String,Object> m = new HashMap<>();
            m.put("faultDescription","无不良原因");
            m.put("res","0%");
            resList.add(m);
        }

        return resList;
    }



    //月度统计
    @RequestMapping("/selectMonthList")
    public List<Map<String,Object>> selectMonthList(){
        String sql = " select DATE_FORMAT(CloseTime,'%Y-%m') months,sum(QualifiedInQty) qty,InvCode " +
                " from mes_sales_qty where DATE_FORMAT(CloseTime,'%Y-%m') = DATE_FORMAT(NOW(),'%Y-%m') " +
                " group by months,InvCode ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                String sql2 = " select l.material_name,IFNULL(l.invadd_code,'') as 'cInvAddCode' from mes_material_haoyue h " +
                        " LEFT JOIN mes_material l on h.material_id = l.id where h.haoyue_id = '" + map.get("InvCode") +"'";
                if (map.get("InvCode") != null){
                    List<Map<String,Object>> list2 = jdbcTemplate.queryForList(sql2);
                    if (list2 != null && list2.size() > 0){
                        map.put("materialName",list2.get(0).get("material_name"));
                        map.put("cInvAddCode",list2.get(0).get("cInvAddCode"));
                    } else {
                        map.put("materialName","");
                        map.put("cInvAddCode","");
                    }
                    /*String sql3 = " select cInvAddCode from mes_tb_record where cInvCode= '" + map.get("InvCode") + "'" + " and DATE_FORMAT(recordTime,'%Y-%m') = '" + map.get("months") + "' order by recordTime desc ";
                    List<Map<String,Object>> list3 = jdbcTemplate.queryForList(sql3);
                    if (list3 != null && list3.size() > 0){
                        map.put("cInvAddCode",list3.get(0).get("cInvAddCode"));
                    } else {
                        map.put("cInvAddCode","");
                    }*/
                }
            }
        }
        return list;
    }





    //年度统计
    @RequestMapping("/selectYearList")
    public List<Map<String,Object>> selectYearList(){
        String sql = " select DATE_FORMAT(CloseTime,'%Y') years,sum(QualifiedInQty) qty,InvCode from mes_sales_qty group by years,InvCode ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                String sql2 = " select l.material_name,IFNULL(l.invadd_code,'') as 'cInvAddCode' from mes_material_haoyue h " +
                        " LEFT JOIN mes_material l on h.material_id = l.id where h.haoyue_id = '" + map.get("InvCode") +"'";
                if (map.get("InvCode") != null){
                    List<Map<String,Object>> list2 = jdbcTemplate.queryForList(sql2);
                    if (list2 != null && list2.size() > 0){
                        map.put("materialName",list2.get(0).get("material_name"));
                        map.put("cInvAddCode",list2.get(0).get("cInvAddCode"));
                    } else {
                        map.put("materialName","");
                        map.put("cInvAddCode","");
                    }
                    /*String sql3 = " select cInvAddCode from mes_tb_record where cInvCode= '" + map.get("InvCode") + "'" + " and DATE_FORMAT(recordTime,'%Y') = '" + map.get("years") + "' order by recordTime desc ";
                    List<Map<String,Object>> list3 = jdbcTemplate.queryForList(sql3);
                    if (list3 != null && list3.size() > 0){
                        map.put("cInvAddCode",list3.get(0).get("cInvAddCode"));
                    } else {
                        map.put("cInvAddCode","");
                    }*/
                }
            }
        }
        return list;
    }






}
