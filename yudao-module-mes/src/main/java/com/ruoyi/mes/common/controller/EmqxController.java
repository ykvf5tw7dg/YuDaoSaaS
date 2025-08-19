package com.ruoyi.mes.common.controller;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.common.domain.EmqxLog;
import com.ruoyi.mes.common.domain.MesEmqx;
import com.ruoyi.mes.common.domain.Mqtt;
import com.ruoyi.mes.common.service.EmqxService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;


@Controller
@RequestMapping("emqx")
public class EmqxController extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(EmqxController.class);

    @Autowired
    private EmqxService emqxService;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${mes.collector.startTime}")
    private String startDateTime;

    @Value("${mes.collector.endTime}")
    private String endDateTime;

    @GetMapping("/view")
    public String view()
    {
        return "mes/emqx/view";
    }

    @PostMapping("save")
    @ResponseBody
    public AjaxResult saveEmqx(@RequestBody Mqtt mqtt) {
        emqxService.saveEmqx(mqtt);
        return toAjax(1);
    }

    @PostMapping("list")
    @ResponseBody
    public TableDataInfo list() {
        startPage();
        List<MesEmqx> list = emqxService.selectList();
        return getDataTable(list);
    }

    @GetMapping("/getEquStatus")
    @ResponseBody
    public TableDataInfo getEquStatus() {
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select equ_name,status,equ_code,avg_capacity from mes_equipment order by equ_code");
        if(mapList.size()>0){
            for(Map<String,Object> map:mapList){
                //利用率
                map.put("lyl",String.format("%.2f",Math.random()*100));
                float lyl=(float) Math.random()*100;
                //一下
                map.put("zb_yx",String.format("%.2f",lyl));
                float dj_bl=yx_XL(100L-lyl);
                //
                map.put("zb_dj",String.format("%.2f",dj_bl));
                //故障比例
                float gz_bl=yx_XL(100L-lyl-dj_bl);
                map.put("zb_gz",String.format("%.2f",gz_bl));

                map.put("jrcl",String.format("%.2f",Math.random()*100));
                map.put("ljcl",String.format("%.2f",Math.random()*10000));
            }
        }
        return getDataTable(mapList);
    }


    //e.status = '1' and
    @GetMapping("/getEquYjST05")
    @ResponseBody
    public List<Map<String,Object>> getEquYjST05() {
        String sql = "select e.id,e.equ_code,e.equ_name,a.param_code,a.param_name,concat(a.value1,'-',a.value2) as bzValue,a.value1,a.value2 " +
                " from mes_equipment e left join mes_equipment_alarm a on e.id = a.equ_id where e.equ_code = 'ST05' ";
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList(sql);
        if (mapList != null && mapList.size() > 0){
            for (Map<String,Object> map : mapList){
                String mesCode = map.get("equ_code")+"";
                String fieldId = map.get("param_code")+"";
                //List<Map<String,Object>> list = jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code ='" + mesCode + "'" + " and field_id = '" + fieldId + "'" + " order by update_time desc limit 1 ");
                //if (list != null && list.size() > 0){
                if (1==1){
                    //Map<String,Object> body = list.get(0);
                    //String fieldValue = body.get("field_value") +"";
                    String fieldValue = "";
                    if (fieldId.equals("A1")){
                        double minA1 = 17.4;
                        double maxA1 = 18.50;
                        double A1 = ThreadLocalRandom.current().nextDouble(minA1, maxA1);
                        fieldValue = String.valueOf(A1).substring(0,4);
                    } else if (fieldId.equals("A2")){
                        double minA2 = 0.7;
                        double maxA2 = 3.2;
                        double A2 = ThreadLocalRandom.current().nextDouble(minA2, maxA2);
                        fieldValue = String.valueOf(A2).substring(0,4);
                    } else if (fieldId.equals("A3")){
                        double minA3 = 1;
                        double maxA3 = 2;
                        double A3 = ThreadLocalRandom.current().nextDouble(minA3, maxA3);
                        fieldValue = String.valueOf(A3).substring(0,4);
                    } else if (fieldId.equals("A4")){
                        double minA4 = 6.5;
                        double maxA4 = 10.5;
                        double A4 = ThreadLocalRandom.current().nextDouble(minA4, maxA4);
                        fieldValue = String.valueOf(A4).substring(0,4);
                    } else if (fieldId.equals("A5")){
                        double minA5 = 17.5;
                        double maxA5 = 19.5;
                        double A5 = ThreadLocalRandom.current().nextDouble(minA5, maxA5);
                        fieldValue = String.valueOf(A5).substring(0,4);
                    }
                    if (StringUtils.isNotEmpty(fieldValue)){
                        BigDecimal fv = new BigDecimal(fieldValue);
                        BigDecimal v1 = new BigDecimal(map.get("value1")+"");
                        BigDecimal v2 = new BigDecimal(map.get("value2")+"");
                        if (fv.compareTo(v1) == -1 || fv.compareTo(v2) == 1){
                            map.put("dqValue",fieldValue);
                            map.put("valueStatus","1");
                            map.put("msg","当前值不正常");
                            Object[] objects = new Object[5];
                            objects[0] = mesCode+map.get("equ_name")+"预警";
                            objects[1] = "2";
                            objects[2] = map.get("equ_name")+":参数："+map.get("param_name")+"当前值不正常 发生时间：" + DateUtils.getTime();
                            objects[3] = "0";
                            objects[4] = DateUtils.getNowDate();
                            jdbcTemplate.update("insert into sys_notice (notice_title,notice_type,notice_content,status,create_time) values (?,?,?,?,?)",objects);
                        } else {
                            map.put("dqValue",fieldValue);
                            map.put("valueStatus","0");
                            map.put("msg","当前值正常");
                        }
                    } else {
                        map.put("dqValue",fieldValue);
                        map.put("msg","当前值为空");
                    }

                }
            }
        }

        return mapList;
    }




    @GetMapping("/getEquYjST08")
    @ResponseBody
    public List<Map<String,Object>> getEquYjST08() {
        String sql = "select e.id,e.equ_code,e.equ_name,a.param_code,a.param_name,concat(a.value1,'-',a.value2) as bzValue,a.value1,a.value2 " +
                " from mes_equipment e left join mes_equipment_alarm a on e.id = a.equ_id where e.equ_code = 'ST08' ";
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList(sql);
        if (mapList != null && mapList.size() > 0){
            for (Map<String,Object> map : mapList){
                String mesCode = map.get("equ_code")+"";
                String fieldId = map.get("param_code")+"";
                //List<Map<String,Object>> list = jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code ='" + mesCode + "'" + " and field_id = '" + fieldId + "'" + " order by update_time desc limit 1 ");
                //if (list != null && list.size() > 0){
                if (1==1){
                    //Map<String,Object> body = list.get(0);
                    //String fieldValue = body.get("field_value") +"";
                    String fieldValue = "";

                    if (fieldId.equals("A1")){
                        double minA1 = 27;
                        double maxA1 = 34.2;
                        double A1 = ThreadLocalRandom.current().nextDouble(minA1, maxA1);
                        fieldValue = String.valueOf(A1).substring(0,4);
                    } else if (fieldId.equals("A2")){
                        double minA2 = 0.5;
                        double maxA2 = 3.5;
                        double A2 = ThreadLocalRandom.current().nextDouble(minA2, maxA2);
                        fieldValue = String.valueOf(A2).substring(0,4);
                    } else if (fieldId.equals("A3")){
                        double minA3 = 1;
                        double maxA3 = 2;
                        double A3 = ThreadLocalRandom.current().nextDouble(minA3, maxA3);
                        fieldValue = String.valueOf(A3).substring(0,4);
                    } else if (fieldId.equals("A4")){
                        double minA4 = 5.0;
                        double maxA4 = 8.80;
                        double A4 = ThreadLocalRandom.current().nextDouble(minA4, maxA4);
                        fieldValue = String.valueOf(A4).substring(0,4);
                    } else if (fieldId.equals("A5")){
                        double minA5 = 28;
                        double maxA5 = 35.5;
                        double A5 = ThreadLocalRandom.current().nextDouble(minA5, maxA5);
                        fieldValue = String.valueOf(A5).substring(0,4);
                    }

                    if (StringUtils.isNotEmpty(fieldValue)){
                        BigDecimal fv = new BigDecimal(fieldValue);
                        BigDecimal v1 = new BigDecimal(map.get("value1")+"");
                        BigDecimal v2 = new BigDecimal(map.get("value2")+"");
                        if (fv.compareTo(v1) == -1 || fv.compareTo(v2) == 1){
                            map.put("dqValue",fieldValue);
                            map.put("valueStatus","1");
                            map.put("msg","当前值不正常");
                            Object[] objects = new Object[5];
                            objects[0] = mesCode+map.get("equ_name")+"预警";
                            objects[1] = "2";
                            objects[2] = map.get("equ_name")+":参数："+map.get("param_name")+"当前值不正常 发生时间：" + DateUtils.getTime();
                            objects[3] = "0";
                            objects[4] = DateUtils.getNowDate();
                            jdbcTemplate.update("insert into sys_notice (notice_title,notice_type,notice_content,status,create_time) values (?,?,?,?,?)",objects);
                        } else {
                            map.put("dqValue",fieldValue);
                            map.put("valueStatus","0");
                            map.put("msg","当前值正常");
                        }
                    } else {
                        map.put("dqValue",fieldValue);
                        map.put("msg","当前值为空");
                    }

                }
            }
        }

        return mapList;
    }



    public float yx_XL(float max_xl){
        try {
            float lyl = (float) Math.random() * 100;
            if (lyl < max_xl) {
                return lyl;
            } else {
                return yx_XL(max_xl);
            }
        }catch (Exception e){
            return 0L;
        }
    }

    //设备状态统计
    @GetMapping("/getEquTJ")
    @ResponseBody
    public TableDataInfo getEquTJ(){
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select equ_name,status,equ_code,avg_capacity from mes_equipment order by equ_code limit 6");
        List<Map<String,Object>> mapList1=new ArrayList<>();
        if(mapList.size()>0){
            Map<String,Object> map=new HashMap<>();
            String[] arrDate=new String[7];
            Date today = DateUtil.date();

            for(int intM=1;intM<8;intM++){
                int intQ=Integer.parseInt("-"+intM);
                arrDate[intM-1]=DateUtil.formatDate(DateUtil.offsetDay(today, intQ));
            }
            List<String> dateList = Arrays.asList(arrDate);
            Collections.reverse(dateList);
            map.put("date",dateList);

            //四种状态：1运行；2故障；3调机；0离线
            // 创建一个数组
            ArrayList<String> arrStatus = new ArrayList<>();
            // 往数组中添加元素
            arrStatus.add("0");
            arrStatus.add("1");
            arrStatus.add("2");
            arrStatus.add("3");
            arrStatus.add("4");

            String year=(DateUtil.year(today)+"").substring(2,4);
            if(!existsTable("mes_collect_base_hour_"+year)){
                createTable("mes_collect_base_hour_"+year);
            }
            if(!existsTable("mes_collect_other_hour_"+year)){
                createTable("mes_collect_other_hour_"+year);
            }
            for(String status:arrStatus){
                ArrayList<Integer> sList = new ArrayList<>();
                for(String strDate:dateList){
                    if(status.equals('4')) {
                        sList.add(0);
                    }else{
                        List<Map<String, Object>> list = jdbcTemplate.queryForList("select update_time from mes_collect_base_hour_"+ year +" where update_time like '" + strDate + "%' order by update_time desc limit 1");
                        if(list.size()>0) {
                            List<Map<String, Object>> list1 = jdbcTemplate.queryForList("select work_status from mes_collect_base_hour_" + year + " where work_status='" + status + "' and update_time = '" + list.get(0).get("update_time").toString() + "'");
                            sList.add(list1.size());
                        }else{
                            sList.add(0);
                        }
                    }
                }
                map.put(status, sList);
            }
            mapList1.add(map);
        }
        return getDataTable(mapList1);
    }

    //设备故障统计24,7,30
    @GetMapping("/getEquGZTJ")
    @ResponseBody
    public TableDataInfo getEquGZTJ(){
        List<Map<String,Object>> equList=jdbcTemplate.queryForList("select equ_name,equ_code from mes_equipment order by equ_code limit 6");
        List<Map<String,Object>> mapList1=new ArrayList<>();
        List<String> nameList=new ArrayList<>();
        List<Integer> list1=new ArrayList<>();
        List<Integer> list7=new ArrayList<>();
        List<Integer> list30=new ArrayList<>();
        if(equList.size()>0) {
            Map<String, Object> map = new HashMap<>();
            Date nowDate = DateUtil.date();
            String strYear=(DateUtil.year(nowDate)+"").substring(2,4);
            String dateTime=DateUtil.formatDateTime(nowDate);
            Date newDate=DateUtil.parseDateTime(dateTime.substring(0,dateTime.indexOf(":"))+":00:00");
            String sDateTime1=DateUtil.formatDateTime(DateUtil.offsetHour(newDate,-24));
            String sDateTime7=DateUtil.formatDate(DateUtil.offsetHour(newDate, -7*24));
            String sDateTime30=DateUtil.formatDate(DateUtil.offsetHour(newDate, -30*24));
            String tomorrow=DateUtil.formatDateTime(DateUtil.tomorrow());
            for (Map<String, Object> equ : equList) {
                nameList.add(equ.get("equ_name").toString());
                List<Map<String, Object>> list = jdbcTemplate.queryForList("select update_time from mes_collect_base_hour_" + strYear + " where mes_code='" + equ.get("equ_code").toString() + "' and work_status='0' and update_time>='" + sDateTime1 + "' and update_time < '" + tomorrow + "'");
                list1.add(list.size());
                list = jdbcTemplate.queryForList("select update_time from mes_collect_base_hour_" + strYear + " where mes_code='" + equ.get("equ_code").toString() + "' and work_status='0' and update_time>='" + sDateTime7 + "' and update_time < '" + tomorrow + "'");
                list7.add(list.size());
                list = jdbcTemplate.queryForList("select update_time from mes_collect_base_hour_" + strYear + " where mes_code='" + equ.get("equ_code").toString() + "' and work_status='0' and update_time>='" + sDateTime30 + "' and update_time < '" + tomorrow + "'");
                list30.add(list.size());
            }
        }
        Map<String,Object> map=new HashMap<>();
        map.put("name",nameList);
        map.put("one",list1);
        map.put("seven",list7);
        map.put("three",list30);
        mapList1.add(map);
        return getDataTable(mapList1);
    }

    public static void main(String[] args) {
        System.out.println(DateUtil.formatDate(DateUtil.yesterday()));
        System.out.println(DateUtil.formatDateTime(DateUtil.offsetHour(DateUtil.yesterday(),18)));
        /*
        String dateTime=DateUtil.formatDateTime(DateUtil.date());
        Date newDate=DateUtil.parseDateTime(dateTime.substring(0,dateTime.indexOf(":"))+":00:00");
        System.out.println(DateUtil.formatDateTime(DateUtil.offsetHour(newDate,-24)));

        Date startDate=DateUtil.parseDate("2022-05-06");
        System.out.println(DateUtil.offsetSecond(startDate,10));
        */
        //Random rand=new Random();
        //System.out.println(String.format("%.2f",rand.nextInt(100)+rand.nextFloat()));
    }

    //设备状态统计
    @GetMapping("/autoData")
    @ResponseBody
    public TableDataInfo autoData(){
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select equ_code,group_name_code from mes_equipment limit 1");
        if(mapList.size()>0) {
            boolean isTrue = true;
            String sqlBase = "INSERT INTO mes_emqx (onlinetag,sub_device_id,newtime,dy,dl,cl,zs) VALUES (?,?,?,?,?,?,?)";
            //Date startDate = DateUtil.parseDateTime("2022-09-10 09:00:00");
            Date startDate = DateUtil.parseDateTime(startDateTime);
            Date endDate = DateUtil.parseDateTime(endDateTime);//DateUtil.parseDateTime(DateUtil.formatDate(DateUtil.yesterday())+" 18:00:00");
            System.out.println(DateUtil.formatDateTime(endDate));
            //Date nextDate = startDate;
            int intM=0;
            while (isTrue) {
                Date nextDate = DateUtil.offsetSecond(startDate, intM*10);
                int hour=DateUtil.hour(nextDate,true);
                if(hour>=9 && hour<=18){
                    for(Map<String,Object> equ:mapList){
                        Object[] object = new Object[7];
                        object[0]="06172221110015";
                        object[1]="ttyCOM1_2";
                        object[2]=DateUtil.formatDateTime(nextDate);
                        object[3]=yx_XL1(210,230,1);
                        object[4]=yx_XL1(2,6,2);
                        object[5]=getCL(equ.get("equ_code").toString(),mapList);
                        object[6]=yx_XL1(100,200,1);
                        jdbcTemplate.update(sqlBase,object);
                    }
                }
                //System.out.println(DateUtil.formatDateTime(nextDate)+":"+DateUtil.formatDateTime(endDate));
                if (DateUtil.compare(nextDate, endDate, "yyyy-MM-dd HH:MM:SS") > 0) {
                    isTrue = false;
                }
                intM++;
            }
        }
        return getDataTable(mapList);
    }

    public String yx_XL1(int min,int max,int type){
        Random rand=new Random();
        //rand.next
        if(type==1) {
            return String.format("%.2f",rand.nextInt(max - min + 1) + min + 0.0);
        }else{
            return String.format("%.2f",rand.nextInt(max - min + 1) + min + rand.nextFloat());
        }
    }
    public String getCL(String mes_code,List<Map<String,Object>> listEqu){
        Map<String,String> mapEquCl = (Map<String,String>) CacheUtils.get("mes_equ_cl");
        if (StringUtils.isNull(mapEquCl))
        {
            mapEquCl=new HashMap<>();
            if(listEqu.size()>0){
                for (Map<String,Object> equ:listEqu){
                    mapEquCl.put(equ.get("equ_code").toString(),"100");
                }
                CacheUtils.put("mes_equ_cl",mapEquCl);
            }
        }
        String intM = "100";
        if (StringUtils.isNotNull(mapEquCl)) {
            intM = String.format("%.2f", Float.parseFloat(mapEquCl.get(mes_code)) + Float.parseFloat(yx_XL1(0, 5, 1)));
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
        /*
        String isTableSql = String.format("SELECT COUNT(*) as count FROM information_schema.TABLES WHERE " + "table_name = '%s'", tableName);
        Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
        return Integer.parseInt(map.get("count").toString()) > 0;
        */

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
                    "  KEY `update_time` (`update_time`),\n" +
                    "  KEY `work_status` (`work_status`)\n" +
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
                        "  KEY `field_id` (`field_id`),\n" +
                        "  KEY `field_value` (`field_value`)\n" +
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
        //System.out.println("第几周："+weekOfYear);

        return (calendar.get(Calendar.YEAR)-2000)+String.format("%02d",weekOfYear);
    }
    @GetMapping("/fuza/view")
    public String fuze()
    {
        return "mes/emqx/fuza/view";
    }
    @PostMapping("/getEquLog")
    @ResponseBody
    public TableDataInfo getEqulog(String month){
        startPage();
        month=month.replace("-","").substring(2);
        List<EmqxLog> list = emqxService.selectLogList(month);
        return getDataTable(list);
    }
    @PostMapping("/getEqulogValue")
    @ResponseBody
    public TableDataInfo getEqulogValue(String equCode,String updateTime){
        List<Map<String,Object>> mapList= new ArrayList<>();
        if(StringUtils.isEmpty(equCode)||StringUtils.isEmpty(updateTime)){
        }else {
            String weekOfYear = weekOfYear(updateTime);
            mapList = jdbcTemplate.queryForList("select field_name,field_value from mes_collect_other_" + weekOfYear + " where mes_code='" + equCode + "' and update_time='" + updateTime + "' ");
        }
        return getDataTable(mapList);
    }

    @GetMapping("/getEquInfo")
    @ResponseBody
    public TableDataInfo getEquInfo(){
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select equ_code,equ_name,equ_model,status from mes_equipment");
        return getDataTable(mapList);
    }
}
