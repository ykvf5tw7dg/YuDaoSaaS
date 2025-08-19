package com.ruoyi.mes.common.rest;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/tongji/equ")
public class EquTongJi {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping("/dianliang")
    @ResponseBody
    public TableDataInfo getEquList(String month) {
        if(StringUtils.isEmpty(month)){
            month= DateUtils.getDate().substring(0,7);
        }
        List<Map<String,Object>> mapList = new ArrayList<>();

        //设备编码
        String equCode="A003";
        List<Map<String, Object>> equList = jdbcTemplate.queryForList("select equ_name from mes_equipment where equ_code='"+equCode+"' limit 1");
        if (equList.size()>0) {
            //int nowYear=Integer.parseInt(month.substring(2,4),10);
            String table="mes_collect_base_hour_"+month.substring(2,4);
            if(existsTable(table)){
                Map<String, Object> equMap=equList.get(0);
                String equName=equMap.get("equ_name").toString();
                //float firstValue=0F;
                /*
                int intMonth=Integer.parseInt(month.substring(5,7),10);
                if(intMonth==1){
                    //去年的表
                    String tableOld="mes_collect_base_hour_"+(nowYear-1);
                    if(existsTable(tableOld)){
                        //去年的最后一条
                        tmpList = jdbcTemplate.queryForList("select remark from "+tableOld+" where mes_code='"+equCode+"' order by update_time desc limit 1");
                    }
                }else{
                    String upTime=month.substring(2,5)+String.format("%02d",intMonth-1);
                    //上个月最后一条
                    tmpList = jdbcTemplate.queryForList("select remark from "+table+" where mes_code='"+equCode+"' and update_time like '20"+upTime+"%' order by update_time desc limit 1");
                }
                if(tmpList.size()>0){
                    Object A7=tmpList.get(0).get("A7");
                    if(StringUtils.isNotNull(A7)){
                        if(StringUtils.isNotEmpty(A7.toString())){
                            firstValue=Float.parseFloat(A7.toString());
                        }
                    }
                }*/
                String SQL = "SELECT a.remark FROM " + table + " a WHERE a.id IN ( SELECT b.tid FROM ( SELECT max(id) AS tid, SUBSTR( update_time, 1, 10 ) AS time FROM " + table + " WHERE mes_code = '"+equCode+"' AND update_time LIKE '" + month + "%' GROUP BY time ) b)";
                List<Map<String, Object>> list = jdbcTemplate.queryForList(SQL);

                int intM=0;
                float preValue=0F;
                for (Map<String, Object> map : list) {
                    JSONObject jsonObject = JSONObject.parseObject(map.get("remark").toString());
                    Map<String, Object> mapObj = new HashMap<>();
                    mapObj.put("equName",equName);
                    mapObj.put("updateTime",jsonObject.getString("updateTime"));
                    float curValue=0F;
                    if(StringUtils.isNotEmpty(jsonObject.getString("A7")) ){
                        curValue = Float.parseFloat(jsonObject.getString("A7"));
                    }
                    //System.out.println("cur="+jsonObject.getString("A7"));
                    String upTime = jsonObject.getString("updateTime").substring(0,10);
                    float ftNum=0F;
                    if(intM==0){
                        if(curValue>0){
                            List<Map<String, Object>> tmpList = jdbcTemplate.queryForList("select remark from "+table+" where mes_code='"+equCode+"' and update_time like '"+upTime+"%' order by update_time asc limit 1");
                            if(tmpList.size()>0){
                                JSONObject json = JSONObject.parseObject(tmpList.get(0).get("remark").toString());
                                //System.out.println("first="+json.get("A7").toString());
                                if(StringUtils.isNotEmpty(json.get("A7").toString())){
                                    preValue=Float.parseFloat(json.get("A7").toString());
                                }else{
                                    preValue=0F;
                                }
                            }
                            ftNum=curValue-preValue;
                        }
                    }else{
                        if(curValue>0){
                            ftNum=curValue-preValue;
                        }
                    }
                    preValue=curValue;
                    mapObj.put("fieldValue",String.format("%.2f",ftNum));
                    mapList.add(mapObj);
                    intM++;
                }
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(mapList);
        rspData.setTotal(mapList.size());
        return rspData;
    }

    public boolean existsTable(String tableName) {
        try {
            String isTableSql = "SELECT COUNT(*) as count FROM "+tableName;
            Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public static void main(String[] args) {
        List<Map<String,Object>> mapList = new ArrayList<>();
        System.out.println(mapList.size());
        System.out.println("2022-07".substring(2,4));
        System.out.println("2022-07".substring(5,7));
        System.out.println("2022-01".indexOf("01",4));
        System.out.println(DateUtils.getDate().substring(0,7));
        System.out.println(String.format("%02d",1));
    }
}
