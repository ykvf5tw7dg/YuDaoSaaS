package com.ruoyi.mes.common.rest;

import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.service.IMesQrcodeInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/rest/app/mesQrcodeInfo")
public class MesQrcodeInfoRest {
    @Autowired
    private IMesQrcodeInfoService mesQrcodeInfoService;

    /**
     * 更新二维码明细信息
     */
    @PostMapping("/updateMesQrcodeInfo")
    @ResponseBody
    public TableDataInfo updateMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo) {
        int i = mesQrcodeInfoService.updateMesQrcodeInfo(mesQrcodeInfo);
        TableDataInfo rspData = new TableDataInfo();
        if (i > 0) {
            rspData.setCode(0);
            rspData.setMsg("更新成功");
        } else {
            rspData.setCode(1);
            rspData.setMsg("更新失败");
        }
        return rspData;
    }

    /**
     *  h5 通过code查询气瓶相关信息
     */
    @PostMapping("/selectDetailsByCode")
    @ResponseBody
    @CrossOrigin(origins = "*")
    public TableDataInfo selectMesQrcodeInfoByCode(String code) {
        Map<String, Object> stringObjectMap = mesQrcodeInfoService.selectDetailsByCode(code);
        TableDataInfo rspData = new TableDataInfo();
        if (ObjectUtil.isNotEmpty(stringObjectMap)) {
            rspData.setCode(0);
            rspData.setMsg("查询成功");
            rspData.setMap(stringObjectMap);
        } else {
            rspData.setCode(1);
            rspData.setMsg("查询失败");
        }
        return rspData;
    }

}
