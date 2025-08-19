package com.ruoyi.mes.common.mapper;


import com.ruoyi.mes.common.domain.MesEmqx;
import com.ruoyi.mes.common.domain.Mqtt;
import com.ruoyi.mes.group.domain.Group;

import java.util.List;

/**
 * 字典表 数据层
 *
 * @author ruoyi
 */
public interface EmqxMapper
{
    List<MesEmqx> selectList();
    int insertMesEmqx(MesEmqx mesEmqx);
}
