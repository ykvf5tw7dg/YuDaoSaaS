package com.ruoyi.mes.total.equCollect.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.total.equCollect.domain.EquCollect;
import com.ruoyi.mes.total.equCollect.domain.reportEqu;
import com.ruoyi.mes.total.equCollect.service.EquCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 环缝焊接车间产量对照
 */
@Controller
@RequestMapping("/mes/total/equCollect")
public class EquCollectController extends BaseController {
    @Autowired
    private EquCollectService equCollectService;

    private String prefix = "mes/total/equCollect";

    @GetMapping()
    public String collect() {
        return prefix + "/view";
    }


    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo getProductionCountLineByMonth(@RequestBody EquCollect equCollect) {
        startPage();
        List<EquCollect> list = equCollectService.getProductionCountByMonth(equCollect);
        return getDataTable(list);
    }

    @PostMapping("/getReportEquCodeList")
    @ResponseBody
    public AjaxResult countFromReportEqu() {
        List<reportEqu> reportEquCodeList = equCollectService.getReportEquCodeList();
        return AjaxResult.success(reportEquCodeList);
    }
}
