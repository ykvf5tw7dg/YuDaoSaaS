package com.ruoyi.mes.common.service;

import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.domain.ValveNew;

import java.util.List;

/**
 * Created by FanXY on 2024/10/31
 */
public interface ValveRestNewService {

    List<ValveNew> listValveRest(ValveNew valve, List<String> tableNameList);

    ValveNew getLastValve(String tableName);
    ValveNew getLastValveByUpdateTime(String tableName);

    int insertValveRest(ValveNew valve, String tableName);

    int batchInsertValveRest(List<ValveNew> valves , String tableName);

    int updateValveRest(ValveNew valve);

    int deleteValveRest(String[] ids);


}
