package com.ruoyi.mes.total.collect.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.total.collect.domain.MesCollect;
import com.ruoyi.mes.total.collect.service.MesCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 环缝焊机总览数据统计
 */
@Controller
@RequestMapping("/mes/total/collect")
public class MesCollectController extends BaseController {
    @Autowired
    private MesCollectService mesCollectService;

    private String prefix = "mes/total/collect";

    @GetMapping()
    public String collect() {
        return prefix + "/view";
    }


    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo getProductionCountLineByMonth(@RequestParam(value = "month") String month) {
        startPage();
        List<MesCollect> list = mesCollectService.getProductionCountByMonth(month);
        return getDataTable(list);
    }

    // 获取每天的生产总量
    @PostMapping("/getTotalProductionCountByDay")
    @ResponseBody
    public TableDataInfo getTotalProductionCountByDay(@RequestParam(value = "month") String month) {
        startPage();
        List<MesCollect> list = mesCollectService.getTotalProductionCountByDay(month);
        return getDataTable(list);
    }
}
