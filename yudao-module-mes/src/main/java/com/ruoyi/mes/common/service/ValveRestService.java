package com.ruoyi.mes.common.service;

import com.ruoyi.mes.common.domain.Valve;

import java.util.List;

/**
 * Created by FanXY on 2024/10/31
 */
public interface ValveRestService {

    List<Valve> listValveRest(Valve valve, List<String> tableNameList);

    Valve getLastValve(String tableName);

    int insertValveRest(Valve valve, String tableName);

    int batchInsertValveRest(List<Valve> valves , String tableName);

    int updateValveRest(Valve valve);

    int deleteValveRest(String[] ids);


}
