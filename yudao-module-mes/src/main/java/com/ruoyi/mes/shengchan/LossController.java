package com.ruoyi.mes.shengchan;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.task.domain.GswTask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/mes/loss")
public class LossController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

//左侧
    @RequestMapping("/selectEquStatus")
    public List<Map<String,Object>> selectEquStatus(){
        //status 0离线，1运行，2待机，3故障
        String sql = "select status,count(status) as 'quantity' from mes_equipment group by status ";
        return jdbcTemplate.queryForList(sql);
    }


    @RequestMapping("/selectEquQuantity")
    public List<Map<String,Object>> selectEquQuantity(){
        String sql = "select equ_name,count(equ_code) as 'quantity' from mes_equipment group by equ_name ";
        return jdbcTemplate.queryForList(sql);
    }


//中间
    @RequestMapping("/selectLineList")
    public List<Map<String,Object>> selectLineList(){
        return jdbcTemplate.queryForList("select dept_id as 'lineId',dept_name as 'lineName' from mes_factory where parent_id != 0");
    }



    @RequestMapping("/selectEquByLineName")
    public List<Map<String,Object>> selectEquByLineName(@RequestParam String lineName){
        List<Map<String,Object>> list = new ArrayList<>();
        if (StringUtils.isNotEmpty(lineName)){
            try {
                //lineName = URLEncoder.encode(lineName, "utf-8");
                String sql = "select equ_code,equ_name,status from mes_equipment where equ_location = '" + lineName + "'";
                list = jdbcTemplate.queryForList(sql);
                if (list != null && list.size() > 0){
                    for (Map<String,Object> map : list) {
                        String equ_name = map.get("equ_name")+"";
                        if (equ_name.indexOf("制管") != -1){
                            map.put("type",0);
                        } else if (equ_name.indexOf("注肩") != -1){
                            map.put("type",1);
                        } else if (equ_name.indexOf("旋盖") != -1){
                            map.put("type",2);
                        } else if (equ_name.indexOf("拧盖") != -1){
                            map.put("type",2);
                        }
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        } else {
            Map<String,Object> map = new HashMap<>();
            map.put("msg","参数产线名称为空");
            list.add(map);
        }
        return list;
    }



    @RequestMapping("/selectTaskList")
    public List<Map<String,Object>> selectTaskList(@RequestParam String lineName){
        List<Map<String,Object>> list = new ArrayList<>();
        if (StringUtils.isNotEmpty(lineName)){
            try {
                //lineName = URLEncoder.encode(lineName, "utf-8");
                String sql = " select t.customer,SUM(t.plan_output) as 'plan_output',t.real_output, " +
                        " t.material as 'product_name','装箱' as 'craft',t.loss,t.sale_order_code, " +
                        " t.status,t.line_name,t.line_id,t.sale_order_status,t.start_time,t.end_time,s.pre_num " +
                        " from mes_task t " +
                        " left join mes_sales s on s.sale_order_code = t.sale_order_code " +
                        " where t.craft = '装箱' and t.line_name = '" + lineName + "'" +
                        " GROUP BY t.customer,t.material,t.loss,t.sale_order_code,t.status, " +
                        " t.line_name,t.real_output,t.line_id,t.sale_order_status,t.start_time,t.end_time,s.pre_num  " +
                        " order by t.line_name asc,t.status asc ";
                list = jdbcTemplate.queryForList(sql);

                if (list != null && list.size() > 0){
                    int m = 1;
                    for (Map<String,Object> body : list){
                        if (body.get("sale_order_status").toString().equals("2")){
                            List<Map<String,Object>> mapList =
                                    jdbcTemplate.queryForList("select equ_code from mes_equipment where equ_location_code = '" + body.get("line_id") + "'");
                            if (mapList != null){
                                List<String> resList = new ArrayList<>();
                                for (Map<String,Object> map : mapList){
                                    String res = ""+map.get("equ_code");
                                    resList.add(res);
                                }
                                log.info(m + "==============");
                                log.info(resList.toString());
                                m++;
                                String startTime = body.get("start_time").toString().substring(0,16);//2024-01-12 18:18:18
                                String endTime = body.get("end_time").toString().substring(0,16);
                                log.info(startTime + "------开始结束时间---------" + endTime);
                                String temp= body.get("pre_num") + "";
                                BigDecimal preNum = BigDecimal.ZERO;
                                if (StringUtils.isNotEmpty(temp)){
                                    preNum = preNum.add(new BigDecimal(temp));
                                } else {
                                    preNum = preNum.add(new BigDecimal(body.get("plan_output") + ""));
                                }
                                if (resList.contains("A001")){
                                    log.info("A001");
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A001' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A002' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A001' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A002' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time desc ");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res);
                                    }

                                } else if (resList.contains("A003")){
                                    log.info("A003");
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A003' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A004' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A003' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A004' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time desc ");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res);
                                        log.info("A003====gxsh1=====" + start);
                                        log.info("A003====gxsh2=====" + res);
                                    }
                                } else if (resList.contains("A005")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A005' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A006' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A005' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A006' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time desc ");
                                    if (lists1!=null && lists2!=null && liste1!=null && liste2!=null){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res);
                                    }
                                } else if (resList.contains("A007")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A007' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A008' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A007' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A008' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time desc ");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res);
                                    }
                                } else if (resList.contains("A009")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A009' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A010' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> lists3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A011' and field_id = 'produceNum' and update_time like '"+startTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A009' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A010' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    List<Map<String,Object>> liste3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A011' and field_id = 'produceNum' and update_time like '"+endTime+"%' order by update_time asc ");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty() && !lists3.isEmpty() && !liste3.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal e = new BigDecimal(lists3.get(0).get("field_value")+"");
                                        BigDecimal f = new BigDecimal(liste3.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal a3 = f.subtract(e);
                                        BigDecimal res1 = a1.subtract(a2);
                                        BigDecimal res2 = a2.subtract(a3);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                        body.put("gxsh3",res2);
                                    }
                                } else if (resList.contains("A012")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A012' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A013' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A014' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists4 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A015' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists5 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A016' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A012' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A013' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A014' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste4 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A015' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste5 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A016' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty() && !lists3.isEmpty() && !liste3.isEmpty()
                                            && !lists4.isEmpty() && !liste4.isEmpty() && !lists5.isEmpty() && !liste5.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal e = new BigDecimal(lists3.get(0).get("field_value")+"");
                                        BigDecimal f = new BigDecimal(liste3.get(0).get("field_value")+"");
                                        BigDecimal g = new BigDecimal(lists4.get(0).get("field_value")+"");
                                        BigDecimal h = new BigDecimal(liste4.get(0).get("field_value")+"");
                                        BigDecimal i = new BigDecimal(lists5.get(0).get("field_value")+"");
                                        BigDecimal j = new BigDecimal(liste5.get(0).get("field_value")+"");

                                        BigDecimal a1 = b.subtract(a);//12
                                        BigDecimal a2 = d.subtract(c);//13
                                        BigDecimal a3 = f.subtract(e);//14
                                        BigDecimal a4 = h.subtract(g);//15
                                        BigDecimal a5 = j.subtract(i);//16

                                        BigDecimal res1 = a1.subtract(a2).subtract(a4);
                                        BigDecimal res2 = a2.add(a4).subtract(a3).subtract(a5);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                        body.put("gxsh3",res2);
                                    }

                                } else if (resList.contains("A017")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A017' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A018' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A019' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A017' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A018' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A019' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    if (lists1!=null && lists2!=null && liste1!=null && liste2!=null && lists3!=null && liste3!=null){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal e = new BigDecimal(lists3.get(0).get("field_value")+"");
                                        BigDecimal f = new BigDecimal(liste3.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal a3 = f.subtract(e);
                                        BigDecimal res1 = a3.subtract(a2);
                                        BigDecimal res2 = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                        body.put("gxsh3",res2);
                                    }

                                } else if (resList.contains("A020")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A020' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A021' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A022' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A020' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A021' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste3 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A022' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty() && !lists3.isEmpty() && !liste3.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal e = new BigDecimal(lists3.get(0).get("field_value")+"");
                                        BigDecimal f = new BigDecimal(liste3.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal a3 = f.subtract(e);
                                        BigDecimal res1 = a1.subtract(a2);
                                        BigDecimal res2 = a2.subtract(a3);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                        body.put("gxsh3",res2);
                                    }
                                } else if (resList.contains("A023")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A023' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A024' and field_id = 'produceNum' and update_time like '"+startTime+"%'");

                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A023' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A024' and field_id = 'produceNum' and update_time like '"+endTime+"%'");

                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res1 = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                    }
                                } else if (resList.contains("A025")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A025' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A026' and field_id = 'produceNum' and update_time like '"+startTime+"%'");

                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A025' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A026' and field_id = 'produceNum' and update_time like '"+endTime+"%'");

                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res1 = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                    }
                                } else if (resList.contains("A027")){
                                    List<Map<String,Object>> lists1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A027' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                                    List<Map<String,Object>> lists2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A028' and field_id = 'produceNum' and update_time like '"+startTime+"%'");

                                    List<Map<String,Object>> liste1 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A027' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                                    List<Map<String,Object>> liste2 =
                                            jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A028' and field_id = 'produceNum' and update_time like '"+endTime+"%'");

                                    if (!lists1.isEmpty() && !lists2.isEmpty() && !liste1.isEmpty() && !liste2.isEmpty()){
                                        BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                        BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                        BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                        BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                        BigDecimal a1 = b.subtract(a);
                                        BigDecimal a2 = d.subtract(c);
                                        BigDecimal res1 = a2.subtract(a1);
                                        BigDecimal start = preNum.subtract(a1);
                                        body.put("gxsh1",start);
                                        body.put("gxsh2",res1);
                                    }
                                }
                            }
                        }
                    }
                }

            }catch (Exception e){
                e.printStackTrace();
            }
        } else {
            Map<String,Object> map = new HashMap<>();
            map.put("msg","参数产线名称为空");
            list.add(map);
        }

        return list;
    }



    @RequestMapping("/selectTaskList2")
    public List<Map<String,Object>> selectTaskList2(@RequestParam String lineName){
        List<Map<String,Object>> list = new ArrayList<>();
        String sql = " select t.customer,SUM(t.plan_output) as 'plan_output',t.real_output, " +
                " t.material as 'product_name','装箱' as 'craft',t.loss,t.sale_order_code, " +
                " t.status,t.line_name,t.line_id,t.sale_order_status,t.start_time,t.end_time,s.pre_num,s.material_list " +
                " from mes_task t " +
                " left join mes_sales s on s.sale_order_code = t.sale_order_code " +
                " where t.craft = '装箱' and t.line_name = '" + lineName + "'" +
                " GROUP BY t.customer,t.material,t.loss,t.sale_order_code,t.status, " +
                " t.line_name,t.real_output,t.line_id,t.sale_order_status,t.start_time,t.end_time,s.pre_num,s.material_list " +
                " order by t.status asc ";
        list = jdbcTemplate.queryForList(sql);
        if (list != null && list.size() > 0) {
            for (Map<String,Object> map : list) {
                String status = map.get("sale_order_status") + "";
                if (status.equals("2")) {
                    String saleOrderCode = map.get("sale_order_code")+"";
                    String preNum = map.get("pre_num")+"";
                    //String planOutput = map.get("plan_output") + "";
                    //String materialList = map.get("material_list") + "";
                    String sql2 = " select SUM(IFNULL(product_num1,0)) as 'productNum1',SUM(IFNULL(loss1,0)) AS 'gxsh2',SUM(IFNULL(loss2,0)) as 'gxsh3' from " +
                            " mes_task_record where sale_order_code = '" + saleOrderCode + "' and line_name = '" + lineName + "' " +
                            " group by sale_order_code,line_name ";
                    List<Map<String,Object>> mapList = jdbcTemplate.queryForList(sql2);
                    if (!mapList.isEmpty()){
                        BigDecimal productNum1 = new BigDecimal(mapList.get(0).get("productNum1")+"");
                        map.put("gxsh1",new BigDecimal(preNum).subtract(productNum1));
                        map.put("gxsh2",mapList.get(0).get("gxsh2"));
                        map.put("gxsh3",mapList.get(0).get("gxsh3"));
                    }

                    /*if (StringUtils.isNotEmpty(materialList)) {
                        List<JSONObject> objectList = JSON.parseArray(materialList,JSONObject.class);
                        if (objectList!= null && objectList.size() > 0){
                            for (JSONObject o : objectList) {
                                if (o.getBooleanValue("isParent") == true) {
                                    BigDecimal bili = new BigDecimal(planOutput).divide(o.getBigDecimal("salesNum"),2, RoundingMode.HALF_UP);
                                    map.put("gxsh1",bili.multiply(new BigDecimal(preNum)).subtract(new BigDecimal(planOutput)));
                                }
                            }
                        }
                    }*/

                }

            }
        }

        return list;
    }



//右侧
    @RequestMapping("/selectLineOrderList")
    public List<Map<String,Object>> selectLineOrderList(){
        String sql = " select f.dept_name as 'lineName',count(p.line_name) as 'quantity' " +
                " from mes_factory f " +
                " left join mes_plan p on f.dept_id = p.line_id " +
                " where f.parent_id != 0 " +
                " group by f.dept_name,f.dept_id " +
                " order by f.dept_id asc ";
        return jdbcTemplate.queryForList(sql);
    }



}
