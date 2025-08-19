package com.ruoyi.mes.common.rest;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.total.collect.domain.MesCollect;
import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;
import com.ruoyi.mes.total.equCollect.domain.EquCollect;
import com.ruoyi.mes.wms.service.IMesCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/app/count")
public class CountRest {
    @Autowired
    private IMesCountService mesCountService;

    /**
     * 数量统计
     */
    @PostMapping("/countStockInProductScannedNum")
    @ResponseBody
    public TableDataInfo countStockInProductScannedNum() {
        TableDataInfo rspData = new TableDataInfo();
        try {
            Map<String, Object> stringObjectMap = mesCountService.countStockInProductScannedNum();
            if (stringObjectMap!= null){
                rspData.setCode(0);
                rspData.setMap(stringObjectMap);
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }

    /**
     * app 设备运行状态
     * @return
     */
    @PostMapping("/countEquipmentData")
    @ResponseBody
    public TableDataInfo countEquipmentData() {
        TableDataInfo rspData = new TableDataInfo();
        try {
            Map<String, Object> stringObjectMap = mesCountService.countEquipmentData();
            if (stringObjectMap!= null){
                rspData.setCode(0);
                rspData.setMap(stringObjectMap);
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }

    @PostMapping("/countSeamData")
    @ResponseBody
    public TableDataInfo countSeamData() {
        TableDataInfo rspData = new TableDataInfo();
        try {
            Map<String, List<MesCollect>> map = mesCountService.countSeamData();
            if (map.size() > 0) {
                rspData.setCode(0);
                rspData.setMap(map);
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }

    @PostMapping("/countSeamLineData")
    @ResponseBody
    public TableDataInfo countSeamLineData() {
        TableDataInfo rspData = new TableDataInfo();
        try {
            Map<String, List<MesCollectLine>> stringListMap = mesCountService.countSeamLineData();
            if (stringListMap.size() > 0){
                rspData.setCode(0);
                rspData.setMap(stringListMap);
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }

    @PostMapping("/countEquData")
    @ResponseBody
    public TableDataInfo countEquData() {
        TableDataInfo rspData = new TableDataInfo();
        try {
            Map<String, List<EquCollect>>equCollectList = mesCountService.countEquData();
            if (equCollectList != null && equCollectList.size() > 0){
                rspData.setCode(0);
                rspData.setMap(equCollectList);
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }


}
