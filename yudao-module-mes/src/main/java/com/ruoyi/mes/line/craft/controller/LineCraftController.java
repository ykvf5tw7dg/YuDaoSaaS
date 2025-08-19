package com.ruoyi.mes.line.craft.controller;


import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.line.craft.domain.LineCraft;
import com.ruoyi.mes.line.craft.service.ILineCraftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;


@Controller
@RequestMapping("/mes/line/craft")
public class LineCraftController extends BaseController
{
    private String prefix = "mes/line/craft";


    @Autowired
    private ILineCraftService lineCraftService;


    @GetMapping()
    public String linecraft()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineCraft lineCraft)
    {
        startPage();

        List<LineCraft> list = lineCraftService.selectList(lineCraft);
        return getDataTable(list);
    }



}
