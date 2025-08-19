package com.ruoyi.mes.medium.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.medium.domain.MesMedium;
import com.ruoyi.mes.medium.service.MesMediumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/mes/medium/")
public class MesMediumController extends BaseController {

    private String prefix = "mes/medium";

    @Autowired
    private MesMediumService mediumService;


    @GetMapping()
    public String mesMedium() {
        return prefix + "/view";
    }

    @PostMapping("list")
    @ResponseBody
    public TableDataInfo list(MesMedium mesMedium) {
        startPage();
        List<MesMedium> list = mediumService.listMedium(mesMedium);
        return getDataTable(list);
    }

    @GetMapping("add")
    public String add() {
        return prefix + "/add";
    }

    @PostMapping("add")
    @ResponseBody
    public AjaxResult addSave(MesMedium mesMedium) {
        return toAjax(mediumService.insertMedium(mesMedium));
    }

    @GetMapping("edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MesMedium mediumById = mediumService.getMediumById(id);
        mmap.put("medium", mediumById);
        return prefix + "/edit";
    }

    @PostMapping("edit")
    @ResponseBody
    public AjaxResult editSave(MesMedium mesMedium) {
        return toAjax(mediumService.updateMedium(mesMedium));
    }


    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mediumService.deleteMediumByIds(ids));
    }

}
