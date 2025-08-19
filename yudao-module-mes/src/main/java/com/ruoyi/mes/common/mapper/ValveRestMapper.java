package com.ruoyi.mes.common.mapper;

import com.ruoyi.mes.common.domain.Valve;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by FanXY on 2024/10/31
 */
public interface ValveRestMapper {

    List<Valve> listValveRest(@Param("valve") Valve valve,@Param("tableNameList") List<String> tableNameList);

    Valve getLastValve(String tableName);

    int insertValveRest(Valve valve, String tableName);

    int batchInsertValveRest(@Param("valves") List<Valve> valves,@Param("tableName") String tableName);

    int updateValveRest(Valve valve);

    int deleteValveRest(String[] ids);

}
