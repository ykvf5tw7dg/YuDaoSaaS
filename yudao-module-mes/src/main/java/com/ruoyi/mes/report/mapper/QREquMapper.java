package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.po.QREqu;

import java.util.List;

/**
 * Created by FanXY on 2024/10/8
 */
public interface QREquMapper {

    List<QREqu> listQREqu(QREqu qREqu);

    QREqu getQREqu(Long id);

    int updateQREqu(QREqu qREqu);

    int deleteQREqu(String[] ids);

    int addQREqu(QREqu qREqu);

}
