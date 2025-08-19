package com.ruoyi.mes.QRcode.controller;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.service.IMesQrcodeInfoService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 二维码Controller
 *
 * @author xht
 *
 * @date 2024-12-06
 */
@Controller
@RequestMapping("/qrcode/info")
public class MesQrcodeInfoController extends BaseController
{
    private String prefix = "qrcode/info";

    @Autowired
    private IMesQrcodeInfoService mesQrcodeInfoService;

    @RequiresPermissions("qrcode:info:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/info";
    }

    /**
     * 查询二维码列表
     */
    @RequiresPermissions("qrcode:info:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesQrcodeInfo mesQrcodeInfo)
    {
        startPage();
        List<MesQrcodeInfo> list = mesQrcodeInfoService.selectMesQrcodeInfoList(mesQrcodeInfo);
        return getDataTable(list);
    }

    /**
     * 导出二维码列表
     */
    @RequiresPermissions("qrcode:info:export")
    @Log(title = "二维码", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesQrcodeInfo mesQrcodeInfo)
    {
        List<MesQrcodeInfo> list = mesQrcodeInfoService.selectMesQrcodeInfoList(mesQrcodeInfo);
        ExcelUtil<MesQrcodeInfo> util = new ExcelUtil<MesQrcodeInfo>(MesQrcodeInfo.class);
        return util.exportExcel(list, "二维码数据");
    }

    /**
     * 新增二维码
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存二维码
     */
    @RequiresPermissions("qrcode:info:add")
    @Log(title = "二维码", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesQrcodeInfo mesQrcodeInfo)
    {
        return toAjax(mesQrcodeInfoService.insertMesQrcodeInfo(mesQrcodeInfo));
    }

    /**
     * 修改二维码
     */
    @RequiresPermissions("qrcode:info:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesQrcodeInfo mesQrcodeInfo = mesQrcodeInfoService.selectMesQrcodeInfoById(id);
        mmap.put("mesQrcodeInfo", mesQrcodeInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存二维码
     */
    @RequiresPermissions("qrcode:info:edit")
    @Log(title = "二维码", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesQrcodeInfo mesQrcodeInfo)
    {
        return toAjax(mesQrcodeInfoService.updateMesQrcodeInfo(mesQrcodeInfo));
    }

    /**
     * 删除二维码
     */
    @RequiresPermissions("qrcode:info:remove")
    @Log(title = "二维码", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesQrcodeInfoService.deleteMesQrcodeInfoByIds(ids));
    }

//    @PostMapping("/selectDetailsByCode")
//    @ResponseBody
//    public Map<String, Object> selectDetailsByCode(String code) {
//        Map<String, Object> stringObjectMap = mesQrcodeInfoService.selectDetailsByCode(code);
//        return stringObjectMap;
//    }


    @GetMapping("/getMaxNum/{codeHeader}")
    @ResponseBody
    public String getMaxNum(@PathVariable("codeHeader") String codeHeader) {
        String maxNum = mesQrcodeInfoService.getMaxNum(codeHeader);
        return maxNum;
    }

}
