package com.ruoyi.mes.total.collectLine.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;
import com.ruoyi.mes.total.collectLine.service.MesCollectLineService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 环缝焊机总览数据统计
 */
@Controller
@RequestMapping("/mes/total/collectLine")
public class MesLineCollectController extends BaseController {
    @Autowired
    private MesCollectLineService mesCollectLineService;

    private String prefix = "mes/total/collectLine";

    @GetMapping()
    public String collectLine() {
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo getProductionCountLineByMonth(@RequestParam(value = "month") String month) {
        startPage();
        List<MesCollectLine> list = mesCollectLineService.getProductionCountLineByMonth(month);
        return getDataTable(list);
    }
}
