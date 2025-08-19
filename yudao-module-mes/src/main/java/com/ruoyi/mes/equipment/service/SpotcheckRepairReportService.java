package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.SpotcheckRepairReport;

import java.util.List;

/**
 * 维修上报
 */
public interface SpotcheckRepairReportService {

    int deleteByPrimaryKey(String id);

    int insertSelective(SpotcheckRepairReport record);

    SpotcheckRepairReport selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SpotcheckRepairReport record);
    List<SpotcheckRepairReport> selectSpotcheckRepairReportList(SpotcheckRepairReport spotcheckRepairReport);

    SpotcheckRepairReport getSpotcheckRepairReportByUUID(String uuid);

}
