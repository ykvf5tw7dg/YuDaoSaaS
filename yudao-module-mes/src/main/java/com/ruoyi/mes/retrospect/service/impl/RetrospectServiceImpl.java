package com.ruoyi.mes.retrospect.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.retrospect.domain.Retrospect;
import com.ruoyi.mes.retrospect.mapper.RetrospectMapper;
import com.ruoyi.mes.retrospect.service.IRetrospectService;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.mapper.MesTaskMapper;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 加工任务Service业务层处理
 * 
 * @author robin
 * @date 2022-03-21
 */
@Service
public class RetrospectServiceImpl implements IRetrospectService
{
    @Autowired
    private RetrospectMapper retrospectMapper;


    /**
     * 查询加工任务列表
     * 
     * @param retrospect 加工任务
     * @return 加工任务
     */
    @Override
    public List<Retrospect> selectRetrospectList(Retrospect retrospect)
    {
        return retrospectMapper.selectRetrospectList(retrospect);
    }

}
