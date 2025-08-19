package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.service.IMaterialService;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.service.IMesMissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/rest/app/mesMission")
public class MesMissionRest {
    @Autowired
    private IMesMissionService mesMissionService;

    @Autowired
    private IMaterialService materialService;

    /**
     * 查询任务
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesMission mesMission) {
        startPage();
        List<MesMission> list = mesMissionService.selectMesMissionList(mesMission);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }




    /**
     * 查询气瓶名称
     */
    @PostMapping("/selectMaterialList")
    @ResponseBody
    public TableDataInfo list(Material material) {
        startPage();
        List<Material> list = materialService.selectMaterialList(material);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    @PostMapping("/insertMesMission")
    @ResponseBody
    public TableDataInfo add(MesMission mesMission) {
        TableDataInfo rspData = new TableDataInfo();
        mesMission.setCreateTime(DateUtils.getNowDate());
        int i = mesMissionService.insertMesMission(mesMission);
        if (i > 0) {
            rspData.setCode(0);
            rspData.setMsg("更新成功");
        } else {
            rspData.setCode(1);
            rspData.setMsg("更新失败");
        }
        return rspData;
    }




}
