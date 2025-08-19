package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.total.collect.domain.MesCollect;
import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;
import com.ruoyi.mes.total.equCollect.domain.EquCollect;

import java.util.List;
import java.util.Map;

/**
 * 入库Service接口
 * 
 * @author ruoyi
 * @date 2024-12-16
 */
public interface IMesCountService{
    /**
     * 统计入当天入库数量，生产数量，扫码数量
     */
    public Map<String, Object> countStockInProductScannedNum();

    /**
     * 统计设备相关数据
     */
    public Map<String, Object> countEquipmentData();

    /**
     * 环缝数据
     */
    public Map<String, List<MesCollect>> countSeamData();

    /**
     * 统计环缝产线数据近五天
     */
    public Map<String, List<MesCollectLine>> countSeamLineData();

    /**
     * 设备数据总览，返回今天跟昨天的数据
     */
    Map<String, List<EquCollect>> countEquData();

}
