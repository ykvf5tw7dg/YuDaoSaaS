package com.ruoyi.mes.line.returm.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.line.returm.domain.LineReturn;
import com.ruoyi.mes.line.returm.service.ILineReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/mes/craft/return")
public class LineReturnCraftController extends BaseController
{
    private String prefix = "mes/line/returnc";

    @Autowired
    private ILineReturnService lineReturnService;

    @GetMapping()
    public String linereturn()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineReturn lineReturn)
    {
        startPage();
        lineReturn.setReturnType("2");
        List<SysRole> roleList = getSysUser().getRoles();
        for (SysRole r : roleList){
            if (r.getRoleId()==117){
                lineReturn.setApplyId(getUserId().toString());
                break;
            }
        }
        List<LineReturn> list = lineReturnService.selectList(lineReturn);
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
    @Log(title = "退料单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LineReturn lineReturn)
    {
        return toAjax(lineReturnService.insert(lineReturn));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LineReturn lineReturn = lineReturnService.selectById(id);
        mmap.put("lineReturn", lineReturn);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "退料单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LineReturn lineReturn)
    {
        return toAjax(lineReturnService.update(lineReturn));
    }

    /**
     * 删除
     */
    @Log(title = "退料单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(lineReturnService.deleteByIds(ids));
    }

    @GetMapping("/audit/{id}")
    public String audit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("id", id);
        return prefix + "/audit";
    }



    @PostMapping("/audit")
    @ResponseBody
    public AjaxResult auditSave(LineReturn lineReturn)
    {
        if (lineReturn.getResult().equals("1")){
            lineReturn.setStatus("2");
        } else {
            lineReturn.setStatus("1");
        }
        return toAjax(lineReturnService.update(lineReturn));
    }


}
