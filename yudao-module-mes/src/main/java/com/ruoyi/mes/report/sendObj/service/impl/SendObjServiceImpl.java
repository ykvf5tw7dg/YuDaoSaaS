package com.ruoyi.mes.report.sendObj.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.report.sendObj.domain.SendObj;
import com.ruoyi.mes.report.sendObj.mapper.SendObjMapper;
import com.ruoyi.mes.report.sendObj.service.SendObjService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by FanXY on 2024/9/18
 */
@Service
@RequiredArgsConstructor
public class SendObjServiceImpl implements SendObjService {

    private final SendObjMapper sendObjMapper;

    @Override
    public List<SendObj> listSendObj(SendObj sendObj) {
        return sendObjMapper.listSendObj(sendObj);
    }

    @Override
    public SendObj getSendObj(Long id) {
        return sendObjMapper.getSendObj(id);
    }

    @Override
    public SendObj getSendObjByQrCode(String qrCode) {
        return sendObjMapper.getSendObjByQrCode(qrCode);
    }

    @Override
    public int insertSendObj(SendObj sendObj) {
        return sendObjMapper.insertSendObj(sendObj);
    }

    @Override
    public int updateSendObj(SendObj sendObj) {
        return sendObjMapper.updateSendObj(sendObj);
    }

    @Override
    public int deleteSendObj(String ids) {
        String[] strArray = Convert.toStrArray(ids);
        return sendObjMapper.deleteSendObj(strArray);
    }
}
