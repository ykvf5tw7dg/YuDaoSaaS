package com.ruoyi.mes.common.mapper;

import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.domain.ValveNew;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by FanXY on 2024/10/31
 */
public interface ValveNewRestMapper {

    List<ValveNew> listValveRest(@Param("valve") ValveNew valve, @Param("tableNameList") List<String> tableNameList);

    ValveNew getLastValve(String tableName);

    ValveNew getLastValveByUpdateTime(String tableName);

    int insertValveRest(ValveNew ValveNew, String tableName);

    int batchInsertValveRest(@Param("valves") List<ValveNew> valves,@Param("tableName") String tableName);

    int updateValveRest(ValveNew valve);

    int deleteValveRest(String[] ids);

}
