package com.ruoyi.mes.nenghao.mapper;

import com.ruoyi.mes.nenghao.domain.NengHao;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NengHaoMapper {
    List<NengHao> getAllList(String var1);

    List<NengHao> getAllListTime(@Param("mes_code") String var1, @Param("StartTime") String var2, @Param("EndTime") String var3);
}
