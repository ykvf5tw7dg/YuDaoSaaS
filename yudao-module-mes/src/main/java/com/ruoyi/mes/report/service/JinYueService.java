package com.ruoyi.mes.report.service;

import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.report.domain.dto.JinYueDTO;
import com.ruoyi.mes.report.domain.dto.JinYueFourDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueService {

    List<JinYueDTO> listJinYue(JinYueDTO jinYueDTO);
    List<JinYueDTO> listJinYueDESC(JinYueDTO jinYueDTO);

    JinYueDTO getJinYue(Long id, String tableName);

    int updateJinYue(JinYueDTO jinYueDTO);

    int deleteJinYue(Long id, String tableName);

    JinYueDTO getJinYueByCode(JinYueDTO jinYueDTO);

    int addJinYue(JinYueDTO jinYueDTO);

    List<JinYueDTO> getRepeatList(String emptyCode);

    List<JinYueFourDTO> listJinYueByEquCode(JinYueFourDTO jinYueFourDTO);

    /**
     * 导入用户数据
     *
     * @param userList        用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    String importData(List<JinYueDTO> userList, Boolean isUpdateSupport, String operName);

    List<JinYueLogDTO> listJinYueLog(JinYueLogDTO jinYueLogDTO);

    List<JInYueErr> listJinYueErr(JInYueErr jInYueErr);

    List<JinYueDTO> repeat(String tableName);

    List<JinYueDTO> listJinYueNextMonth(List<JinYueDTO> list);

}
