package com.ruoyi.mes.nenghao.controller;


import com.ruoyi.mes.nenghao.domain.NengHao;
import com.ruoyi.mes.nenghao.service.NengHaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping({"/nenghao"})
public class NengHaoController {
    @Autowired
    private NengHaoService nengHaoService;

    public NengHaoController() {
    }

    @RequestMapping({"/list"})
    @ResponseBody
    public List<NengHao> getAllList(String mes_code) {
        List<NengHao> list = this.nengHaoService.getAllList(mes_code);
        return list;
    }

    @RequestMapping({"/listTime"})
    @ResponseBody
    public List<NengHao> getAllListTime(String mes_code, String StartTime, String EndTime) {
        List<NengHao> list = this.nengHaoService.getAllListTime(mes_code, StartTime, EndTime);
        return list;
    }


    //A012,A011
    //A035,A034

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @RequestMapping("/getPart1")
    @ResponseBody
    public List<Map<String,Object>> getPart1(){
        List<Map<String,Object>> list = new ArrayList<>();

        String sql1 = " SELECT update_time,field_name, field_value " +
                " FROM mes_collect_other " +
                " WHERE update_time BETWEEN DATE_FORMAT(NOW(), '%Y-%m-01') AND LAST_DAY(NOW()) " +
                " and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ";
        //Map<String,Object> body1 = jdbcTemplate.queryForMap(sql1);//当月最新电能数据

        String sql2 = " SELECT update_time,field_name, field_value " +
                " FROM mes_collect_other " +
                " WHERE update_time BETWEEN DATE_FORMAT(DATE_SUB(NOW(), INTERVAL 1 MONTH), '%Y-%m-01') AND LAST_DAY(DATE_SUB(NOW(), INTERVAL 1 MONTH)) " +
                " and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ";

        Map<String,Object> body1 = null;
        Map<String,Object> body2 = null;
        try {
            body1 = jdbcTemplate.queryForMap(sql1);//当月最新电能数据
            body2 = jdbcTemplate.queryForMap(sql2);//当月最新电能数据
        }catch (EmptyResultDataAccessException e){

        }


        Map<String,Object> map1 = new HashMap<>();
        if (body1 != null && body2 != null){
            String value1 = body1.get("field_value").toString();
            String value2 = body2.get("field_value").toString();
            BigDecimal val = new BigDecimal(value1).subtract(new BigDecimal(value2));//当月消耗电能
            map1.put("monthEnergy",val.toString());

        } else if (body2 == null && body1 != null){
            String sql3 = " SELECT update_time,field_name, field_value " +
                    " FROM mes_collect_other " +
                    " WHERE update_time BETWEEN DATE_FORMAT(NOW(), '%Y-%m-01') AND LAST_DAY(NOW()) " +
                    " and mes_code = 'A012' and field_id = 'A1' order by update_time asc limit 1 ";
            List<Map<String,Object>> mapList = jdbcTemplate.queryForList(sql3);
            String value1 = "";
            if (mapList != null && mapList.size() > 0){
                value1 = mapList.get(0).get("field_value") + "";
            }
            String value2 = body1.get("field_value") + "";
            BigDecimal val = new BigDecimal(value2).subtract(new BigDecimal(value1));
            map1.put("monthEnergy",val.toString());
        } else {
            map1.put("monthEnergy","0");
        }
        list.add(map1);



        String sql3 = " SELECT update_time,field_name, field_value " +
                " FROM mes_collect_other " +
                " WHERE update_time  BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') " +
                " and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ";
        Map<String,Object> body3 = null;//当天最新电能数据


        String sql4 = " SELECT update_time,field_name, field_value " +
                " FROM mes_collect_other " +
                " WHERE update_time BETWEEN  DATE_SUB(CURDATE(), INTERVAL 1 DAY) AND CURDATE() " +
                " and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ";
        Map<String,Object> body4 = null;//昨天最新电能数据


        String sql5 = " SELECT update_time,field_name, field_value " +
                " FROM mes_collect_other " +
                " WHERE update_time BETWEEN  DATE_SUB(CURDATE(), INTERVAL 2 DAY) AND DATE_SUB(CURDATE(), INTERVAL 1 DAY) " +
                " and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ";
        Map<String,Object> body5 = null;//前天最新电能数据


        try {
            body3 = jdbcTemplate.queryForMap(sql3);
            body4 = jdbcTemplate.queryForMap(sql4);
            body5 = jdbcTemplate.queryForMap(sql5);
        }catch (EmptyResultDataAccessException e){

        }


        //今日用电
        Map<String,Object> map2 = new HashMap<>();
        if (body3 != null && body4 != null){
            String value3 = body3.get("field_value").toString();
            String value4 = body4.get("field_value").toString();
            BigDecimal val = new BigDecimal(value3).subtract(new BigDecimal(value4));//当天消耗电能
            map2.put("todayEnergy",val.toString());
        } else if (body3 != null && body4 == null){
            String time = body3.get("update_time").toString();
            body4 = jdbcTemplate.queryForMap(" SELECT update_time,field_name, field_value FROM mes_collect_other WHERE update_time < '" + time + "' and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ");
            if (body4 != null){
                String value3 = body3.get("field_value").toString();
                String value4 = body4.get("field_value").toString();
                BigDecimal val = new BigDecimal(value3).subtract(new BigDecimal(value4));//当天消耗电能
                map2.put("todayEnergy",val.toString());
            } else {
                map2.put("todayEnergy",body3.get("field_value").toString());
            }

        } else {
            map2.put("todayEnergy","0");
        }
        list.add(map2);


        //昨日用电
        Map<String,Object> map3 = new HashMap<>();
        if (body4 != null && body5 != null){
            String value4 = body4.get("field_value").toString();
            String value5 = body5.get("field_value").toString();
            BigDecimal val = new BigDecimal(value4).subtract(new BigDecimal(value5));//当天消耗电能
            map3.put("yestodayEnergy",val.toString());
        } else if (body4 != null && body5 == null){
            String time = body4.get("update_time").toString();
            body5 = jdbcTemplate.queryForMap(" SELECT update_time,field_name, field_value FROM mes_collect_other WHERE update_time < '" + time + "' and mes_code = 'A012' and field_id = 'A1' order by update_time desc limit 1 ");
            if (body5 != null){
                String value4 = body4.get("field_value").toString();
                String value5 = body5.get("field_value").toString();
                BigDecimal val = new BigDecimal(value4).subtract(new BigDecimal(value5));//当天消耗电能
                map3.put("todayEnergy",val.toString());
            } else {
                map3.put("todayEnergy",body4.get("field_value").toString());
            }
        } else {
            map3.put("yestodayEnergy","0");
        }
        list.add(map3);


        return list;
    }



