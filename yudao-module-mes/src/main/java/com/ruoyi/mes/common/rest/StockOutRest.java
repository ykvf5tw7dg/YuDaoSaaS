package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.mes.wms.domain.MesWmsStockOut;
import com.ruoyi.mes.wms.service.IMesWmsStockOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/rest/app/wms/stockOut")
public class StockOutRest {
    @Autowired
    private IMesWmsStockOutService mesWmsStockOutService;

    /**
     * 查询入库列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWmsStockOut mesWmsStockOut) {
        List<MesWmsStockOut> list = mesWmsStockOutService.selectMesWmsStockOutList(mesWmsStockOut);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    /**
     * app领料出库
     * @param code
     * @return
     */
    @PostMapping("/batchInsertMesWmsStockOut")
    @ResponseBody
    public TableDataInfo batchInsertMesWmsStockOut(String code) {
        TableDataInfo rspData = new TableDataInfo();
        try {
            // 调用服务层方法批量插入库存
            startPage();
            int i = mesWmsStockOutService.batchInsertMesWmsStockOut(code);
            // 根据插入结果设置响应信息
            if (i > 0) {
                rspData.setCode(0);
                rspData.setMsg("入库成功");
            }
        } catch (RuntimeException e) {
            rspData.setCode(1);
            rspData.setMsg(e.getMessage());
        }
        return rspData;
    }


}
