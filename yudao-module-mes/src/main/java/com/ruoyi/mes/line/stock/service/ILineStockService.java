package com.ruoyi.mes.line.stock.service;


import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.stock.domain.LineStock;

import java.util.List;


public interface ILineStockService
{

    /**
     * 查询
     * 
     * @param lineStock
     *
     * @return
     */
    public List<LineStock> selectList(LineStock lineStock);



}
