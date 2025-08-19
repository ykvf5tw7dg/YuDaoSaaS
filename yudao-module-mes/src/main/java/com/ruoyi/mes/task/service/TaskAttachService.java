package com.ruoyi.mes.task.service;

import com.ruoyi.mes.task.domain.TaskAttach;

import java.util.List;

public interface TaskAttachService {

    List<TaskAttach> selectList(TaskAttach taskAttach);

    int insert(TaskAttach taskAttach);

    int update(TaskAttach taskAttach);

}
