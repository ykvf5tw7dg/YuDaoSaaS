package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.equipment.domain.*;
import com.ruoyi.mes.equipment.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/mes/equ/statisticalReport")
public class StatisticalReportController extends BaseController {
    @Autowired
    private ISpotCheckService spotCheckService;
    @Autowired
    private SpotcheckConfigService spotcheckConfigService;
    @Autowired
    private IMainTainService mainTainService;
    @Autowired
    private IRepairService repairService;
    @Autowired
    private AttachUseLogService attachUseLogService;


    private String prefix = "mes/equipment/statisticalReport";


    @RequiresPermissions("mes:viewSpotCheck:list")
    @GetMapping("viewSpotCheck")
    public String spotCheck() {
        return prefix + "/viewSpotCheck";
    }

    @PostMapping("/listSpotCheck")
    @ResponseBody
    public TableDataInfo listSpotCheck(SpotcheckConfig spotcheckConfig)
    {
        startPage();
        Map<String,Object> params=spotcheckConfig.getParams();
        params.put("loginName",getLoginName());
        List<SpotcheckConfig> list = spotcheckConfigService.selectSpotCheckConfigList(spotcheckConfig);
        return getDataTable(list);
    }
    @RequiresPermissions("mes:viewMaintain:list")
    @GetMapping("viewMaintain")
    public String maintain() {
        return prefix + "/viewMaintain";
    }

    @PostMapping("/listMaintain")
    @ResponseBody
    public TableDataInfo listMaintain(MainTain mainTain)
    {
        startPage();
        Map<String,Object> params=mainTain.getParams();
        params.put("loginName",getLoginName());
        List<MainTain> list = mainTainService.getMaintainListByStatus(mainTain);
        return getDataTable(list);
    }

    @RequiresPermissions("mes:viewRepair:list")
    @GetMapping("viewRepair")
    public String repair() {
        return prefix + "/viewRepair";
    }


    @PostMapping("/listRepair")
    @ResponseBody
    public TableDataInfo listRepair(Repair repair)
    {
        startPage();
        Map<String,Object> params=repair.getParams();
        params.put("loginName",getLoginName());
        List<Repair> list = repairService.selectRepairList(repair);
        return getDataTable(list);
    }


    @RequiresPermissions("mes:viewAttach:list")
    @GetMapping("viewAttach")
    public String attach() {
        return prefix + "/viewAttach";
    }


    @PostMapping("/listAttach")
    @ResponseBody
    public TableDataInfo listAttach(AttachUseLog attachUseLog)
    {
        startPage();
        List<AttachUseLog> list = attachUseLogService.selectAttachUseLog(attachUseLog);
        return getDataTable(list);
    }

}
