package com.ruoyi.mes.line.receive.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.service.ILineReceiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/mes/line/receive")
public class LineReceiveController extends BaseController
{
    private String prefix = "mes/line/receive";

    @Autowired
    private ILineReceiveService lineReceiveService;

    @GetMapping()
    public String linereceive()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineReceive lineReceive)
    {
        startPage();
        List<LineReceive> list = lineReceiveService.selectList(lineReceive);
        return getDataTable(list);
    }


    /**
     * 新增
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存
     */
    @Log(title = "收料单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LineReceive lineReceive)
    {
        return toAjax(lineReceiveService.insert(lineReceive));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LineReceive lineReceive = lineReceiveService.selectById(id);
        mmap.put("lineReceive", lineReceive);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "收料单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LineReceive lineReceive)
    {
        return toAjax(lineReceiveService.update(lineReceive));
    }

    /**
     * 删除
     */
    @Log(title = "收料单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(lineReceiveService.deleteByIds(ids));
    }




}
