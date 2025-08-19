package com.ruoyi.mes.QRcode.controller;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.QRcode.domain.MesQrcode;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.service.IMesQrcodeInfoService;
import com.ruoyi.mes.QRcode.service.IMesQrcodeService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 二维码Controller
 *
 * @author ruoyi
 * @date 2024-12-05
 */
@Controller
@RequestMapping("/mes/qrcode")
public class MesQrcodeController extends BaseController
{
    private String prefix = "mes/qrcode";

    @Autowired
    private IMesQrcodeService mesQrcodeService;

    @Autowired
    private IMesQrcodeInfoService mesQrcodeInfoService;

//    @RequiresPermissions("mes:qrcode:view")
    @GetMapping()
    public String qrcode()
    {
        return prefix + "/view";
    }

    @GetMapping("/useRecord")
    public String useRecord()
    {
        return prefix + "/useRecord";
    }

    /**
     * 查询二维码列表
     */
//    @RequiresPermissions("mes:qrcode:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesQrcode mesQrcode)
    {
        startPage();
        List<MesQrcode> list = mesQrcodeService.selectMesQrcodeList(mesQrcode);
        return getDataTable(list);
    }

    /**
     * 导出二维码列表
     */
//    @RequiresPermissions("mes:qrcode:export")
    @Log(title = "二维码", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesQrcode mesQrcode)
    {
        List<MesQrcode> list = mesQrcodeService.selectMesQrcodeList(mesQrcode);
        ExcelUtil<MesQrcode> util = new ExcelUtil<MesQrcode>(MesQrcode.class);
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


    @GetMapping("exportPdf/{id}")
    @ResponseBody
    public AjaxResult exportPdf(@PathVariable("id") Long id) {
        int i = mesQrcodeService.exportPdf(id);
        if (i > 0) {
            return AjaxResult.success();
        }else {
            return AjaxResult.error("导出失败，文件正被使用，请关闭文件后重试");
        }
    }

    /**
     * 新增保存二维码
     */
//    @RequiresPermissions("mes:qrcode:add")
    @Log(title = "二维码", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesQrcode mesQrcode)
    {
        return AjaxResult.success(mesQrcodeService.insertMesQrcode(mesQrcode));
    }

    /**
     * 修改二维码
     */
    @RequiresPermissions("mes:qrcode:edit")
    @GetMapping("/edit/{code}")
    public String edit(@PathVariable("code") String code, ModelMap mmap)
    {
//        List<MesQrcode> mesQrcodes = mesQrcodeService.selectMesQrcodeByCode(code);
        mmap.put("code", code);
        return prefix + "/info/view";
    }

    @GetMapping("/print/{id}")
    public String print(@PathVariable("id") String id, ModelMap mmap)
    {
//        List<MesQrcode> mesQrcodes = mesQrcodeService.selectMesQrcodeByCode(code);
        mmap.put("mainId", id);
        return prefix + "/print";
    }

    @PostMapping("/getPrintList")
    @ResponseBody
    public TableDataInfo getPrintList(Long qrId)
    {
        startPage();
        MesQrcodeInfo mesQrcodeInfo = new MesQrcodeInfo();
        mesQrcodeInfo.setQrId(qrId);
        List<MesQrcodeInfo> list = mesQrcodeInfoService.selectMesQrcodeInfoList(mesQrcodeInfo);
        return getDataTable(list);
    }


    /**
     * 修改保存二维码
     */
    @RequiresPermissions("mes:qrcode:edit")
    @Log(title = "二维码", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesQrcode mesQrcode)
    {
        return toAjax(mesQrcodeService.updateMesQrcode(mesQrcode));
    }

    /**
     * 删除二维码
     */
    @RequiresPermissions("mes:qrcode:remove")
    @Log(title = "二维码", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesQrcodeService.deleteMesQrcodeByIds(ids));
    }
}
