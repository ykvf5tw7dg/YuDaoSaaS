package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.ConfigService;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.Repair;
import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.service.IEquipmentService;
import com.ruoyi.mes.equipment.service.IMainTainService;
import com.ruoyi.mes.equipment.service.IRepairService;
import com.ruoyi.mes.equipment.service.ISpotCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/rest/equ/zonglan")
public class EquZongLan {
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

    //设备
    //设备产量对照（昨天，前天）
    @ResponseBody
    @GetMapping("/getEquCLDZ")
    public List<Map<String,Object>> getEquCLDZ(){
        Date nowDate= DateUtils.getNowDate();
        //DateUtils.addDays(nowDate,-2);
        //DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,nowDate);

        //昨天
        String strOneday=DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,DateUtils.addDays(nowDate,-1));
        String weekOfYear1 = weekOfYear(strOneday);
        //前天
        String strTwoday=DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,DateUtils.addDays(nowDate,-2));
        String weekOfYear2 = weekOfYear(strOneday);

        List<Map<String,Object>> mapList=new ArrayList<>();
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code,avg_capacity,group_name_code from mes_equipment where group_name_code!='' and equ_type_code='10'");
        if(equList.size()>0) {
            //获取设备产量所对应的字段名
            Map<String, String> mes_statistics_field = (Map<String, String>) CacheUtils.get("mes_statistics_field");
            for (Map<String, Object> equ : equList) {
                Map<String, Object> map = new HashMap<>();
                String equGroup=equ.get("group_name_code").toString();
                map.put("name",equ.get("equ_name").toString());
                map.put("code",equ.get("equ_code").toString());

                List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select * from mes_collect_other_" + weekOfYear1 + " where mes_code='" + equ.get("equ_code").toString() + "' and update_time like '" + strOneday + "%' and field_id='"+getFieldName(mes_statistics_field,equGroup)+"' order by update_time desc limit 1");
                //System.out.println("select * from mes_collect_other_" + weekOfYear1 + " where mes_code='" + equ.get("equ_code").toString() + "' and update_time like '" + strOneday + "%' and field_id='"+getFieldName(mes_statistics_field,equGroup)+"' order by update_time desc");
                if (mapObjList.size() == 0) {
                    map.put("one","0");
                } else {
                    Map<String, Object> mapObj=mapObjList.get(0);
                    map.put("one",mapObj.get("field_value").toString());
                }

                mapObjList = jdbcTemplate.queryForList("select * from mes_collect_other_" + weekOfYear2 + " where mes_code='" + equ.get("equ_code").toString() + "' and update_time like '" + strTwoday + "%' and field_id='"+getFieldName(mes_statistics_field,equGroup)+"' order by update_time desc limit 1");
                if (mapObjList.size() == 0) {
                    map.put("two","0");
                } else {
                    Map<String, Object> mapObj=mapObjList.get(0);
                    map.put("two",mapObj.get("field_value").toString());
                }
                mapList.add(map);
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
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code,avg_capacity,group_name_code from mes_equipment where group_name_code!='' and equ_type_code='10' order by equ_code limit 6");
        if(equList.size()>0) {
            for (Map<String, Object> equ : equList) {
                Map<String, Object> map = new HashMap<>();
                String equGroup = equ.get("group_name_code").toString();
                map.put("name", equ.get("equ_name").toString());
                map.put("code", equ.get("equ_code").toString());

                List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select * from mes_collect_other_hour_" + year + " where mes_code='" + equ.get("equ_code").toString() + "' and update_time like '" + nowDate + "%' and field_id='" + getFieldName(mes_statistics_field, equGroup) + "' order by update_time desc limit 1");
                if (mapObjList.size() == 0) {
                    map.put("zcl", "0");
                } else {
                    Map<String, Object> mapObj = mapObjList.get(0);
                    map.put("zcl", mapObj.get("field_value").toString());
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
            return group;
        }
    }
    //
}