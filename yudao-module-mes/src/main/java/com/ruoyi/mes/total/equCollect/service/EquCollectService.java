package com.ruoyi.mes.total.equCollect.service;

import com.ruoyi.mes.total.equCollect.domain.EquCollect;
import com.ruoyi.mes.total.equCollect.domain.reportEqu;

import java.util.List;

public interface EquCollectService {
    // 查询每月各个设备编号的产量
    List<EquCollect> getProductionCountByMonth(EquCollect equCollect);

    // 统计次数
    List<reportEqu> getReportEquCodeList();

}
