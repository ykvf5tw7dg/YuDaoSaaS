package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import com.ruoyi.mes.mission.service.IMesMissionService;
import com.ruoyi.mes.productionLine.domain.ProductionLine;
import com.ruoyi.mes.productionLine.service.IProductionLineService;
import com.ruoyi.mes.productionLine.service.impl.ProductionLineServiceImpl;
import com.ruoyi.mes.wms.domain.MesWmsStock;
import com.ruoyi.mes.wms.service.IMesWmsStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/rest/app/wms/stock")
public class StockRest {
    @Autowired
    private IMesWmsStockService mesWmsStockService;

    @Autowired
    private IProductionLineService productionLineService;

    @Autowired
    private IMesMissionInfoService infoService;

    /**
     * 查询入库列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWmsStock mesWmsStock) {
        startPage();
        List<MesWmsStock> list = mesWmsStockService.selectMesWmsStockList(mesWmsStock);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    @PostMapping("/lineList")
    @ResponseBody
    public TableDataInfo lineList(ProductionLine productionLine)
    {
        List<ProductionLine> list = productionLineService.selectProductionLineList(productionLine);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    @PostMapping("/offlineList")
    @ResponseBody
    public TableDataInfo offlineList()
    {
        startPage();
        List<MesMissionInfo> list = infoService.listInfoByIsOffline();
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    /**
     * app入库
     * @param code
     * @return
     */
    @PostMapping("/batchInsertMesWmsStock")
    @ResponseBody
    public TableDataInfo batchInsertMesWmsStock(String code) {
        TableDataInfo rspData = new TableDataInfo();
        try {
            int i = mesWmsStockService.batchInsertMesWmsStock(code);
            // 根据插入结果设置响应信息
            if (i > 0) {
                rspData.setCode(0);
                rspData.setMsg("入库成功");
            }else {
                rspData.setCode(1);
                rspData.setMsg("入库失败");
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }


}
