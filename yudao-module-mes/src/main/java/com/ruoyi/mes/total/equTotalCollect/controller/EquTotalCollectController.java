package com.ruoyi.mes.total.equTotalCollect.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.mes.total.equCollect.service.EquCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 设备产量统计表
 */
@Controller
@RequestMapping("/mes/total/equTotalCollect")
public class EquTotalCollectController extends BaseController {
    @Autowired
    private EquCollectService equCollectService;

    private String prefix = "mes/total/equTotalCollect";

    @GetMapping()
    public String equTotalCollect() {
        return prefix + "/view";
    }

}
