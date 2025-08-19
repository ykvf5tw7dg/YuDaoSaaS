package com.ruoyi.mes.line.inventory.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.line.inventory.domain.LineInventory;
import com.ruoyi.mes.line.inventory.service.ILineInventoryService;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.service.ILineIssueService;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.service.ILineReceiveService;
import com.ruoyi.mes.line.returm.domain.LineReturn;
import com.ruoyi.mes.line.returm.service.ILineReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;


@Controller
@RequestMapping("/mes/line/inventory")
public class LineInventoryController extends BaseController
{
    private String prefix = "mes/line/inventory";

    @Autowired
    private ILineInventoryService lineInventoryService;

    @Autowired
    private ILineReceiveService lineReceiveService;

    @Autowired
    private ILineIssueService lineIssueService;

    @Autowired
    private ILineReturnService lineReturnService;

    @GetMapping()
    public String lineinventory()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineInventory lineInventory)
    {
        startPage();
        List<LineInventory> list = lineInventoryService.selectList(lineInventory);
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
    @Log(title = "盘点单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LineInventory lineInventory)
    {
        return toAjax(lineInventoryService.insert(lineInventory));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LineInventory lineInventory = lineInventoryService.selectById(id);
        mmap.put("lineInventory", lineInventory);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "盘点单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LineInventory lineInventory)
    {
        return toAjax(lineInventoryService.update(lineInventory));
    }

    /**
     * 删除
     */
    @Log(title = "盘点单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(lineInventoryService.deleteByIds(ids));
    }



    @PostMapping("/getQuantity")
    @ResponseBody
    public AjaxResult getQuantity(String materialCode){
        LineReceive lineReceive = new LineReceive();
        lineReceive.setMaterialCode(materialCode);
        List<LineReceive> receiveList = lineReceiveService.selectList(lineReceive);//收料单
        BigDecimal receiveNum = new BigDecimal(0);
        if (receiveList != null && receiveList.size() > 0){
            for (LineReceive r : receiveList){
                receiveNum = receiveNum.add(new BigDecimal(r.getReceiveNum()));
            }
        }

        LineIssue lineIssue = new LineIssue();
        lineIssue.setMaterialCode(materialCode);
        List<LineIssue> issueList = lineIssueService.selectList(lineIssue);//发料单
        BigDecimal issueNum = new BigDecimal(0);
        if (issueList != null && issueList.size() > 0){
            for (LineIssue i : issueList){
                issueNum = issueNum.add(new BigDecimal(i.getIssueNum()));
            }
        }

        LineReturn lineReturn = new LineReturn();
        lineReturn.setMaterialCode(materialCode);
        List<LineReturn> returnList = lineReturnService.selectList(lineReturn);//退料单
        BigDecimal returnNum = new BigDecimal(0);
        if (returnList != null && returnList.size() > 0){
            for (LineReturn r : returnList){
                returnNum = returnNum.add(new BigDecimal(r.getReturnNum()));
            }
        }

        return success("库存数",receiveNum.subtract(issueNum).add(returnNum).toString());
    }


}
