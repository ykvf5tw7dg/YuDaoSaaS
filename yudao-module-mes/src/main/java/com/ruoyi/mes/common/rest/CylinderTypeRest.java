package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.mission.domain.MesCylinderType;
import com.ruoyi.mes.mission.service.IMesCylinderTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/rest/app/cylinderType")
public class CylinderTypeRest {
    @Autowired
    private IMesCylinderTypeService cylinderTypeService;

    /**
     * 查询任务
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCylinderType mesCylinderType) {
        startPage();
        List<MesCylinderType> list = cylinderTypeService.selectMesCylinderTypeList(mesCylinderType);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

}
