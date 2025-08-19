package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesBatch;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-03-15
 */
public interface IMesBatchService 
{
    public MesBatch selectMesBatchById(Long id);

    public MesBatch selectMesBatchByStockInId(Long id);

    public List<MesBatch> selectMesBatchList(MesBatch mesBatch);

    public int insertMesBatch(MesBatch mesBatch);

    public int updateMesBatch(MesBatch mesBatch);

    public int deleteMesBatchByIds(String ids);

    public int deleteMesBatchById(Long id);

    String importData(List<MesBatch> userList, Boolean isUpdateSupport, String operName);
}
