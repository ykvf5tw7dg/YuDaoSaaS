package com.ruoyi.mes.common.mapper;


import com.ruoyi.mes.common.domain.EmqxLog;

import java.util.List;

/**
 * 字典表 数据层
 *
 * @author ruoyi
 */
public interface EmqxLogMapper
{
    List<EmqxLog> selectList(String tableName);
}
