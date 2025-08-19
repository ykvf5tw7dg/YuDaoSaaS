package com.ruoyi.mes.common.service;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.common.domain.EmqxLog;
import com.ruoyi.mes.common.domain.MesEmqx;
import com.ruoyi.mes.common.domain.Mqtt;
import com.ruoyi.mes.common.domain.PayLoad;
import com.ruoyi.mes.common.mapper.EmqxLogMapper;
import com.ruoyi.mes.common.mapper.EmqxMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 角色 业务层处理
 *
 * @author ruoyi
 */
@Service
public class EmqxService
{
    @Autowired
    private EmqxMapper emqxMapper;
    @Autowired
    private EmqxLogMapper emqxLogMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${mes.collector.startTime}")
    private String startTime;

    @Value("${mes.collector.endTime}")
    private String endTime;
    /**
     * 根据条件分页查询角色数据
     *
     * @return 角色数据集合信息
     */
    public List<MesEmqx> selectList()
    {
        return emqxMapper.selectList();
    }
    public List<EmqxLog> selectLogList(String month)
    {
        String tableName;
        if(StringUtils.isEmpty(month)){
            tableName="mes_collect_base";
        }else{
            tableName="mes_collect_base_"+month;
        }
        if (!existsTable(tableName)) {
            createTable(tableName);
        }
        return emqxLogMapper.selectList(tableName);
    }
    @SuppressWarnings("unchecked")
    public void saveEmqx(Mqtt mqtt)
    {
        Date nowDate=DateUtils.getNowDate();
        //System.out.println(DateUtils.getNowDate());
        //System.out.println(payLoad.getPayload());
        //System.out.println("startTime:"+startTime);
        //System.out.println("endTime:"+endTime);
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
            //if (StringUtils.isNotEmpty(payLoad.getPayload())) {
                //Mqtt mqtt = JSONObject.parseObject(payLoad.getPayload(), Mqtt.class);
                List<Map<String, Object>> payLoadList = mqtt.getPayload();
                for (Map<String, Object> payload : payLoadList) {
                    MesEmqx mesEmqx = new MesEmqx();
                    mesEmqx.setOnlinetag(mqtt.getOnlinetag());
                    mesEmqx.setNewtime(DateUtil.date(mqtt.getTime() * 1000));
                    String suffix = payload.get("subDeviceId").toString();
                    mesEmqx.setSubDeviceId(suffix);
                    if (suffix.indexOf("_") > -1) {
                        suffix = suffix.substring(suffix.lastIndexOf("_") + 1);
                        if (payload.get("status") != null) {
                            Map<String, Object> map = (Map<String, Object>) payload.get("status");
                            mesEmqx.setDy(map.get("DY" + suffix).toString());
                            mesEmqx.setDl(map.get("DL" + suffix).toString());
                        } else {
                            mesEmqx.setDl("0");
                            mesEmqx.setDy("0");
                        }
                    } else {
                        mesEmqx.setDl("0");
                        mesEmqx.setDy("0");
                    }
                    emqxMapper.insertMesEmqx(mesEmqx);
                }
            //}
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
}
