package com.ruoyi.mes.total.collectLine.service;

import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;

import java.util.List;

public interface MesCollectLineService {

    List<MesCollectLine> getProductionCountLineByMonth(String month);

}
