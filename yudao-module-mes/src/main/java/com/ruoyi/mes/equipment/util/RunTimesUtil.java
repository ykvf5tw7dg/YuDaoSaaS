package com.ruoyi.mes.equipment.util;


import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.factory.service.IFactoryService;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Component
public class RunTimesUtil {


    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ISysNoticeService noticeService;


    public RunTimesUtil(){}
    public static RunTimesUtil runTimesUtil;

    @PostConstruct
    public void init(){
        runTimesUtil = this;
    }


    public static void updateRunrecord(){
        List<Map<String,Object>> list = runTimesUtil.jdbcTemplate
                .queryForList(" select equ_code,run_times,run_record from mes_equipment where equ_code in ('ST05','ST08') ");
        if (list != null && list.size() > 0){
            for (Map<String,Object> map : list){
                List<Map<String,Object>> clist = runTimesUtil.jdbcTemplate.queryForList(" select field_value from mes_collect_other where field_id = 'produceNum' and mes_code = '" + map.get("equ_code") + "' order by update_time desc limit 1 ");
                if (map.get("run_record") == null){
                    if (clist != null && clist.size() > 0){
                        Object[] obj = new Object[2];
                        obj[0] = clist.get(0).get("field_value");
                        obj[1] = map.get("equ_code");
                        runTimesUtil.jdbcTemplate.update(" update mes_equipment set run_record = ? where equ_code = ? ",obj);
                    }
                } else {
                    if (clist != null && clist.size() > 0){
                        String value = clist.get(0).get("field_value") + "";
                        String runRecord = map.get("run_record") + "";
                        if (StringUtils.isNotEmpty(value) && StringUtils.isNotEmpty(runRecord)){
                            BigDecimal a = new BigDecimal(value);
                            BigDecimal b = new BigDecimal(runRecord);
                            if (a.compareTo(b) == 1){
                                String runTimes = map.get("run_times") + "";
                                if (StringUtils.isNotEmpty(runTimes)){
                                    BigDecimal c = new BigDecimal(runTimes);
                                    BigDecimal dvalue = a.subtract(b);
                                    if (dvalue.compareTo(c) == 1 || dvalue.compareTo(c) == 0){
                                        runTimesUtil.jdbcTemplate.update(" update mes_equipment set run_record = '0' where equ_code = '" + map.get("equ_code") + "'");
                                        SysNotice notice = new SysNotice();
                                        notice.setNoticeTitle(map.get("equ_code") + "铆接机运行次数提醒");
                                        notice.setNoticeType("2");
                                        notice.setNoticeContent("铆接机运行次数提醒：距离上次已达" + dvalue +"次     日期："+ DateUtils.getTime());
                                        notice.setStatus("0");
                                        runTimesUtil.noticeService.insertNotice(notice);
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
