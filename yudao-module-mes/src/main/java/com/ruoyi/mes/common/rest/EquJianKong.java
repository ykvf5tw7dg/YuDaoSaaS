package com.ruoyi.mes.common.rest;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/rest/equ/jiankong")
@Slf4j
public class EquJianKong {
    @Autowired
    private JdbcTemplate jdbcTemplate;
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
                    "  `mes_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `update_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `work_status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `remark` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  PRIMARY KEY (`id`),\n" +
                    "  KEY `mes_code` (`mes_code`),\n" +
                    "  KEY `update_time` (`update_time`)\n" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";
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
                        "  KEY `field_value` (`field_value`),\n" +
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




    //设备
    //设备产量（今日，当月）
    @ResponseBody
    @GetMapping("/getEquStatus")
    public List<Map<String,Object>> getEquCLDZ(){
        //当天
        String today= DateUtil.today();
        String year=today.substring(2,4);
        String month=weekOfYear(today);
        //当月
        String strMonth=today.substring(0,8);
        List<Map<String,Object>> mapList=new ArrayList<>();
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code,avg_capacity,group_name_code,status,equ_img from mes_equipment where group_name_code!='' and equ_type_code='10'");
        if(equList.size()>0) {
            //获取设备产量所对应的字段名
            Map<String, String> mes_statistics_field = (Map<String, String>) CacheUtils.get("mes_statistics_field");
            String tableName="mes_collect_other_hour_"+year;
            if(existsTable(tableName)) {
                for (Map<String, Object> equ : equList) {
                    TaskExecutor.submitTask(new Runnable() {
                        @Override
                        public void run() {
                            mapList.add(getMap(equ,mes_statistics_field,today,strMonth,tableName));
                        }
                    });

                }
                while (mapList.size() != equList.size()){
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }
        return mapList;
    }



    public Map<String,Object> getMap(Map<String,Object> equ,Map<String, String> mes_statistics_field,
                                     String today,String strMonth,String tableName){

        String equGroup = equ.get("group_name_code").toString();
        String equCode = equ.get("equ_code").toString();
        String field_id = getFieldName(mes_statistics_field, equGroup);
        String whereCommon = "mes_code='" + equCode + "' and (!isnull(field_value)) and (field_value+0)>0 and field_id='" + field_id + "'";
        Map<String, Object> mapObj = null;
        String field_value = "";

        float firstDay = 0;
        float lastDay = 0;
        float firstMonth = 0;
        float lastMonth = 0;
        //最新一条数据，可能非当天或当月数据
        List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select field_value from " + tableName + " where " + whereCommon + " and left(update_time,10) <= '" + today + "' order by update_time desc limit 1");

        if (mapObjList.size() > 0) {
            mapObj = mapObjList.get(0);
            field_value = mapObj.get("field_value").toString();
            if (StringUtils.isNotEmpty(field_value)) {
                lastDay = Float.parseFloat(field_value);
                lastMonth = lastDay;
            }

            //获取今天第一条数据
            mapObjList = jdbcTemplate.queryForList("select field_value from " + tableName + " where " + whereCommon + " and update_time like '" + today + "%' order by update_time asc limit 1");
            if (mapObjList.size() == 0) {
                //如果当天没有就找离当天最近的数据，可能会是上月数据
                mapObjList = jdbcTemplate.queryForList("select field_value from " + tableName + " where " + whereCommon + " and update_time < '" + today + "' order by update_time desc limit 1");
            }
            if (mapObjList.size() > 0) {
                mapObj = mapObjList.get(0);
                field_value = mapObj.get("field_value").toString();
                if (StringUtils.isNotEmpty(field_value)) {
                    firstDay = Float.parseFloat(field_value);
                }
                //当月的第一条数据
                mapObjList = jdbcTemplate.queryForList("select field_value from " + tableName + " where " + whereCommon + " and update_time like '" + strMonth + "%' order by update_time asc limit 1");
                if (mapObjList.size() == 0) {
                    //如果当月没有就找离当月最近的数据
                    mapObjList = jdbcTemplate.queryForList("select field_value from " + tableName + " where " + whereCommon + " and update_time < '" + strMonth + "' order by update_time desc limit 1");
                }
                if (mapObjList.size() > 0) {
                    mapObj = mapObjList.get(0);
                    field_value = mapObj.get("field_value").toString();
                    if (StringUtils.isNotEmpty(field_value)) {
                        firstMonth = Float.parseFloat(field_value);
                    }
                }
            }
        }
        equ.put("jrcl", String.format("%.2f", (lastDay - firstDay + 0.00)));
        log.info("设备编号：" + equCode + " | 今天：" + firstDay + "-" + lastDay + " | 当月：" + firstMonth + "-" + lastMonth);
        equ.put("ljcl", String.format("%.2f", (lastMonth - firstMonth + 0.00)));


        String strYM=today.substring(2,7).replace("-","");
        String otherTable="mes_collect_other_"+strYM;
        if(existsTable(otherTable)) {
            List<Map<String, Object>> mapObjList9 = jdbcTemplate.queryForList("select update_time from "+otherTable+" where mes_code='" + equ.get("equ_code").toString() + "' order by update_time desc limit 1");

            if(mapObjList9.size()>0) {
                Map<String, Object> map=mapObjList9.get(0);
                String updateTime=map.get("update_time").toString();
                //当天
                mapObjList9 = jdbcTemplate.queryForList("select field_id,field_name,IFNULL(field_value,'') field_value from "+otherTable+" where mes_code='" + equ.get("equ_code").toString() + "' and update_time='"+updateTime+"'");
                equ.put("extension", mapObjList9);
            }
        }

        return equ;
    }




    @ResponseBody
    @GetMapping("/getEquCL4YS")
    public List<Map<String,Object>> getEquCL4YS(){
        List<Map<String,Object>> mapList=new ArrayList<>();
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code,avg_capacity,group_name_code,status,equ_img from mes_equipment where group_name_code!='' and equ_type_code='10'");
        if(equList.size()>0) {
            for (Map<String, Object> equ : equList) {
                equ.put("jrcl","0.00");
                equ.put("ljcl","0.00");
                mapList.add(equ);
            }
        }
        return mapList;
    }

    //设备
    //设备电量（今日，当月）
    @ResponseBody
    @GetMapping("/getEquStatus4SY")
    public List<Map<String,Object>> getEquStatus4SY(){
        //当天
        String today= DateUtil.today();

        List<Map<String,Object>> mapList=new ArrayList<>();

        //年月
        String strYM=today.substring(2,7).replace("-","");
        String otherTable="mes_collect_other_"+strYM;
        if(existsTable(otherTable)) {
            //当月
            String strMonth=today.substring(0,8);
            List<Map<String, Object>> equList = jdbcTemplate.queryForList("select equ_name,equ_code,status,equ_img,group_name_code from mes_equipment where group_name_code!='' and equ_type_code='10'");
            if (equList.size() > 0) {
                for (Map<String, Object> equ : equList) {
                    List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select update_time from "+otherTable+" where mes_code='" + equ.get("equ_code").toString() + "' order by update_time desc limit 1");
                    if(mapObjList.size()>0) {
                        Map<String, Object> map=mapObjList.get(0);
                        String updateTime=map.get("update_time").toString();
                        //当天
                        mapObjList = jdbcTemplate.queryForList("select field_id,field_name,field_value from "+otherTable+" where mes_code='" + equ.get("equ_code").toString() + "' and update_time='"+updateTime+"'");
                        equ.put("extension", mapObjList);
                    }
                    mapList.add(equ);
                }
            }
        }
        return mapList;
    }
    //设备总产量
    @ResponseBody
    @GetMapping("/getEquZCL")
    public List<Map<String,Object>> getEquZCL(){
        //获取设备产量所对应的字段名
        Map<String, String> mes_statistics_field = (Map<String, String>) CacheUtils.get("mes_statistics_field");
        String nowDate= DateUtils.getDate();
        String year=nowDate.substring(2,4);
        List<Map<String,Object>> mapList=new ArrayList<>();
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code,avg_capacity,group_name_code from mes_equipment where group_name_code!='' and equ_type_code='10'");
        if(equList.size()>0) {
            for (Map<String, Object> equ : equList) {
                Map<String, Object> map = new HashMap<>();
                String equGroup=equ.get("group_name_code").toString();
                map.put("name",equ.get("equ_name").toString());
                map.put("code",equ.get("equ_code").toString());

                List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select * from mes_collect_other_hour_"+year+" where mes_code='" + equ.get("equ_code").toString() + "' and update_time like '" + nowDate + "%' and field_id='"+getFieldName(mes_statistics_field,equGroup)+"' order by update_time desc limit 1");
                if (mapObjList.size() == 0) {
                    map.put("zcl","0");
                } else {
                    Map<String, Object> mapObj=mapObjList.get(0);
                    map.put("zcl",mapObj.get("field_value").toString());
                }
                mapList.add(map);
            }
        }
        return Collections.unmodifiableList(mapList);
    }
    //获取不同类型对应的存储产量值的字段名
    public String getFieldName(Map<String,String> map,String group){
        if(map==null || StringUtils.isEmpty(group)){
            return "produceNum";
        }else {
            return map.get(group);
        }
    }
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
        //System.out.println("第几周："+weekOfYear);

        return (calendar.get(Calendar.YEAR)-2000)+String.format("%02d",weekOfYear);
    }
    //获取温度和湿度
    @Value("${mes.temperature.equ}")
    private String wdEqu;
    @Value("${mes.temperature.field}")
    private String wdField;
    @Value("${mes.humidity.equ}")
    private String sdEqu;
    @Value("${mes.humidity.field}")
    private String sdField;

    @ResponseBody
    @GetMapping("/getWSD")
    public Map<String, String> getTemplate(){
        Map<String, String> map=new HashMap<>();
        map.put("wd","");
        map.put("sd","");
        //当天
        String today= DateUtil.today();
        //年月
        String strYM=today.substring(2,7).replace("-","");
        String otherTable="mes_collect_other_"+strYM;
        if(existsTable(otherTable)) {
            if(StringUtils.isEmpty(wdEqu)){
                wdEqu="A011";
            }
            if(StringUtils.isEmpty(wdField)){
                wdEqu="A1";
            }
            List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select field_id,field_value from "+otherTable+" where mes_code='"+wdEqu+"' and field_id='"+wdField+"' order by update_time desc limit 1");
            if(mapObjList.size()>0){
                for (Map<String, Object> obj:mapObjList){
                    map.put("wd",obj.get("field_value").toString());
                }
            }
            if(StringUtils.isEmpty(sdEqu)){
                sdEqu="A011";
            }
            if(StringUtils.isEmpty(sdField)){
                sdEqu="A2";
            }
            mapObjList = jdbcTemplate.queryForList("select field_id,field_value from "+otherTable+" where mes_code='"+sdEqu+"' and field_id='"+sdField+"' order by update_time desc limit 1");
            if(mapObjList.size()>0){
                for (Map<String, Object> obj:mapObjList){
                    map.put("sd",obj.get("field_value").toString());
                }
            }
        }
        return map;
    }
    public static void main(String[] args) {
        String today= DateUtil.today();
        //当月
        System.out.println(today.substring(2,7));
    }
}
