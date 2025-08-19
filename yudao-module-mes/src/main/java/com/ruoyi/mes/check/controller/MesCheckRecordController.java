package com.ruoyi.mes.check.controller;


import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.check.domain.MesCheckRecord;
import com.ruoyi.mes.check.service.IMesCheckRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/mes/check/record")
public class MesCheckRecordController extends BaseController {

    private String prefix = "mes/check/record";

    @Autowired
    private IMesCheckRecordService mesCheckRecordService;

    @GetMapping()
    public String record()
    {
        return prefix + "/view";
    }



    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckRecord mesCheckRecord)
    {
        startPage();
        List<MesCheckRecord> list = mesCheckRecordService.selectMesCheckRecordList(mesCheckRecord);
        return getDataTable(list);
    }


}
