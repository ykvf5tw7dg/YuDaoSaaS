package com.ruoyi.mes.report.sendObj.controller;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.report.sendObj.domain.SendObj;
import com.ruoyi.mes.report.sendObj.service.SendObjService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Created by FanXY on 2024/9/18
 */
@Controller
@RequestMapping("/mes/report/sendObj")
@RequiredArgsConstructor
public class SendObjController extends BaseController {

    private String prefix = "mes/report/sendObj";

    @Autowired
    private SendObjService sendObjService;

    @GetMapping()
    public String sendObj()
    {
        return prefix + "/view";
    }

    /**
     * 查询班组管理列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SendObj sendObj)
    {
        startPage();
        List<SendObj> list = sendObjService.listSendObj(sendObj);
        return getDataTable(list);
    }


    /**
     * 新增班组管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存班组管理
     */
    @Log(title = "新增验证规则", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(SendObj sendObj)
    {
        sendObj.setCreateBy(ShiroUtils.getLoginName());
        sendObj.setCreateTime(DateUtil.now());
        return toAjax(sendObjService.insertSendObj(sendObj));
    }

    /**
     * 修改班组管理
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        SendObj sendObj = sendObjService.getSendObj(id);
        mmap.put("sendObj", sendObj);
        return prefix + "/edit";
    }

    /**
     * 修改保存班组管理
     */
    @Log(title = "修改验证规则", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(SendObj sendObj)
    {
        sendObj.setUpdateBy(ShiroUtils.getLoginName());
        sendObj.setUpdateTime(DateUtil.now());
        return toAjax(sendObjService.updateSendObj(sendObj));
    }

    /**
     * 删除班组管理
     */
    @Log(title = "删除验证规则", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(sendObjService.deleteSendObj(ids));
    }

}
