package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesBatch;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
public interface MesBatchMapper 
{
    public MesBatch selectMesBatchById(Long id);

    public MesBatch selectMesBatchByStockInId(Long id);

    public List<MesBatch> selectMesBatchList(MesBatch mesBatch);

    public int insertMesBatch(MesBatch mesBatch);

    public int updateMesBatch(MesBatch mesBatch);

    public int deleteMesBatchById(Long id);

    public int deleteMesBatchByIds(String[] ids);
}
