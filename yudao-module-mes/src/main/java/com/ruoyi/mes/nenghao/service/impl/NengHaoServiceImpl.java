package com.ruoyi.mes.nenghao.service.impl;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.nenghao.domain.NengHao;
import com.ruoyi.mes.nenghao.mapper.NengHaoMapper;
import com.ruoyi.mes.nenghao.service.NengHaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class NengHaoServiceImpl implements NengHaoService {
    @Autowired
    private NengHaoMapper nengHaoMapper;

    public NengHaoServiceImpl() {
    }

    public List<NengHao> getAllList(String mes_code) {
        return this.nengHaoMapper.getAllList(mes_code);
    }

    public List<NengHao> getAllListTime(String mes_code, String StartTime, String EndTime) {
        //String tableName = "mes_collect_other_" + weekOfYear(StartTime);
        return this.nengHaoMapper.getAllListTime(mes_code, StartTime, EndTime);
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



}
