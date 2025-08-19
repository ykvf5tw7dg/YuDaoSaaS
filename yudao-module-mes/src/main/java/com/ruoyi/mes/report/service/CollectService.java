package com.ruoyi.mes.report.service;

import com.ruoyi.mes.report.domain.dto.CollectOtherDTO;
import com.ruoyi.mes.report.domain.po.Collect;
import com.ruoyi.mes.report.domain.vo.CollectVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by FanXY on 2024/9/12
 */
public interface CollectService {

    List<Collect> listCollect(Collect collect);

    Collect getCollect(Long id, String tableName);
    Collect getCollectByBarCode(String barCode, String tableName);

    int insertCollect(Collect collect);

    int updateCollect(CollectVO collectVO,String tableName);

    int deleteCollect(String ids);

    List<CollectOtherDTO> listByA1(@Param("tableName") String tableName);

    List<CollectOtherDTO> listByA2(@Param("tableName") String tableName);

}
