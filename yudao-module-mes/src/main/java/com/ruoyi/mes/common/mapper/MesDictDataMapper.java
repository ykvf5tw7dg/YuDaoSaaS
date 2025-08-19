package com.ruoyi.mes.common.mapper;

import java.util.List;
import java.util.Map;

/**
 * 字典表 数据层
 *
 * @author ruoyi
 */
public interface MesDictDataMapper
{
    List<Map<String,Object>> selectDictDataList(String sql);
}
