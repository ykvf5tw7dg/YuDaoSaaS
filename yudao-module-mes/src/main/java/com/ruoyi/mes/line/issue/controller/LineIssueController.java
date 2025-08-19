package com.ruoyi.mes.line.issue.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.service.ILineIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/mes/line/issue")
public class LineIssueController extends BaseController
{
    private String prefix = "mes/line/issue";

    @Autowired
    private ILineIssueService lineIssueService;

    @GetMapping()
    public String lineissue()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineIssue lineIssue)
    {
        startPage();
        lineIssue.setIssueType("1");
        List<SysRole> roleList = getSysUser().getRoles();
        for (SysRole r : roleList){
            if (r.getRoleId()==117){
                lineIssue.setApplyId(getUserId().toString());
                break;
            }
        }
        List<LineIssue> list = lineIssueService.selectList(lineIssue);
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
    @Log(title = "发料单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LineIssue lineIssue)
    {
        return toAjax(lineIssueService.insert(lineIssue));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LineIssue lineIssue = lineIssueService.selectById(id);
        mmap.put("lineIssue", lineIssue);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "发料单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LineIssue lineIssue)
    {
        return toAjax(lineIssueService.update(lineIssue));
    }

    /**
     * 删除
     */
    @Log(title = "发料单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(lineIssueService.deleteByIds(ids));
    }



    @GetMapping("/audit/{id}")
    public String audit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("id", id);
        return prefix + "/audit";
    }



    @PostMapping("/audit")
    @ResponseBody
    public AjaxResult auditSave(LineIssue lineIssue)
    {
        if (lineIssue.getResult().equals("1")){
            lineIssue.setStatus("2");
        } else {
            lineIssue.setStatus("1");
        }
        return toAjax(lineIssueService.update(lineIssue));
    }


}
