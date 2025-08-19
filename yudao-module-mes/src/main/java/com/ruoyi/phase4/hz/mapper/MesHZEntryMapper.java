package com.ruoyi.phase4.hz.mapper;

import com.ruoyi.phase4.hz.domain.MesHZEntry;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MesHZEntryMapper {


    List<MesHZEntry> getByPid(Long pid);

    int insertEntry(MesHZEntry mesHZEntry);

    /**
     * 批量插入
     *
     * @param list      数据列表
     * @param tableName 表名
     */
    void batchInsert(@Param("list") List<MesHZEntry> list, @Param("tableName") String tableName);


}
