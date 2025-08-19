package com.ruoyi.mes.retrospect.service;

import com.ruoyi.mes.retrospect.domain.Retrospect;

import java.util.List;

/**
 * 加工任务Service接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface IRetrospectService
{
    /**
     * 查询加工任务列表
     * 
     * @param retrospect 加工任务
     * @return 加工任务集合
     */
    List<Retrospect> selectRetrospectList(Retrospect retrospect);

}
