package com.ruoyi.mes.task.mapper;

import com.ruoyi.mes.task.domain.TaskAttach;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskAttachMapper {

    List<TaskAttach> selectList(TaskAttach taskAttach);

    int insert(TaskAttach taskAttach);

    int update(TaskAttach taskAttach);



}
