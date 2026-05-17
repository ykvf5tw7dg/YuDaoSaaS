package com.jyc.module.recruit.service;

import com.jyc.module.recruit.dal.dataobject.RecruitMatchConfigDO;

import java.util.List;
import java.util.Map;

/**
 * 匹配维度配置 Service 接口
 */
public interface MatchConfigService {

    /**
     * 获取匹配维度配置列表
     *
     * @param entityType 实体类型（可选：resume / position）
     * @return 配置列表
     */
    List<RecruitMatchConfigDO> getMatchingConfigs(String entityType);

    /**
     * 保存匹配维度配置
     *
     * @param body 请求体（JSON 转换的 Map）
     * @return 保存后的配置
     */
    RecruitMatchConfigDO saveMatchingConfig(Map<String, Object> body);

    /**
     * 更新匹配维度配置
     *
     * @param id   配置ID
     * @param body 请求体（JSON 转换的 Map）
     * @return 更新后的配置
     */
    RecruitMatchConfigDO updateMatchingConfig(Long id, Map<String, Object> body);

    /**
     * 删除匹配维度配置
     *
     * @param id 配置ID
     */
    void deleteMatchingConfig(Long id);

    /**
     * 根据简历ID获取简历在各匹配维度的数据摘要
     *
     * @param resumeId 简历ID
     * @return 维度数据摘要 Map（fieldLabel -> value）
     */
    Map<String, Object> getResumeDimensionSummary(Integer resumeId);
}
