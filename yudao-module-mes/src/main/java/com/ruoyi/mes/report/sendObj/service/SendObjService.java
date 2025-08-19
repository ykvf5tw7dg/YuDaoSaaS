package com.ruoyi.mes.report.sendObj.service;

import com.ruoyi.mes.report.sendObj.domain.SendObj;

import java.util.List;

/**
 * Created by FanXY on 2024/9/18
 */
public interface SendObjService {

    List<SendObj> listSendObj(SendObj sendObj);

    SendObj getSendObj(Long id);

    SendObj getSendObjByQrCode(String qrCode);

    int insertSendObj(SendObj sendObj);

    int updateSendObj(SendObj sendObj);

    int deleteSendObj(String ids);

}
