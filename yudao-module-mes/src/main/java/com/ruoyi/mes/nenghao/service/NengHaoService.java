package com.ruoyi.mes.nenghao.service;

import com.ruoyi.mes.nenghao.domain.NengHao;

import java.util.List;

public interface NengHaoService {
    List<NengHao> getAllList(String var1);

    List<NengHao> getAllListTime(String var1, String var2, String var3);
}
