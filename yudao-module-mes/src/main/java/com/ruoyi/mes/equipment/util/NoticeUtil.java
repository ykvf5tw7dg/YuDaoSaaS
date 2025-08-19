package com.ruoyi.mes.equipment.util;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.*;
import com.ruoyi.mes.equipment.service.*;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Component
public class NoticeUtil {

    @Autowired
    private IEquSchemeService equSchemeService;

    @Autowired
    private IMainTainService mainTainService;

    @Autowired
    private ISysConfigService sysConfigService;

    @Autowired
    private ISysNoticeService noticeService;
    @Autowired
    private SpotcheckConfigService spotcheckConfigService;
    @Autowired
    private RepairConfigService repairConfigService;

    public NoticeUtil(){}
    public static NoticeUtil noticeUtil;

    @PostConstruct
    public void init(){
        noticeUtil = this;
    }

    public static void updateNotice() {
        //List<EquScheme> list = noticeUtil.equSchemeService.selectEquSchemeList(null);
        List<SpotcheckConfig> list = noticeUtil.spotcheckConfigService.selectSpotCheckConfigList(null);
        Date date = DateUtils.getNowDate();

        for (SpotcheckConfig equ : list){

            if (StringUtils.isNotEmpty(equ.getSpotTimeNext())
                    && StringUtils.isNotEmpty(equ.getSpotRemind())){

                SysNotice s = new SysNotice();
                s.setRemark("D"+equ.getEquNameCode()+equ.getSpotTimeNext());
                List<SysNotice> noticeList = noticeUtil.noticeService.selectNoticeList(s);
                if (noticeList == null || noticeList.size() == 0){
                    int diff = differentDaysByMillisecond(DateUtils.parseDate(equ.getSpotTimeNext()),date);

                    if (diff < 0 && Math.abs(diff) == (Integer.parseInt(equ.getSpotRemind())-1)){
                        SysNotice notice = new SysNotice();
                        notice.setNoticeTitle("设备点检通知："+equ.getEquName()+"    日期："+equ.getSpotTimeNext()+" 设备点检");
                        notice.setNoticeType("8");
                        notice.setNoticeContent("设备点检通知："+equ.getEquNameCode()+"___"+equ.getEquName()+"    日期："+equ.getSpotTimeNext()+" 设备点检");
                        notice.setStatus("0");
                        notice.setRemark("D"+equ.getEquNameCode()+equ.getSpotTimeNext());
                        noticeUtil.noticeService.insertNotice(notice);
                    }
                    if (diff > 0 && equ.getSpotcheckCycle()!=null){
                        //EquScheme equScheme = new EquScheme();
                        equ.setSpotTimeLast(equ.getSpotTimeNext());
                        equ.setSpotTimeNext(getTimeToString(equ.getSpotTimeNext(),equ.getSpotcheckCycle()));
                        noticeUtil.spotcheckConfigService.updateByPrimaryKeySelective(equ);
                    }
                }
            }
        }

        List<RepairConfig> repairConfigList = noticeUtil.repairConfigService.selectRepairConfigList(null);
        for (RepairConfig repairConfig : repairConfigList) {
            if (StringUtils.isNotEmpty(repairConfig.getRepairTimeNext())
                    && StringUtils.isNotEmpty(repairConfig.getRepairRemind())){

                SysNotice s = new SysNotice();
                s.setRemark("B"+repairConfig.getEquCode()+repairConfig.getRepairTimeNext());
                List<SysNotice> noticeList = noticeUtil.noticeService.selectNoticeList(s);
                if (noticeList == null || noticeList.size() == 0){
                    int diff = differentDaysByMillisecond(DateUtils.parseDate(repairConfig.getRepairTimeNext()),date);
                    if (diff < 0 && Math.abs(diff) == (Integer.parseInt(repairConfig.getRepairRemind())-1)){
                        SysNotice notice = new SysNotice();
                        notice.setNoticeTitle("设备保养通知："+repairConfig.getEquName()+"     日期："+repairConfig.getRepairTimeNext()+" 设备保养");
                        notice.setNoticeType("9");
                        notice.setNoticeContent("设备保养通知："+repairConfig.getEquCode()+"___"+repairConfig.getEquName()+"     日期："+repairConfig.getRepairTimeNext()+" 设备保养");
                        notice.setStatus("0");
                        notice.setRemark("B"+repairConfig.getEquCode()+repairConfig.getRepairTimeNext());
                        noticeUtil.noticeService.insertNotice(notice);
                    }

                    if (diff > 0 && StringUtils.isNotEmpty(repairConfig.getDays())){
                        //EquScheme equScheme = new EquScheme();
                        repairConfig.setRepairTimeLast(repairConfig.getRepairTimeNext());
                        repairConfig.setRepairTimeNext(getTimeToString(repairConfig.getRepairTimeNext(),Integer.valueOf(repairConfig.getDays())));
                        // noticeUtil.equSchemeService.updateEquScheme(repairConfig);
                        noticeUtil.repairConfigService.updateByPrimaryKeySelective(repairConfig);
                    }
                }

            }
        }





        //设备维修提醒
        MainTain mainTain = new MainTain();
        mainTain.setStatus("0");
        List<MainTain> mainTainList = noticeUtil.mainTainService.selectMainTainList(mainTain);
        String value = noticeUtil.sysConfigService.selectConfigByKey("sys.repair.days");
        if (mainTainList !=null && mainTainList.size() > 0 && StringUtils.isNotEmpty(value)){
            for (MainTain m : mainTainList){
                SysNotice s = new SysNotice();
                s.setRemark("W"+m.getEquNameCode()+m.getWorkDate());
                List<SysNotice> noticeList = noticeUtil.noticeService.selectNoticeList(s);
                if (noticeList == null || noticeList.size() == 0){
                    int diff = differentDaysByMillisecond(DateUtils.dateTime("yyyy-MM-dd",m.getWorkDate()),new Date());
                    if (diff >= Integer.valueOf(value)){
                        SysNotice notice = new SysNotice();
                        notice.setNoticeTitle("设备维修通知："+m.getEquName()+"     工单日期："+m.getWorkDate()+" 设备维修");
                        notice.setNoticeType("9");
                        notice.setNoticeContent("设备维修通知："+m.getEquNameCode()+"___"+m.getEquName()+"     工单日期："+m.getWorkDate()+" 设备维修");
                        notice.setStatus("0");
                        notice.setRemark("W"+m.getEquNameCode()+m.getWorkDate());
                        noticeUtil.noticeService.insertNotice(notice);
                    }
                }

            }
        }


    }

    public static int differentDaysByMillisecond(Date date1, Date date2)
    {
        return (int) ((date2.getTime() - date1.getTime()) / (1000 * 3600 * 24));
    }

    public static String getTimeToString(String dateStr,int days) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = sdf.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        date = calendar.getTime();
        String defaultStartDate = sdf.format(date);
        return defaultStartDate;
    }
}
