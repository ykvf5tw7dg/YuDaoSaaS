package com.ruoyi.mes.line.opening.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.line.opening.domain.LineOpening;
import com.ruoyi.mes.line.opening.service.ILineOpeningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@Controller
@RequestMapping("/mes/line/opening")
public class LineOpeningController extends BaseController
{
    private String prefix = "mes/line/opening";

    @Autowired
    private ILineOpeningService lineOpeningService;


    @GetMapping()
    public String lineopening()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineOpening lineOpening)
    {
        startPage();
        List<LineOpening> list = lineOpeningService.selectList(lineOpening);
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
    @Log(title = "期初库存单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LineOpening lineOpening)
    {
        return toAjax(lineOpeningService.insert(lineOpening));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LineOpening lineOpening = lineOpeningService.selectById(id);
        mmap.put("lineOpening", lineOpening);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "期初库存单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LineOpening lineOpening)
    {
        return toAjax(lineOpeningService.update(lineOpening));
    }

    /**
     * 删除
     */
    @Log(title = "期初库存单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(lineOpeningService.deleteByIds(ids));
    }



    @Log(title = "期初库存单", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<LineOpening> util = new ExcelUtil<LineOpening>(LineOpening.class);
        List<LineOpening> userList = util.importExcel(file.getInputStream());
        String message = lineOpeningService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }


    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<LineOpening> util = new ExcelUtil<LineOpening>(LineOpening.class);
        return util.importTemplateExcel("期初库存单");
    }


}
