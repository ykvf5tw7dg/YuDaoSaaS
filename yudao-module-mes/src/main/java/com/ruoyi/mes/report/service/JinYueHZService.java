package com.ruoyi.mes.report.service;

import com.ruoyi.mes.report.domain.dto.JinYueHZDTO;
import com.ruoyi.mes.report.domain.dto.JinYueHZDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;

import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueHZService {

    List<JinYueHZDTO> listJinYue(JinYueHZDTO hzdto);
    List<JinYueHZDTO> listJinYueDESC(JinYueHZDTO hzdto);

    JinYueHZDTO getJinYue(Long id, String tableName);

    int updateJinYue(JinYueHZDTO hzdto);

    int deleteJinYue(Long id, String tableName);

    JinYueHZDTO getJinYueByCode(JinYueHZDTO hzdto);

    int addJinYue(JinYueHZDTO hzdto);

    List<JinYueHZDTO> getRepeatList(String emptyCode);

    /**
     * 导入用户数据
     *
     * @param userList        用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    String importData(List<JinYueHZDTO> userList, Boolean isUpdateSupport, String operName);


    List<JinYueHZDTO> repeat(String tableName);

    List<JinYueHZDTO> listJinYueNextMonth(List<JinYueHZDTO> list);

}
