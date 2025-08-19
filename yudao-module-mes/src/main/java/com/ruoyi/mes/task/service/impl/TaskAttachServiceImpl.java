package com.ruoyi.mes.task.service.impl;

import com.ruoyi.mes.task.domain.TaskAttach;
import com.ruoyi.mes.task.mapper.TaskAttachMapper;
import com.ruoyi.mes.task.service.TaskAttachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskAttachServiceImpl implements TaskAttachService {

    @Autowired
    private TaskAttachMapper taskAttachMapper;


    @Override
    public List<TaskAttach> selectList(TaskAttach taskAttach) {
        return taskAttachMapper.selectList(taskAttach);
    }

    @Override
    public int insert(TaskAttach taskAttach) {
        return taskAttachMapper.insert(taskAttach);
    }

    @Override
    public int update(TaskAttach taskAttach) {
        return taskAttachMapper.update(taskAttach);
    }
}
