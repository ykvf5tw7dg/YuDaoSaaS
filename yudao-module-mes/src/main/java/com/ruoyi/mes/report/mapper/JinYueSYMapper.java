package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.dto.JinYueSYDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.dto.JinYueSYDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueSYMapper {

    List<JinYueSYDTO> listJinYue(JinYueSYDTO syDTO);

    List<JinYueSYDTO> listJinYueDESC(JinYueSYDTO syDTO);

    JinYueSYDTO getJinYue(@Param("id") Long id, @Param("tableName") String tableName);

    JinYueSYDTO getJinYueByCode(JinYueSYDTO syDTO);

    int updateJinYue(JinYueSYDTO syDTO);

    int addJinYue(JinYueSYDTO syDTO);
    int deleteJinYue(@Param("id") Long id,@Param("tableName") String tableName);


    List<JinYueSYDTO> repeat(@Param("tableName") String tableName);

    List<JinYueSYDTO> listJinYueNextMonth(List<JinYueSYDTO> list);

}
