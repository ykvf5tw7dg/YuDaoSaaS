package com.ruoyi.mes.report.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.factory.domain.EquType;
import com.ruoyi.mes.factory.mapper.EquTypeMapper;
import com.ruoyi.mes.report.domain.po.QREqu;
import com.ruoyi.mes.report.mapper.QREquMapper;
import com.ruoyi.mes.report.service.QREquService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by FanXY on 2024/10/8
 */
@Service
@RequiredArgsConstructor
public class QREquServiceImpl implements QREquService {

    private final QREquMapper qREquMapper;

    private final EquTypeMapper equTypeMapper;

    @Override
    public List<QREqu> listQREqu(QREqu qREqu) {
        return qREquMapper.listQREqu(qREqu);
    }

    @Override
    public QREqu getQREqu(Long id) {
        return qREquMapper.getQREqu(id);
    }

    @Override
    public int updateQREqu(QREqu qrEqu) {
        String equTypeNameAbb = qrEqu.getEquTypeNameAbb();
        String equTypeName = qrEqu.getEquTypeName();
        String factoryName = qrEqu.getFactoryName();
        String factoryNameAbb = qrEqu.getFactoryNameAbb();
        String equCodeAll = factoryNameAbb + "-" + equTypeNameAbb + "-" + qrEqu.getEquCode();
        String equName = factoryName + "-" + equTypeName + "-" +  qrEqu.getEquCode();
        qrEqu.setEquCodeAll(equCodeAll);
        qrEqu.setEquName(equName);
        return qREquMapper.updateQREqu(qrEqu);
    }

    @Override
    public int deleteQREqu(String ids) {
        return qREquMapper.deleteQREqu(Convert.toStrArray(ids));
    }

    @Override
    public int addQREqu(QREqu qrEqu) {
        String equTypeNameAbb = qrEqu.getEquTypeNameAbb();
        String equTypeName = qrEqu.getEquTypeName();
        String factoryName = qrEqu.getFactoryName();
        String factoryNameAbb = qrEqu.getFactoryNameAbb();
        String equCodeAll = factoryNameAbb + "-" + equTypeNameAbb + "-" + qrEqu.getEquCode();
        String equName = factoryName + "-" + equTypeName + "-" +  qrEqu.getEquCode();
        qrEqu.setEquCodeAll(equCodeAll);
        qrEqu.setEquName(equName);
        return qREquMapper.addQREqu(qrEqu);
    }
}
