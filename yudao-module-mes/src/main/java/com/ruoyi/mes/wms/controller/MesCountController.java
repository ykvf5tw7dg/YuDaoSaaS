package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.mes.wms.service.IMesCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
@Controller
@RequestMapping("/mes/count")
public class MesCountController extends BaseController{
    /**
     * 统计当天的扫码数，生产数以及入库数
     */
    @Autowired
    private IMesCountService mesCountService;


    @PostMapping("/countStockInProductScannedNum")
    @ResponseBody
    public AjaxResult countStockInProductScannedNum() {
        return AjaxResult.success(mesCountService.countStockInProductScannedNum());
    }

    @PostMapping("/countEquipmentData")
    @ResponseBody
    public AjaxResult countEquipmentData() {
        return AjaxResult.success(mesCountService.countEquipmentData());
    }

    /**
     * 统计今天跟昨天的各设备的角阀数据
     * @return
     */
    @PostMapping("/countSeamData")
    @ResponseBody
    public AjaxResult countSeamData() {
        return AjaxResult.success(mesCountService.countSeamData());
    }

    /**
     * 产线统计环缝数据近五天
     */
    @PostMapping("/countSeamLineData")
    @ResponseBody
    public AjaxResult countSeamLineData() {
        return AjaxResult.success(mesCountService.countSeamLineData());
    }

    /**
     * 统计今天跟昨天的各设备的角阀数据
     * @return
     */
    @PostMapping("/countEquData")
    @ResponseBody
    public AjaxResult countTotalData() {
        return AjaxResult.success(mesCountService.countEquData());
    }


}
