package com.ruoyi.mes.report.controller;


import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.service.ValveRestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/mes/report/valve")
public class ValveController extends BaseController {

    private String prefix = "mes/report/valve";

    @Autowired
    private ValveRestService valveRestService;

    @GetMapping()
    public String index() {
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Valve valve) {
        startPage();
        return getDataTable(valveRestService.listValveRest(valve, Arrays.asList()));
    }

    /**
     * 查看明细
     */
    @GetMapping("/edit/{id}/{productionDate}")
    public String edit(@PathVariable("id") Long id,@PathVariable("productionDate") String productionDate, ModelMap mmap)
    {
        Valve valve = new Valve();
        valve.setId(id);
        valve.setProductionDate(productionDate);
        List<Valve> valveList = valveRestService.listValveRest(valve, Arrays.asList());
        mmap.put("valve", valveList.get(0));
        return prefix + "/edit";
    }

}