    @RequestMapping("/getPart2")
    @ResponseBody
    public List<Map<String,Object>> getPart2(){
        List<Map<String,Object>> resList = new ArrayList<>();

        String sql1 = " SELECT MAX(field_value) as field_value, HOUR(update_time) AS hour,'todayEnergy' as 'name' " +
                " FROM mes_collect_other " +
                " WHERE update_time  BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') and mes_code = 'A012' and field_id = 'A1' " +
                " GROUP BY HOUR(update_time) ";
        List<Map<String,Object>> list1 = jdbcTemplate.queryForList(sql1);//今日每小时电量


        String sql2 = " SELECT MAX(field_value) as field_value, HOUR(update_time) AS hour,'yestodayEnergy' as 'name'  " +
                " FROM mes_collect_other " +
                " WHERE update_time BETWEEN DATE_SUB(CURDATE(), INTERVAL 1 DAY) AND CURDATE() and mes_code = 'A012' and field_id = 'A1' " +
                " GROUP BY HOUR(update_time) ";
        List<Map<String,Object>> list2 = jdbcTemplate.queryForList(sql2);//昨日每小时电量


        String sql3 = " SELECT MAX(field_value) as field_value, HOUR(update_time) AS hour,'todayTemperature' as 'name' " +
                " FROM mes_collect_other " +
                " WHERE update_time  BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') and mes_code = 'A011' and field_id = 'A1' " +
                " GROUP BY HOUR(update_time)  ";
        List<Map<String,Object>> list3 = jdbcTemplate.queryForList(sql3);//今天温度
        resList.addAll(list1);
        resList.addAll(list2);
        resList.addAll(list3);
        return resList;

    }



    @RequestMapping("/getPart3")
    @ResponseBody
    public List<Map<String,Object>> getPart3(){
        String sql = " SELECT MAX(field_value) as field_value, DATE_FORMAT(update_time, '%Y-%m-%d') AS 'date' " +
                " FROM mes_collect_other " +
                " WHERE YEARWEEK(date_format(update_time,'%Y-%m-%d'),1) = YEARWEEK(now(),1) and mes_code = 'A012' and field_id = 'A1' " +
                " GROUP BY DAY(update_time),date ";

        return jdbcTemplate.queryForList(sql);

    }



    @RequestMapping("/getPart4")
    @ResponseBody
    public List<Map<String,Object>> getPart4(){
        String sql = " SELECT HOUR(update_time) as hour,MAX(field_value) as field_value,field_id,field_name FROM mes_collect_other " +
                " WHERE update_time  BETWEEN CONCAT(CURDATE(),' 00:00:00') AND CONCAT(CURDATE(),' 23:59:59') and mes_code = 'A012' and field_id in ('A5','A6','A7') " +
                " GROUP BY HOUR(update_time),field_id,field_name ";
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        /*if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                String hour = map.get("hour").toString();
                String field_value = map.get("field_value").toString();
                BigDecimal num = new BigDecimal(field_value);
                for (Map<String,Object> map2 : list){
                    String hour2 = map2.get("hour").toString();
                    String field_value2 = map2.get("field_value").toString();
                    if (hour2.equals(hour)){
                        num.add(new BigDecimal(field_value2));
                    }
                }
                map.put("total",num.toString());
            }
        }*/

        return list;
    }


}
