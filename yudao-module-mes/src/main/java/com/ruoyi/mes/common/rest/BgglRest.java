package com.ruoyi.mes.common.rest;

import cn.hutool.core.date.DateUtil;
import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.http.HttpUtils;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.domain.MesTaskLog;
import com.ruoyi.mes.task.service.IMesTaskLogService;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/rest/app/bggl")
public class BgglRest {
    private static final Logger log = LoggerFactory.getLogger(HttpUtils.class);
    @Autowired
    private IMesTaskService iMesTaskService;
    @Autowired
    private IMesTaskLogService iMesTaskLogService;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    //加工任务列表
    @PostMapping("/task/list")
    @ResponseBody
    public TableDataInfo getEquList(@RequestBody Map<String,Object> map) {
        String loginName=map.get("loginName").toString();
        MesTask mesTask=new MesTask();
        Map<String,Object> params=mesTask.getParams();
        params.put("loginName",loginName);
        params.put("status","0");
        List<MesTask> list = iMesTaskService.selectMesTaskList(mesTask);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
    //报工单列表
    @PostMapping("/task/log/list")
    @ResponseBody
    public TableDataInfo getBgdList(@RequestBody Map<String,Object> map) {
        String taskId=map.get("taskId").toString();
        MesTaskLog mesTaskLog=new MesTaskLog();
        mesTaskLog.setTaskId(taskId);
        List<MesTaskLog> list = iMesTaskLogService.selectMesTaskLogList(mesTaskLog);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //保存报工单
    @PostMapping("/task/log/add")
    @ResponseBody
    public TableDataInfo saveBgd(@RequestBody MesTaskLog mesTaskLog) {
        TableDataInfo rspData = new TableDataInfo();
        if(iMesTaskLogService.insertMesTaskLog(mesTaskLog)>0){
            rspData.setCode(0);
        }else{
            rspData.setCode(1);
        }
        return rspData;
    }
    //保存报工单
    @PostMapping("/task/log/checkFinishNum")
    @ResponseBody
    public TableDataInfo checkFinishNum(@RequestBody Map<String,Object> map) {
        TableDataInfo rspData = new TableDataInfo();
        String taskId=map.get("taskId").toString();
        BigDecimal planNum=new BigDecimal(map.get("planNum").toString());
        MesTaskLog mesTaskLog=new MesTaskLog();
        mesTaskLog.setTaskId(taskId);
        List<MesTaskLog> list = iMesTaskLogService.selectMesTaskLogList(mesTaskLog);
        if(list.size()>0){
            BigDecimal num=BigDecimal.ZERO;
            for(MesTaskLog log:list){
                num=num.add(log.getRealOutput());
            }
            if(planNum.compareTo(num)<1){
                rspData.setCode(1);
            }else {
                rspData.setCode(0);
            }
        }else{
            rspData.setCode(0);
        }
        return rspData;
    }

    @Autowired
    private DictService dictService;
    //任务状态
    @GetMapping("/dict/getTaskState")
    @ResponseBody
    public TableDataInfo getTaskState() {
        List<SelectDictData> list = dictService.getType("mes_task_status");
        List<Map<String,Object>> mapList=new ArrayList<>();
        if(list.size()>0){
            for(SelectDictData data:list){
                Map<String,Object> map= new HashMap<>();
                map.put("text",data.getDictLabel());
                map.put("value",data.getDictValue());
                map.put("color",data.getListClass());
                mapList.add(map);
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setRows(mapList);
        rspData.setCode(0);
        return rspData;
    }

    //设备
    //设备产量（今日，当月）
    @ResponseBody
    @PostMapping("/getEquJRCL")
    public List<Map<String,Object>> getEquJRCL(@RequestBody Map<String,Object> map){
        //当天
        String today= DateUtil.today();
        String year=today.substring(2,4);
        boolean isNotHave=true;
        List<Map<String,Object>> mapList=new ArrayList<>();
        if(StringUtils.isNotEmpty(map) && map.containsKey("equCode") && StringUtils.isNotEmpty(map.get("equCode").toString())) {
            String equCode=map.get("equCode").toString();
            List<Map<String, Object>> equList = jdbcTemplate.queryForList("select equ_name,equ_code,group_name_code from mes_equipment where group_name_code!='' and equ_type_code='10' and id=" + equCode);
            if (equList.size() > 0) {
                //获取设备产量所对应的字段名
                Map<String, String> mes_statistics_field = (Map<String, String>) CacheUtils.get("mes_statistics_field");
                String tableName = "mes_collect_other_hour_" + year;
                if (existsTable(tableName)) {
                    for (Map<String, Object> equ : equList) {
                        String equGroup = equ.get("group_name_code").toString();
                        equCode = equ.get("equ_code").toString();
                        String field_id = getFieldName(mes_statistics_field, equGroup);
                        String whereCommon = "mes_code='" + equCode + "' and (!isnull(field_value)) and (field_value+0)>0 and field_id='" + field_id + "'";
                        ///Map<String, Object> mapObj = new HashMap<>();
                        String field_value = "";

                        float firstDay = 0;
                        float lastDay = 0;
                        //最新一条数据，可能非当天或当月数据
                        List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select * from " + tableName + " where " + whereCommon + " and left(update_time,10) <= '" + today + "' order by update_time desc limit 1");
                        //log.error("最新一条");
                        //log.error("select * from " + tableName + " where " + whereCommon + " and left(update_time,10) <= '" + today + "' order by update_time desc limit 1");
                        if (mapObjList.size() > 0) {
                            Map<String, Object> mapObj = mapObjList.get(0);
                            field_value = mapObj.get("field_value").toString();
                            if (StringUtils.isNotEmpty(field_value)) {
                                lastDay = Float.parseFloat(field_value);
                            }

                            //获取今天第一条数据
                            mapObjList = jdbcTemplate.queryForList("select * from " + tableName + " where " + whereCommon + " and update_time like '" + today + "%' order by update_time asc limit 1");
                            //log.error("获取今天第一条数据");
                            //log.error("select * from " + tableName + " where " + whereCommon + " and update_time like '" + today + "%' order by update_time asc limit 1");
                            if (mapObjList.size() == 0) {
                                //如果当天没有就找离当天最近的数据，可能会是上月数据
                                mapObjList = jdbcTemplate.queryForList("select * from " + tableName + " where " + whereCommon + " and update_time < '" + today + "' order by update_time desc limit 1");
                                //log.error("获取今天第一条数据(非本月)");
                                //log.error("select * from " + tableName + " where " + whereCommon + " and update_time < '" + today + "' order by update_time desc limit 1");
                            }
                            if (mapObjList.size() > 0) {
                                mapObj = mapObjList.get(0);
                                field_value = mapObj.get("field_value").toString();
                                if (StringUtils.isNotEmpty(field_value)) {
                                    firstDay = Float.parseFloat(field_value);
                                }
                            }
                        }
                        equ.put("jrcl", String.format("%.2f", (lastDay - firstDay + 0.00)));
                        log.error("报工-设备编号：" + equCode + " | 今天：" + firstDay + "-" + lastDay);
                        mapList.add(equ);
                    }
                    if(mapList.size()>0){
                        isNotHave=false;
                    }
                }
            }
        }
        if(isNotHave){
            Map<String,Object> equ=new HashMap<>();
            equ.put("jrcl", String.format("%.2f", (0.00)));
            mapList.add(equ);
        }
        return mapList;
    }
    //根据产品获取所有关联设备
    @ResponseBody
    @PostMapping("/getRange4Equ")
    public List<Map<String,Object>> getRange4Equ(@RequestBody Map<String,Object> map){
        List<Map<String,Object>> equList=new ArrayList<>();
        if(StringUtils.isNotEmpty(map) && map.containsKey("productCode") && StringUtils.isNotEmpty(map.get("productCode").toString())) {
            String productCode=map.get("productCode").toString();
            equList = jdbcTemplate.queryForList("select equ_name as text,id as value from mes_equipment where group_name_code='"+productCode+"'");
        }
        return equList;
    }
    //获取不同类型对应的存储产量值的字段名
    public String getFieldName(Map<String,String> map,String group){
        if(map==null || StringUtils.isEmpty(group)){
            return "produceNum";
        }else {
            return map.get(group);
        }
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
}
