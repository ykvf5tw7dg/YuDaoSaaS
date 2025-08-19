package com.ruoyi.mes.line.stock.controller;


import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.line.stock.domain.LineStock;
import com.ruoyi.mes.line.stock.service.ILineStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/mes/line/stock")
public class LineStockController extends BaseController
{
    private String prefix = "mes/line/stock";


    @Autowired
    private ILineStockService lineStockService;


    @GetMapping()
    public String linestock()
    {
        return prefix + "/view";
    }

    /**
     * 查询
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LineStock lineStock)
    {
        if (StringUtils.isEmpty(lineStock.getMaterialName())){
            return getDataTable(new ArrayList<>());
        }
        List<LineStock> list = lineStockService.selectList(lineStock);
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNumber = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        return getDataTable(list,pageNumber,pageSize);
    }




    protected TableDataInfo getDataTable(List<?> list, Integer pageNum, Integer pageSize)
    {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        int size = list.size()-(pageNum-1)*pageSize;
        if (pageSize > size ){
            rspData.setRows(list.subList((pageNum-1)*pageSize,list.size()));
        } else {
            rspData.setRows(list.subList((pageNum-1)*pageSize,pageNum*pageSize));
        }

        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }


}
