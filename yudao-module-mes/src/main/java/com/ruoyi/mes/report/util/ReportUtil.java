package com.ruoyi.mes.report.util;

import com.ruoyi.mes.report.domain.po.QREqu;
import com.ruoyi.mes.report.sendObj.domain.SendObj;
import com.ruoyi.mes.report.sendObj.service.SendObjService;
import com.ruoyi.mes.report.service.EquCodeAble;
import com.ruoyi.mes.report.service.QREquService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Created by FanXY on 2024/9/18
 */
@Component
public class ReportUtil {

    private static ReportUtil reportUtil;

    @Autowired
    private SendObjService sendObjService;
    @Autowired
    private QREquService qrEquService;

    public ReportUtil(){
    }

    @PostConstruct
    public void init(){
        reportUtil = this;
    }



    public static String sendObj(String qrCode){
        int startIndex = qrCode.indexOf(".");
        String substring = qrCode.substring(7,startIndex);
        SendObj sendObj = reportUtil.sendObjService.getSendObjByQrCode(substring);
        if (sendObj != null){
            return sendObj.getName();
        }else {
            return "解析失败";
        }
    }


    public static  <T extends EquCodeAble> void convertEquCode(List<T> list) {
        List<QREqu> qrEqus = reportUtil.qrEquService.listQREqu(null);

        // 检查列表是否为空，避免空指针异常
        if (list == null || list.isEmpty() || qrEqus == null || qrEqus.isEmpty()) {
            return;
        }

        // 将qrEqus转换为Map，以equCode为key，便于快速查找
        Map<String, QREqu> equCodeMap = qrEqus.stream()
                .filter(qrEqu -> qrEqu.getEquCode() != null)
                .collect(Collectors.toMap(QREqu::getEquCode, qrEqu -> qrEqu, (existing, replacement) -> existing));

        // 遍历list，匹配equCode并赋值equCodeAll
        for (T dto : list) {
            if (dto.getEquCode() != null && equCodeMap.containsKey(dto.getEquCode())) {
                QREqu qrEqu = equCodeMap.get(dto.getEquCode());
                dto.setEquCode(qrEqu.getEquCodeAll());
            }
        }

    }

}
