package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.SpotcheckRepairReport;

import java.util.List;

public interface SpotcheckRepairReportMapper {
    int deleteByPrimaryKey(Integer id);

    int insertSelective(SpotcheckRepairReport record);

    SpotcheckRepairReport selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SpotcheckRepairReport record);

    List<SpotcheckRepairReport> selectSpotcheckRepairReportList(SpotcheckRepairReport spotcheckRepairReport);

    SpotcheckRepairReport getSpotcheckRepairReportByUUID(String uuid);

}
