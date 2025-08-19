package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.dto.JinYueDTO;
import com.ruoyi.mes.report.domain.dto.JinYueFourDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import javax.validation.constraints.Size;
import java.util.List;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueMapper {

    List<JinYueDTO> listJinYue(JinYueDTO jinYueDTO);

    List<JinYueFourDTO> listJinYueByEquCode(JinYueFourDTO jinYueFourDTO);

    List<JinYueDTO> listJinYueDESC(JinYueDTO jinYueDTO);

    JinYueDTO getJinYue(@Param("id") Long id, @Param("tableName") String tableName);

    JinYueDTO getJinYueByCode(JinYueDTO jinYueDTO);

    int updateJinYue(JinYueDTO jinYueDTO);

    int addJinYue(JinYueDTO jinYueDTO);
    int deleteJinYue(@Param("id") Long id,@Param("tableName") String tableName);

    @Select("select id ,title,old_data as oldData, new_data as newData,update_time as updateTime, update_by as updateBy from mes_recept_log")
    List<JinYueLogDTO> listJinYueLog(JinYueLogDTO jinYueLogDTO);

    List<JInYueErr> listJInYueErr(JInYueErr jInYueErr);

    List<JinYueDTO> repeat(@Param("tableName") String tableName);

    List<JinYueDTO> listJinYueNextMonth(List<JinYueDTO> list);

}
