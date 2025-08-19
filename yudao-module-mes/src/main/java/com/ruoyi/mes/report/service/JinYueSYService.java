package com.ruoyi.mes.report.service;

import com.ruoyi.mes.report.domain.dto.JinYueSYDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;

import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
public interface JinYueSYService {

    List<JinYueSYDTO> listJinYue(JinYueSYDTO syDTO);
    List<JinYueSYDTO> listJinYueDESC(JinYueSYDTO syDTO);

    JinYueSYDTO getJinYue(Long id, String tableName);

    int updateJinYue(JinYueSYDTO syDTO);

    int deleteJinYue(Long id, String tableName);

    JinYueSYDTO getJinYueByCode(JinYueSYDTO syDTO);

    int addJinYue(JinYueSYDTO syDTO);

    List<JinYueSYDTO> getRepeatList(String emptyCode);

    /**
     * 导入用户数据
     *
     * @param userList        用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    String importData(List<JinYueSYDTO> userList, Boolean isUpdateSupport, String operName);


    List<JinYueSYDTO> repeat(String tableName);

    List<JinYueSYDTO> listJinYueNextMonth(List<JinYueSYDTO> list);

}
