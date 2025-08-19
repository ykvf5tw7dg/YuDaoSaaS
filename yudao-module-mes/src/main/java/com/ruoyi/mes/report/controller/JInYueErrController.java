package com.ruoyi.mes.report.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import com.ruoyi.mes.report.service.JinYueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * Created by FanXY on 2024/9/23
 */
@Controller
@RequestMapping("/mes/report/jinYueErr")
public class JInYueErrController extends BaseController {

    private String prefix = "mes/report/jinYueErr";
    @Autowired
    private JinYueService jinYueService;

    @GetMapping()
    public String jinYueErr(){
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(JInYueErr jInYueErr){
        startPage();
        List<JInYueErr> list = jinYueService.listJinYueErr(jInYueErr);
        return getDataTable(list);
    }


}
