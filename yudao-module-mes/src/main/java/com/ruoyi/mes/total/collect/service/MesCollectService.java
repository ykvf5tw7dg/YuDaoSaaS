package com.ruoyi.mes.total.collect.service;

import com.ruoyi.mes.total.collect.domain.MesCollect;

import java.util.List;

public interface MesCollectService {
    // 查询每月各个设备编号的产量
    List<MesCollect> getProductionCountByMonth(String month);

    //计算出每天所有设备的总产量(复用之前的vo对象，用到的字段相同)
    List<MesCollect> getTotalProductionCountByDay(String month);

}
