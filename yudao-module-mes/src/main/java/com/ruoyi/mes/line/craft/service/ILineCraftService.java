package com.ruoyi.mes.line.craft.service;


import com.ruoyi.mes.line.craft.domain.LineCraft;

import java.util.List;


public interface ILineCraftService
{

    /**
     * 查询
     * 
     * @param lineCraft
     *
     * @return
     */
    public List<LineCraft> selectList(LineCraft lineCraft);



}
