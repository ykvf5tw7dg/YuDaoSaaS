package com.ruoyi.mes.timedtask;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.service.IEquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Component("mesTask")
public class MesTask {
    @Autowired
    private IEquipmentService equipmentMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private DictService dictService;

    @Value("${mes.collector.startTime}")
    private String startTime;

    @Value("${mes.collector.endTime}")
    private String endTime;

    //采集数据分析设备在线状态4
    public void dayStatistics(String today){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(StringUtils.isNotEmpty(today)){

        }else {
            today = DateUtils.getDate();
        }
        if(equipmentList.size()>0){
            for(Equipment equ:equipmentList){
                String sensorCode=equ.getSensorCode();
                //传感器不为空
                if(StringUtils.isNotEmpty(sensorCode)){
                    List<Map<String,Object>> maps=jdbcTemplate.queryForList("select status from mes_statistics_equ where equ_id='"+equ.getId()+"' and create_date = '"+today+"'");
                    System.out.println(equ.getEquName()+":"+sensorCode+"，统计情况:"+maps.size());
                    String status="0";
                    if(maps.size()==0) {
                        maps = jdbcTemplate.queryForList("select dl from mes_emqx where sub_device_id='" + sensorCode + "' and dy!='' and dl!='' and newtime >= '" + today + " 00:00:00' and newtime <= '" + today + " 23:59:59'");
                        System.out.println("电流1电压1:"+maps.size());
                        Object[] objects = new Object[4];
                        objects[0] = equ.getId();
                        objects[1] = today;
                        objects[2] = "0";
                        if (maps.size() > 0) {
                            objects[2] = "1";
                        } else {
                            maps = jdbcTemplate.queryForList("select dl from mes_emqx where sub_device_id='" + sensorCode + "' and dy!='' and dl='0' and newtime >= '" + today + " 00:00:00' and newtime <= '" + today + " 23:59:59'");
                            System.out.println("电流1电压0:"+maps.size());
                            if (maps.size() > 0) {
                                objects[2] = "2";
                            }
                        }
                        objects[3] = 0;
                        status=objects[2].toString();
                        jdbcTemplate.update("insert into mes_statistics_equ(equ_id,create_date,status,yield) values(?,?,?,?)", objects);
                    }else{

                    }
                    //只有设备在离线或运行状态才运行更新状态
                    if("0,1".indexOf(equ.getStatus())>-1) {
                        //更新设备的最终状态
                        jdbcTemplate.update("update mes_equipment set status='" + status + "' where id=" + equ.getId());
                    }
                }else{
                    //默认为离线
                    jdbcTemplate.update("insert into mes_statistics_equ(equ_id,create_date,status,yield) values(?,?,?,?)", new Object[]{equ.getId(),today,"0",0});
                }
                //
            }
        }
    }

    //智能采集数据分析设备在线状态
    public void dayStatics4Smart(String today){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(StringUtils.isNotEmpty(today)){

        }else {
            today = DateUtils.getDate();
        }
        if(equipmentList.size()>0) {
            String weekOfYear = weekOfYear(today);
            if (existsTable("mes_collect_base_" + weekOfYear)) {
                for (Equipment equ : equipmentList) {
                    String equCode=equ.getEquCode();
                    List<Map<String, Object>> maps = jdbcTemplate.queryForList("select * from mes_collect_base_" + weekOfYear + " where mes_code='" + equCode + "' and update_time like '" + today + "%' order by update_time desc limit 1");
                    if (maps.size() > 0) {
                        Map<String, Object> map0 = maps.get(0);
                        String updateTime = map0.get("update_time").toString();
                        if (StringUtils.isNotEmpty(updateTime)) {
                            //设备类型

                        }
                    }
                }
            }
        }
    }
    public void updateField(){
        Map<String,String> mapCode = (Map<String,String>) CacheUtils.get("mes_equ_code");
        //Map<String,String> mapCode=new HashMap<>();
        if (StringUtils.isNull(mapCode))
        {
            mapCode = new HashMap<>();
            List<Map<String,Object>> listEqu=jdbcTemplate.queryForList("select equ_code,group_name_code from mes_equipment where group_name_code!=''");
            if(listEqu.size()>0){
                for (Map<String,Object> equ:listEqu){
                    mapCode.put(equ.get("equ_code").toString(),equ.get("group_name_code").toString());
                }
                CacheUtils.put("mes_equ_code",mapCode);
            }
        }
        List<Map<String,Object>> list=jdbcTemplate.queryForList("select mes_code,field_name from mes_collect_other where isnull(field_id) limit 100000");
        if(list.size()>0){
            String sqlBase = "update mes_collect_other set field_id=? where mes_code=? and field_name=?";
            List<Object[]> oList=new ArrayList<>();
            for(Map<String,Object> map:list){
                String val=getValue(mapCode.get(map.get("mes_code").toString()),map.get("field_name").toString());
                Object[] objects = new Object[3];
                objects[0] = val;
                objects[1] = map.get("mes_code").toString();
                objects[2] = map.get("field_name").toString();
                oList.add(objects);
            }
            jdbcTemplate.update(sqlBase,oList);
        }
    }
    public String getValue(String dictType,String dictLabel){
        //System.out.println(dictType+":"+dictLabel);
        List<SelectDictData> dictDataList = dictService.getType(dictType);
        for (SelectDictData dict : dictDataList) {
            if(dict.getDictLabel().equals(dictLabel)){
                return dict.getDictValue();
            }
        }
        return "";
    }

