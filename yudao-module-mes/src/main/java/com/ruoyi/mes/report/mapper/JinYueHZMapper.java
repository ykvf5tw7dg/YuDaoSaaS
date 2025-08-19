package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.dto.JinYueHZDTO;
import com.ruoyi.mes.report.domain.dto.JinYueHZDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueHZMapper {

    List<JinYueHZDTO> listJinYue(JinYueHZDTO hzDTO);

    List<JinYueHZDTO> listJinYueDESC(JinYueHZDTO hzDTO);

    JinYueHZDTO getJinYue(@Param("id") Long id, @Param("tableName") String tableName);

    JinYueHZDTO getJinYueByCode(JinYueHZDTO hzDTO);

    int updateJinYue(JinYueHZDTO hzDTO);

    int addJinYue(JinYueHZDTO hzDTO);
    int deleteJinYue(@Param("id") Long id,@Param("tableName") String tableName);


    List<JinYueHZDTO> repeat(@Param("tableName") String tableName);

    List<JinYueHZDTO> listJinYueNextMonth(List<JinYueHZDTO> list);

}
