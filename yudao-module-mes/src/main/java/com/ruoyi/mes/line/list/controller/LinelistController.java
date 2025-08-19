package com.ruoyi.mes.line.list.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.line.list.domain.Linelist;
import com.ruoyi.mes.line.list.service.ILinelistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/mes/line/list")
public class LinelistController extends BaseController
{
    private String prefix = "mes/line/list";

    @Autowired
    private ILinelistService linelistService;

    @GetMapping()
    public String linelist()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Linelist linelist)
    {
        startPage();
        List<SysRole> roleList = getSysUser().getRoles();
        for (SysRole r : roleList){
            if (r.getRoleId()==117){
                linelist.setApplyId(getUserId().toString());
                break;
            }
        }
        List<Linelist> list = linelistService.selectList(linelist);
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
    @Log(title = "物料需求清单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Linelist linelist)
    {
        return toAjax(linelistService.insert(linelist));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        Linelist linelist = linelistService.selectById(id);
        mmap.put("linelist", linelist);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "物料需求清单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Linelist linelist)
    {
        return toAjax(linelistService.update(linelist));
    }

    /**
     * 删除
     */
    @Log(title = "物料需求清单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(linelistService.deleteByIds(ids));
    }



    @PostMapping("/chehui")
    @ResponseBody
    public AjaxResult chehui(Long id)
    {
        return toAjax(linelistService.chehuiById(id));
    }



    @GetMapping("/audit/{id}")
    public String audit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("id", id);
        return prefix + "/audit";
    }



    @PostMapping("/audit")
    @ResponseBody
    public AjaxResult auditSave(Linelist linelist)
    {
        if (linelist.getResult().equals("1")){
            linelist.setStatus("20");
        } else {
            linelist.setStatus("10");
        }
        return toAjax(linelistService.update(linelist));
    }


}