    public void test(String today1){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(StringUtils.isNotEmpty(today1)){

        }else {
            today1 = DateUtils.getDate();
        }
        if(equipmentList.size()>0) {
            String[] arrDay=new String[]{
                    "2022-06-06",
                    "2022-06-07",
                    "2022-06-08",
                    "2022-06-09",
                    "2022-06-10",
                    "2022-06-11",
                    "2022-06-12",
                    "2022-06-13",
                    "2022-06-14",
                    "2022-06-15",
                    "2022-06-16",
                    "2022-06-17",
                    "2022-06-18",
                    "2022-06-19",
                    "2022-06-20",
                    "2022-06-21",
                    "2022-06-22",
                    "2022-06-23"
            };
            for (String today:arrDay) {
                for (Equipment equ : equipmentList) {
                    String equCode = equ.getEquCode();
                    if (StringUtils.isNotEmpty(equCode)) {
                        String delSQL = "delete from mes_collect_other_hour where mes_id=?";
                        for (int i = 0; i < 24; i++) {
                            String h = String.format("%02d", i);
                            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select id from mes_collect_base_hour where mes_code='" + equCode + "' and update_time like '" + today + " " + h + "%' order by update_time desc");
                            System.out.println(equ.getEquName() + ":" + equCode + "-" + h + "，统计情况:" + maps.size());
                            if (maps.size() > 0) {
                                int intM = 0;
                                for (Map<String, Object> map : maps) {
                                    if (intM > 0) {
                                        Object[] objects = new Object[1];
                                        objects[0] = map.get("id");
                                        if (jdbcTemplate.update(delSQL, objects) > 0) {
                                            System.out.println("删除成功");
                                            jdbcTemplate.update("delete from mes_collect_base_hour where id=?", objects);
                                        }
                                    }
                                    intM++;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    //自动添加每小时
    public void test4(){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(equipmentList.size()>0) {
            String[] arrDay=new String[]{
                    "2022-06-06",
                    "2022-06-07",
                    "2022-06-08",
                    "2022-06-09",
                    "2022-06-10",
                    "2022-06-11",
                    "2022-06-12",
                    "2022-06-13",
                    "2022-06-14",
                    "2022-06-15",
                    "2022-06-16",
                    "2022-06-17",
                    "2022-06-18",
                    "2022-06-19",
                    "2022-06-20",
                    "2022-06-21",
                    "2022-06-22",
                    "2022-06-23",
                    "2022-06-24",
                    "2022-06-25",
                    "2022-06-26",
                    "2022-06-27",
                    "2022-06-28"
            };
            for (String today:arrDay) {
                for (Equipment equ : equipmentList) {
                    String equCode = equ.getEquCode();
                    if (StringUtils.isNotEmpty(equCode)) {
                        for (int i = 0; i < 24; i++) {
                            String h = String.format("%02d", i);
                            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select * from mes_collect_base where mes_code='" + equCode + "' and update_time like '" + today + " " + h + "%' order by update_time desc");
                            System.out.println(equ.getEquName() + ":" + equCode + "-" + h + "，统计情况:" + maps.size());
                            if (maps.size() > 0) {
                                Map<String,Object> map=maps.get(0);
                                Object[] object = new Object[5];
                                object[0]=map.get("mes_code");
                                object[1]=map.get("update_time");
                                object[2]=map.get("work_status");
                                object[3]=map.get("remark");
                                object[4]=map.get("id");
                                jdbcTemplate.update("INSERT INTO mes_collect_base_hour_22 (mes_code,update_time,work_status,remark,id) VALUES (?,?,?,?,?)",object);

                                List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select mes_id,mes_code,update_time,field_id,field_name,field_value from mes_collect_other where mes_id="+map.get("id").toString() );
                                if(mapList.size()>0){
                                    List<Object[]> objList = new ArrayList<>();
                                    for (Map<String,Object> jsonObject:mapList){
                                        Object[] objectOther = new Object[6];
                                        objectOther[0] = jsonObject.get("mes_id");
                                        objectOther[1] = jsonObject.get("mes_code");
                                        objectOther[2] = jsonObject.get("update_time");
                                        objectOther[3] = jsonObject.get("field_id");
                                        objectOther[4] = jsonObject.get("field_name");
                                        objectOther[5] = jsonObject.get("field_value");
                                        objList.add(objectOther);
                                    }
                                    jdbcTemplate.batchUpdate("INSERT INTO mes_collect_other_hour_22 (mes_id,mes_code,update_time,field_id,field_name,field_value) VALUES (?,?,?,?,?,?)", objList);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    //数据按周分区
    public void test5(){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(equipmentList.size()>0) {
            String[] arrDay=new String[]{
                "2022-06-07",
                "2022-06-08",
                "2022-06-09",
                "2022-06-10",
                "2022-06-11",
                "2022-06-12",
                "2022-06-13",
                "2022-06-14",
                "2022-06-15",
                "2022-06-16",
                "2022-06-17",
                "2022-06-18",
                "2022-06-19",
                "2022-06-20",
                "2022-06-21",
                "2022-06-22",
                "2022-06-23",
                "2022-06-24",
                "2022-06-25",
                "2022-06-26",
                "2022-06-27",
                "2022-06-28"
            };
            for (String today:arrDay) {
                for (Equipment equ : equipmentList) {
                    String equCode = equ.getEquCode();
                    if (StringUtils.isNotEmpty(equCode)) {
                        for (int i = 0; i < 24; i++) {
                            String h = String.format("%02d", i);
                            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select * from mes_collect_base where mes_code='" + equCode + "' and update_time like '" + today + " " + h + "%' order by update_time desc");
                            System.out.println("日期："+today+",设备："+equ.getEquName() + ":" + equCode + "-" + h + "，统计情况:" + maps.size());
                            if (maps.size() > 0) {
                                Map<String,Object> map0=maps.get(0);
                                String updateTime=map0.get("update_time").toString();
                                if(StringUtils.isNotEmpty(updateTime)) {
                                    String weekOfYear = weekOfYear(updateTime.substring(0, 10));
                                    if (!existsTable("mes_collect_base_" + weekOfYear)) {
                                        createTable("mes_collect_base_" + weekOfYear);
                                    }
                                    if (!existsTable("mes_collect_other_" + weekOfYear)) {
                                        createTable("mes_collect_other_" + weekOfYear);
                                    }
                                    for(Map<String,Object> map:maps) {
                                        Object[] object = new Object[5];
                                        object[0] = map.get("mes_code");
                                        object[1] = map.get("update_time");
                                        object[2] = map.get("work_status");
                                        object[3] = map.get("remark");
                                        object[4] = map.get("id");
                                        jdbcTemplate.update("INSERT INTO mes_collect_base_" + weekOfYear + " (mes_code,update_time,work_status,remark,id) VALUES (?,?,?,?,?)", object);

                                        List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select mes_id,mes_code,update_time,field_id,field_name,field_value from mes_collect_other where mes_id=" + map.get("id").toString());
                                        if (mapList.size() > 0) {
                                            List<Object[]> objList = new ArrayList<>();
                                            for (Map<String, Object> jsonObject : mapList) {
                                                Object[] objectOther = new Object[6];
                                                objectOther[0] = jsonObject.get("mes_id");
                                                objectOther[1] = jsonObject.get("mes_code");
                                                objectOther[2] = jsonObject.get("update_time");
                                                objectOther[3] = jsonObject.get("field_id");
                                                objectOther[4] = jsonObject.get("field_name");
                                                objectOther[5] = jsonObject.get("field_value");
                                                objList.add(objectOther);
                                            }
                                            jdbcTemplate.batchUpdate("INSERT INTO mes_collect_other_"+weekOfYear+" (mes_id,mes_code,update_time,field_id,field_name,field_value) VALUES (?,?,?,?,?,?)", objList);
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

    public void test1(String today1){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(StringUtils.isNotEmpty(today1)){

        }else {
            today1 = DateUtils.getDate();
        }
        if(equipmentList.size()>0) {
            String[] arrDay=new String[]{
                    "2022-06-06",
                    "2022-06-07",
                    "2022-06-08",
                    "2022-06-09",
                    "2022-06-10",
                    "2022-06-11",
                    "2022-06-12",
                    "2022-06-13",
                    "2022-06-14",
                    "2022-06-15",
                    "2022-06-16",
                    "2022-06-17",
                    "2022-06-18",
                    "2022-06-19",
                    "2022-06-20",
                    "2022-06-21",
            };
            for (String today:arrDay) {
                for (Equipment equ : equipmentList) {
                    String equCode = equ.getEquCode();
                    if (StringUtils.isNotEmpty(equCode)) {
                        //String delSQL="update set  from mes_collect_other where mes_code=? and update_time=?";
                        for (int i = 0; i < 24; i++) {
                            String h = String.format("%02d", i);
                            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select id from mes_collect_base_hour where mes_code='" + equCode + "' and update_time like '" + today + " " + h + "%' order by update_time desc");
                            System.out.println(equ.getEquName() + ":" + equCode + "-" + h + "，统计情况:" + maps.size());
                            if (maps.size() > 0) {
                                List<Object[]> objList = new ArrayList<>();
                                int intM = 0;
                                for (Map<String, Object> map : maps) {
                                    if(intM>0){
                                    Object[] objects = new Object[1];
                                    objects[0] = map.get("id");
                                    //objects[1] = map.get("mes_code").toString();
                                    //objects[2] = map.get("update_time").toString();
                                    //if(jdbcTemplate.update(delSQL,objects)>0){
                                    //System.out.println("删除成功");
                                    //}
                                    //objList.add(objects);
                                    }
                                    intM++;
                                }
                                //jdbcTemplate.batchUpdate("update mes_collect_other_hour set mes_id=? where mes_code=? and update_time=?", objList);
                            }
                        }
                    }
                }
            }
        }
    }
    public void test2(){
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        if(equipmentList.size()>0) {
            String[] arrDay=new String[]{
                    "2022-06-06",
                    "2022-06-07",
                    "2022-06-08",
                    "2022-06-09",
                    "2022-06-10",
                    "2022-06-11",
                    "2022-06-12",
                    "2022-06-13",
                    "2022-06-14",
                    "2022-06-15",
                    "2022-06-16",
                    "2022-06-17",
                    "2022-06-18",
                    "2022-06-19",
                    "2022-06-20",
                    "2022-06-21",
                    "2022-06-22"
            };
            for (Equipment equ : equipmentList) {
                String equCode = equ.getEquCode();
                if (StringUtils.isNotEmpty(equCode)) {
                    for (String today:arrDay) {
                        //String delSQL="update set  from mes_collect_other where mes_code=? and update_time=?";
                        for (int i = 0; i < 24; i++) {
                            String h = String.format("%02d", i);
                            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select id,mes_code,update_time from mes_collect_base where mes_code='" + equCode + "' and update_time like '" + today + " " + h + "%' order by update_time desc");
                            System.out.println(equ.getEquName() + ":" + equCode + "-" + h + "，统计情况:" + maps.size());
                            if (maps.size() > 0) {
                                List<Object[]> objList = new ArrayList<>();
                                int intM = 0;
                                for (Map<String, Object> map : maps) {
                                    //if(intM>0){
                                    Object[] objects = new Object[3];
                                    objects[0] = map.get("id");
                                    objects[1] = map.get("mes_code").toString();
                                    objects[2] = map.get("update_time").toString();
                                    //if(jdbcTemplate.update(delSQL,objects)>0){
                                    //System.out.println("删除成功");
                                    //}
                                    objList.add(objects);
                                    //}
                                    intM++;
                                }
                                jdbcTemplate.batchUpdate("update mes_collect_other set mes_id=? where mes_code=? and update_time=? and isnull(mes_id)", objList);
                            }
                        }
                    }
                }
            }
        }
    }

    //自动生成数据
    public void autoData(){
        System.out.println();
        List<Map<String,Object>> mapList=new ArrayList<>();

        Date nowDate= DateUtils.getNowDate();
        //System.out.println(payLoad.getPayload());
        int sHour = 8;
        int sMinute = 0;
        if(startTime.indexOf(".")>0) {
            sHour = Integer.parseInt(startTime.split("\\.")[0]);
            sMinute = Integer.parseInt(startTime.split("\\.")[1]);
        }
        Date sTime=DateUtils.setHours(nowDate,sHour);
        sTime=DateUtils.setMinutes(sTime,sMinute);
        sTime=DateUtils.setSeconds(sTime,0);
        sTime=DateUtils.setMilliseconds(sTime,0);

        int eHour = 18;
        int eMinute = 0;
        if(endTime.indexOf(".")>0) {
            eHour = Integer.parseInt(endTime.split("\\.")[0]);
            eMinute = Integer.parseInt(endTime.split("\\.")[1]);
        }
        Date eTime=DateUtils.setHours(nowDate,eHour);
        eTime=DateUtils.setMinutes(eTime,eMinute);
        eTime=DateUtils.setSeconds(eTime,0);
        eTime=DateUtils.setMilliseconds(eTime,0);

        long nTime=System.currentTimeMillis();
        if(nTime>=sTime.getTime() && nTime<=eTime.getTime()) {

            Map<String, String> mapCode = (Map<String, String>) CacheUtils.get("mes_equ_code");
            Map<String, JSONArray> mapMesField = (Map<String, JSONArray>) CacheUtils.get("mes_product_field");
            Map<String, JSONArray> mapMesRule = (Map<String, JSONArray>) CacheUtils.get("mes_product_rule");
            //Map<String,String> mapCode=new HashMap<>();
            if (StringUtils.isNull(mapCode)) {
                mapCode = new HashMap<>();
                List<Map<String, Object>> listEqu = jdbcTemplate.queryForList("select equ_code,group_name_code from mes_equipment where group_name_code!=''");
                if (listEqu.size() > 0) {
                    for (Map<String, Object> equ : listEqu) {
                        mapCode.put(equ.get("equ_code").toString(), equ.get("group_name_code").toString());
                    }
                    CacheUtils.put("mes_equ_code", mapCode);

                    List<Map<String, Object>> listProduct = jdbcTemplate.queryForList("select product_code,config from mes_product where status='0'");
                    if (listProduct.size() > 0) {
                        mapMesField = new HashMap();
                        for (Map<String, Object> product : listProduct) {
                            String code = product.get("product_code").toString();
                            String config = product.get("config").toString();
                            if (StringUtils.isNotEmpty(code) && StringUtils.isNotEmpty(config)) {
                                Map<String, JSONArray> jsonConfig = JSON.parseObject(config, Map.class);
                                mapMesField.put(code, jsonConfig.get("fieldList"));
                            }
                        }
                        CacheUtils.put("mes_product_field", mapMesField);
                    }

                    List<JSONObject> jsonObjectList = new ArrayList<>();

                    for (Map<String, Object> equ : listEqu) {
                        JSONObject json = new JSONObject();
                        json.put("macNo", equ.get("equ_code").toString());
                        json.put("updateTime", DateUtil.formatDateTime(DateUtil.date()));
                        json.put("workStatus", "START");
                        jsonObjectList.add(json);
                    }
                    if (jsonObjectList.size() > 0) {
                        JSONObject json = jsonObjectList.get(0);
                        String updateTime = json.getString("updateTime");
                        if (StringUtils.isNotEmpty(updateTime)) {
                            String weekOfYear = weekOfYear(updateTime.substring(0, 10));
                            String year = weekOfYear.substring(0, 2);
                            if (!existsTable("mes_collect_base_hour_" + year)) {
                                createTable("mes_collect_base_hour_" + year);
                            }
                            if (!existsTable("mes_collect_other_hour_" + year)) {
                                createTable("mes_collect_other_hour_" + year);
                            }
                            if (!existsTable("mes_collect_base_" + weekOfYear)) {
                                createTable("mes_collect_base_" + weekOfYear);
                            }
                            if (!existsTable("mes_collect_other_" + weekOfYear)) {
                                createTable("mes_collect_other_" + weekOfYear);
                            }
                            List<Object[]> equObjList = new ArrayList<>();
                            for (JSONObject jsonObject : jsonObjectList) {
                                //System.out.println(jsonObject.toJSONString());
                                Map<String, Object> map = new HashMap<>();
                                String sqlBase = "INSERT INTO %s (mes_code,update_time,work_status,remark) VALUES (?,?,?,?)";
                                Object[] objects = new Object[4];
                                objects[0] = jsonObject.getString("macNo");
                                objects[1] = jsonObject.getString("updateTime");
                                objects[2] = "0";
                                objects[3] = jsonObject.toJSONString();
                                //不同设备的采集信息不一样，状态对应的字段也不一样
                                if ("READY".equals(jsonObject.getString("workStatus"))) {
                                    objects[2] = "2";
                                } else if ("START".equals(jsonObject.getString("workStatus"))) {
                                    objects[2] = "1";
                                }
                                //System.out.println("设备状态:"+objects[2]);
                                int intM = jdbcTemplate.update(String.format(sqlBase, "mes_collect_base"), objects);
                                if (intM > 0) {
                                    List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select id from mes_collect_base where mes_code='" + objects[0] + "' and update_time='" + objects[1] + "'");
                                    if (mapObjList.size() == 0) {
                                        map.put("code", 400);
                                    } else {
                                        Map<String, Object> mapObj = mapObjList.get(0);
                                        Object mesId = mapObj.get("id");
                                        JSONArray jsonFieldArray=mapMesField.get(mapCode.get(objects[0]));
                                        //List<SelectDictData> dictDataList = dictService.getType(mapCode.get(objects[0]));
                                        if(jsonFieldArray!=null&&jsonFieldArray.size()>0) {
                                            String sqlOther = "INSERT INTO %s (mes_code,update_time,field_name,field_value,field_id,mes_id) VALUES (?,?,?,?,?,?)";
                                            List<Object[]> objList = new ArrayList<>();
                                            for (Object dict : jsonFieldArray) {
                                                JSONObject js=(JSONObject) dict;
                                                String key = js.getString("fieldId");
                                                if (jsonObject.containsKey(key)) {
                                                    Object[] objectOther = new Object[6];
                                                    objectOther[0] = jsonObject.getString("macNo");
                                                    objectOther[1] = jsonObject.getString("updateTime");
                                                    objectOther[2] = js.getString("fieldName");
                                                    objectOther[3] = jsonObject.getString(key);
                                                    objectOther[4] = key;
                                                    objectOther[5] = mesId;
                                                    objList.add(objectOther);
                                                }
                                            }
                                            jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other"), objList);

                                            Object[] object = new Object[5];
                                            object[0] = objects[0];
                                            object[1] = objects[1];
                                            object[2] = objects[2];
                                            object[3] = objects[3];
                                            object[4] = mesId;
                                            sqlBase = "INSERT INTO %s (mes_code,update_time,work_status,remark,id) VALUES (?,?,?,?,?)";

                                            //下面是添加到年的小时表中程序
                                            try {
                                                //先删后增
                                                jdbcTemplate.update("delete from mes_collect_base_hour_" + year + " where mes_code='" + object[0] + "' and update_time like '" + object[1].toString().substring(0, 13) + "%'");
                                                jdbcTemplate.update("delete from mes_collect_other_hour_" + year + " where mes_code='" + object[0] + "' and update_time like '" + object[1].toString().substring(0, 13) + "%'");
                                                jdbcTemplate.update(String.format(sqlBase, "mes_collect_base_hour_" + year), object);
                                                jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other_hour_" + year), objList);
                                            }catch (Exception e){

                                            }
                                            try {
                                                //下面是添加到每年第几周的程序
                                                jdbcTemplate.update(String.format(sqlBase, "mes_collect_base_" + weekOfYear), object);
                                                jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other_" + weekOfYear), objList);
                                            }catch (Exception e){

                                            }
                                        } else {
                                            map.put("code", 400);
                                        }
                                        map.put("code", 200);
                                    }
                                } else {
                                    map.put("code", 400);
                                }
                                Object[] objEqu = new Object[2];
                                objEqu[0] = objects[2];
                                objEqu[1] = objects[0];
                                //System.out.println("equ_code:"+objEqu[1]+";status:"+objEqu[0]);
                                equObjList.add(objEqu);
                                map.put("macNo", jsonObject.getString("macNo"));
                                mapList.add(map);
                            }
                            jdbcTemplate.batchUpdate("update mes_equipment set status=? where equ_code=?", equObjList);
                        }
                    }
                }
            }
        }
    }
    public String yx_XL(int min,int max,int type){
        Random rand=new Random();
        //rand.next
        if(type==1) {
            return String.format("%.2f",rand.nextInt(max - min + 1) + min + 0.0);
        }else{
            return String.format("%.2f",rand.nextInt(max - min + 1) + min + rand.nextFloat());
        }
    }
    public String getCL(String mes_code){
        Map<String,String> mapEquCl = (Map<String,String>) CacheUtils.get("mes_equ_cl");
        if (StringUtils.isNull(mapEquCl))
        {
            mapEquCl=new HashMap<>();
            List<Map<String,Object>> listEqu=jdbcTemplate.queryForList("select equ_code,group_name_code from mes_equipment");
            if(listEqu.size()>0){
                for (Map<String,Object> equ:listEqu){
                    mapEquCl.put(equ.get("equ_code").toString(),"1000");
                }
                CacheUtils.put("mes_equ_cl",mapEquCl);
            }
        }
        String intM = "1000";
        if (StringUtils.isNotNull(mapEquCl)) {
            intM = String.format("%.2f", Float.parseFloat(mapEquCl.get(mes_code)) + Float.parseFloat(yx_XL(0, 5, 1)));
            //更新最新产量并保存
            mapEquCl.put(mes_code, intM);
            CacheUtils.put("mes_equ_cl", mapEquCl);
        }
        return intM;
    }
    /**
     * 判断表是否存在
     *
     * @param tableName 表名
     * @return {@link boolean} 结果（true=存在，false=不存在）
     * @author yunnuo
     */
    public boolean existsTable(String tableName) {
        try {
            String isTableSql = "SELECT COUNT(*) as count FROM "+tableName;
            Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    public boolean createTable(String tableName){
        try{
            String pl = "CREATE TABLE `%s` (\n" +
                    "  `id` int(11) NOT NULL,\n" +
                    "  `mes_code` varchar(255) DEFAULT NULL,\n" +
                    "  `update_time` varchar(255) DEFAULT NULL,\n" +
                    "  `work_status` varchar(10) DEFAULT NULL,\n" +
                    "  `remark` varchar(5000) DEFAULT NULL,\n" +
                    "  PRIMARY KEY (`id`),\n" +
                    "  KEY `mes_code` (`mes_code`),\n" +
                    "  KEY `update_time` (`update_time`)\n" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;";
            if(tableName.startsWith("mes_collect_other")) {
                pl = "CREATE TABLE `%s` (\n" +
                        "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
                        "  `mes_id` int(11) NOT NULL,\n" +
                        "  `mes_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `update_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_id` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  PRIMARY KEY (`id`),\n" +
                        "  KEY `mes_id` (`mes_id`),\n" +
                        "  KEY `mes_code` (`mes_code`),\n" +
                        "  KEY `update_time` (`update_time`),\n" +
                        "  KEY `field_id` (`field_id`)\n" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";
            }
            pl= String.format(pl, tableName);
            jdbcTemplate.execute(pl);
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    //获取月份
    public String weekOfYear(String day){
        Calendar calendar = Calendar.getInstance();
        int weekOfYear = 1;
        if(StringUtils.isNotEmpty(day)){
            //格式化日期
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date parse = null;
            try {
                parse = simpleDateFormat.parse(day);
                //System.out.println("2019-12-31转换后的日期为：" + parse);
                calendar.setTime(parse);
                //System.out.println("2019-12-31所在周属于第" + weekOfYear + "周");
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        //获得当前日期属于今年的第几周
        weekOfYear = calendar.get(Calendar.MONDAY)+1;
        return (calendar.get(Calendar.YEAR)-2000)+String.format("%02d",weekOfYear);
    }
    //修改设备的状态
    public void test6(){
        String[] arrDay=new String[]{"3","4","5","6","7"};
        //String[] arrDay=new String[]{"6"};
        for (String today:arrDay) {
            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select id,mes_code,remark from mes_collect_base_222" + today);
            if (maps.size() > 0) {
                List<Object[]> objList = new ArrayList<>();
                for(Map<String,Object> map:maps) {
                    Object[] object = new Object[2];
                    object[0] = "0";
                    object[1] = map.get("id");
                    if(StringUtils.isNotEmpty(map.get("remark").toString())){
                        JSONObject jsonObject= JSON.parseObject(map.get("remark").toString());
                        if("A011".equals(map.get("mes_code").toString())){
                            if("0.0".equals(jsonObject.getString("actualSpindle"))){
                            }else{
                                object[0] = "1";
                            }
                        }else{
                            if("READY".equals(jsonObject.getString("workStatus"))){
                                object[0] = "2";
                            }else if("START".equals(jsonObject.getString("workStatus"))){
                                object[0] = "1";
                            }
                        }
                    }
                    objList.add(object);
                }
                jdbcTemplate.batchUpdate("update mes_collect_base_222"+today+" set work_status=? where id=?",objList);
                jdbcTemplate.batchUpdate("update mes_collect_base_222"+today+" set work_status=? where id=?",objList);
                jdbcTemplate.batchUpdate("update mes_collect_base_hour_22 set work_status=? where id=?",objList);
            }
        }
    }
    //将数据按月分离
    public void parseData(String day){
        if(StringUtils.isEmpty(day)){
            List<Map<String, Object>> tmpList = jdbcTemplate.queryForList("select update_time from mes_collect_base order by update_time limit 1");
            if (tmpList.size() > 0) {
                Map<String,Object> base0=tmpList.get(0);
                String updateTime = base0.get("update_time").toString();
                day=updateTime.substring(0, 10);
            }else{
                day=DateUtil.today();
            }
        }
        boolean bTrue=true;
        while(bTrue) {
            System.out.println("day="+day);
            List<Map<String, Object>> mapBaseList = jdbcTemplate.queryForList("select id,mes_code,update_time,work_status,remark from mes_collect_base where update_time like '" + day + "%' order by update_time");
            System.out.println("mapBaseList.size:"+mapBaseList.size());
            if (mapBaseList.size() > 0) {
                Map<String,Object> base0=mapBaseList.get(0);
                String updateTime = base0.get("update_time").toString();
                String weekOfYear = weekOfYear(updateTime.substring(0, 10));
                String baseTable="mes_collect_base_" + weekOfYear;
                if (!existsTable(baseTable)) {
                    createTable(baseTable);
                }
                String sqlBase = "INSERT INTO %s (id,mes_code,update_time,work_status,remark) VALUES (?,?,?,?,?)";
                baseTable=String.format(sqlBase, baseTable);
                String otherTable="mes_collect_other_" + weekOfYear;
                if (!existsTable(otherTable)) {
                    createTable(otherTable);
                }
                String sqlOther = "INSERT INTO %s (mes_id,mes_code,update_time,field_id,field_name,field_value) VALUES (?,?,?,?,?,?)";
                otherTable=String.format(sqlOther, otherTable);
                List<Object[]> baseList = new ArrayList<>();
                List<Object[]> otherList = new ArrayList<>();
                int intM=1;
                for (Map<String, Object> base : mapBaseList) {
                    Object[] objectBase = new Object[5];
                    objectBase[0] = base.get("id");
                    objectBase[1] = base.get("mes_code");
                    objectBase[2] = base.get("update_time");
                    objectBase[3] = base.get("work_status");
                    objectBase[4] = base.get("remark");
                    baseList.add(objectBase);
                    if(intM%1000==0){
                        jdbcTemplate.batchUpdate(baseTable, baseList);
                        baseList.clear();
                    }
                }
                if(baseList.size()>0) {
                    jdbcTemplate.batchUpdate(baseTable, baseList);
                    baseList.clear();
                }
                List<Map<String, Object>> mapOtherList = jdbcTemplate.queryForList("select mes_id,mes_code,update_time,field_id,field_name,field_value from mes_collect_other where update_time like '" + day + "%' order by update_time");
                System.out.println("mapOtherList.size:"+mapOtherList.size());
                if (mapOtherList.size() > 0) {
                    intM=1;
                    for (Map<String, Object> other : mapOtherList) {
                        Object[] objectOther = new Object[6];
                        objectOther[0] = other.get("mes_id");
                        objectOther[1] = other.get("mes_code");
                        objectOther[2] = other.get("update_time");
                        objectOther[3] = other.get("field_id");
                        objectOther[4] = other.get("field_name");
                        objectOther[5] = other.get("field_value");
                        otherList.add(objectOther);
                        if(intM%2000==0){
                            jdbcTemplate.batchUpdate(otherTable, otherList);
                            otherList.clear();
                        }
                        intM++;
                    }
                    if(otherList.size()>0) {
                        jdbcTemplate.batchUpdate(otherTable, otherList);
                        otherList.clear();
                    }
                }
            }
            Date nextDay=DateUtil.offsetDay(DateUtil.parseDate(day), 1);
            day = DateUtil.formatDate(nextDay);

            if(DateUtil.between(nextDay,DateUtil.tomorrow(), DateUnit.DAY)==0){
                System.out.println("--数据转移结束--");
                bTrue=false;
            }
        }
    }
    //将数据按小时分离
    public void parseData4Hour(String tableBaseName){
        String tableOtherName="mes_collect_other";
        if(StringUtils.isEmpty(tableBaseName)){
            tableBaseName="mes_collect_base";
        }

        tableOtherName="mes_collect_other"+tableBaseName.replace("mes_collect_base","");

        if(existsTable(tableBaseName) && existsTable(tableOtherName)) {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            String baseTable="mes_collect_base_hour_" + (year-2000);
            if (!existsTable(baseTable)) {
                createTable(baseTable);
            }
            String otherTable="mes_collect_other_hour_" + (year-2000);
            if (!existsTable(otherTable)) {
                createTable(otherTable);
            }
            //String strSQL = "SELECT max(id) tid,concat(SUBSTR(update_time,1,13),mes_code) uptime from " + tableBaseName + " GROUP BY uptime";
            String strSQL = "SELECT b.* from (SELECT max(id) tid,concat(SUBSTR(update_time,1,13),mes_code) uptime from "+tableBaseName+" GROUP BY uptime) a LEFT JOIN "+tableBaseName+" b on a.tid=b.id";
            List<Map<String, Object>> mapBaseList = jdbcTemplate.queryForList(strSQL);
            if (mapBaseList.size() > 0) {
                System.out.println("mapBaseList.size:"+mapBaseList.size());
                List<Object[]> baseList = new ArrayList<>();
                List<Object[]> otherList = new ArrayList<>();
                String sqlBase = "INSERT INTO " + baseTable + " (id,mes_code,update_time,work_status,remark) VALUES (?,?,?,?,?)";
                String sqlOther = "INSERT INTO " + otherTable + " (mes_id,mes_code,update_time,field_id,field_name,field_value) VALUES (?,?,?,?,?,?)";
                int intM = 1;
                for (Map<String, Object> base : mapBaseList) {
                    Object[] objectBase = new Object[5];
                    objectBase[0] = base.get("id");
                    objectBase[1] = base.get("mes_code");
                    objectBase[2] = base.get("update_time");
                    objectBase[3] = base.get("work_status");
                    objectBase[4] = base.get("remark");
                    baseList.add(objectBase);

                    if (intM % 1000 == 0) {
                        jdbcTemplate.batchUpdate(sqlBase, baseList);
                        baseList.clear();
                    }
                }
                if(baseList.size()>0) {
                    jdbcTemplate.batchUpdate(sqlBase, baseList);
                    baseList.clear();
                }

                intM=1;
                for (Map<String, Object> base : mapBaseList) {
                    String updateTime=base.get("update_time").toString().substring(0,10);
                    tableOtherName = "mes_collect_other_" + weekOfYear(updateTime);

                    List<Map<String, Object>> mapOtherList = jdbcTemplate.queryForList("select mes_id,mes_code,update_time,field_id,field_name,field_value from "+tableOtherName+" where mes_id="+base.get("id").toString()+"");
                    System.out.println("mapOtherList.size:"+mapOtherList.size());
                    if (mapOtherList.size() > 0) {
                        for (Map<String, Object> other : mapOtherList) {
                            Object[] objectOther = new Object[6];
                            objectOther[0] = other.get("mes_id");
                            objectOther[1] = other.get("mes_code");
                            objectOther[2] = other.get("update_time");
                            objectOther[3] = other.get("field_id");
                            objectOther[4] = other.get("field_name");
                            objectOther[5] = other.get("field_value");
                            otherList.add(objectOther);
                        }
                    }
                    if (intM % 5000 == 0) {
                        jdbcTemplate.batchUpdate(sqlOther, otherList);
                        otherList.clear();
                    }
                    intM++;
                }

                if(otherList.size()>0) {
                    jdbcTemplate.batchUpdate(sqlOther, otherList);
                    otherList.clear();
                }

            }
            System.out.println("--数据转移结束--");
        }else{
            System.out.println("表不存在");
        }
    }
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
        //设置星期一为一周开始的第一天
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        //设置在一年中第一个星期所需最少天数
        calendar.setMinimalDaysInFirstWeek(4);
        //获得当前的年
        int weekYear = calendar.get(Calendar.YEAR);
        //获得当前日期属于今年的第几周
        int weekOfYear = calendar.get(Calendar.WEEK_OF_YEAR);
        System.out.println("第几周："+weekOfYear);

        //---------------------------------------------------------
        //格式化日期
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date parse = null;
        try {
            parse = simpleDateFormat.parse("2019-12-31");
            System.out.println("2019-12-31转换后的日期为：" + parse);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.setTime(parse);
        int weekOfYear1 = calendar.get(Calendar.WEEK_OF_YEAR);
        System.out.println("2019-12-31所在周属于第" + weekOfYear1 + "周");


        Calendar c = new GregorianCalendar();
        //设定日期为2019-12-31 23:59:59
        c.set(2019, Calendar.DECEMBER, 31, 23, 59, 59);
        //获得当前日期属于今年的第几周
        Integer weekOfYearLastWeek1 = c.get(Calendar.WEEK_OF_YEAR);
        System.out.println("当前日期属于第" + weekOfYearLastWeek1 + "周");
        //获得指定年的第几周的开始日期(dayOfWeek是从周日开始排序的)
        calendar.setWeekDate(2022, 52, 2);
        //获得Calendar的时间
        Date starttime = calendar.getTime();
        //获得指定年的第几周的结束日期
        calendar.setWeekDate(2022, 52, 1);
        Date endtime = calendar.getTime();
        //将时间戳格式化为指定格式
        String dateStart = simpleDateFormat.format(starttime);
        String dateEnd = simpleDateFormat.format(endtime);
        System.out.println("2019年第52周的开始日期为：" + dateStart);
        System.out.println("2019年第52周的结束日期为：" + dateEnd);

        System.out.println(DateUtils.addHours(DateUtils.parseDate(DateUtils.getDate()),7).getTime());
        System.out.println(System.currentTimeMillis());

        Date nowDate=DateUtils.getNowDate();
        System.out.println(nowDate.getTime());
        Date s=DateUtils.setHours(nowDate,7);
        s=DateUtils.setMinutes(s,30);
        s=DateUtils.setSeconds(s,0);
        s=DateUtils.setMilliseconds(s,0);

        System.out.println(nowDate);
        System.out.println(nowDate.getTime());
        System.out.println(s.getTime());

        System.out.println("2022-04-30 12:00:00".substring(0,10));

        String sqlBase = "INSERT INTO %s (mes_code,update_time,work_status,remark) VALUES (?,?,?,?)";
        System.out.println(String.format(sqlBase, "mes_collect_base"));
    }
}