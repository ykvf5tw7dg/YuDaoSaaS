package com.ruoyi.mes.report.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.report.domain.po.QREqu;
import com.ruoyi.mes.report.service.QREquService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Created by FanXY on 2024/9/23
 */
@Controller
@RequestMapping("/mes/report/QREqu")
public class QREquController extends BaseController {

    private String prefix = "mes/report/QREqu";
    @Autowired
    private QREquService qrEquService;

    @GetMapping()
    public String jinYueErr(){
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(QREqu qrEqu){
        startPage();
        List<QREqu> list = qrEquService.listQREqu(qrEqu);
        return getDataTable(list);
    }

    @GetMapping("/add")
    public String add(){
        return prefix + "/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public AjaxResult add(QREqu qrEqu){
        if (ObjectUtil.isEmpty(qrEqu.getEquTypeNameAbb()) || ObjectUtil.isEmpty(qrEqu.getEquTypeName())){
            return AjaxResult.error("设备类型和车间简称不能为空");
        }
        qrEqu.setCreateTime(DateUtil.now());
        return toAjax(qrEquService.addQREqu(qrEqu));
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap){
        QREqu qrEqu = qrEquService.getQREqu(id);
        mmap.put("qrEqu", qrEqu);
        return prefix + "/edit";
    }

    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult edit(QREqu qrEqu){
        if (ObjectUtil.isEmpty(qrEqu.getEquTypeNameAbb()) || ObjectUtil.isEmpty(qrEqu.getEquTypeName())){
            return AjaxResult.error("设备类型和车间简称不能为空");
        }
        qrEqu.setUpdateTime(DateUtil.now());
        return toAjax(qrEquService.updateQREqu(qrEqu));
    }

    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids){
        return toAjax(qrEquService.deleteQREqu(ids));
    }


}
