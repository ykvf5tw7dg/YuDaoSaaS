package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchConfigDO;
import com.jyc.module.recruit.dal.dataobject.ResumeLlmStandardizeDO;
import com.jyc.module.recruit.dal.mysql.RecruitMatchConfigMapper;
import com.jyc.module.recruit.dal.mysql.ResumeLlmStandardizeMapper;
import com.jyc.module.recruit.service.MatchConfigService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 匹配维度配置 Service 实现类
 */
@Service
@Slf4j
public class MatchConfigServiceImpl implements MatchConfigService {

    private static final ErrorCode MATCH_CONFIG_NOT_FOUND = new ErrorCode(1_001_701, "匹配维度配置不存在");

    @Resource
    private RecruitMatchConfigMapper matchConfigMapper;

    @Resource
    private ResumeLlmStandardizeMapper llmStandardizeMapper;

    @Override
    public List<RecruitMatchConfigDO> getMatchingConfigs(String entityType) {
        LambdaQueryWrapper<RecruitMatchConfigDO> wrapper = new LambdaQueryWrapper<>();
        if (entityType != null && !entityType.isEmpty()) {
            wrapper.eq(RecruitMatchConfigDO::getEntityType, entityType);
        }
        wrapper.orderByAsc(RecruitMatchConfigDO::getSortOrder);
        return matchConfigMapper.selectList(wrapper);
    }

    @Override
    public RecruitMatchConfigDO saveMatchingConfig(Map<String, Object> body) {
        RecruitMatchConfigDO config = mapToDO(body);
        config.setCreateTime(LocalDateTime.now());
        config.setCreator("1");
        config.setTenantId(TenantContextHolder.getTenantId());
        config.setDeleted(false);
        matchConfigMapper.insert(config);
        return config;
    }

    @Override
    public RecruitMatchConfigDO updateMatchingConfig(Long id, Map<String, Object> body) {
        RecruitMatchConfigDO existing = matchConfigMapper.selectById(id);
        if (existing == null) {
            throw exception(MATCH_CONFIG_NOT_FOUND);
        }
        RecruitMatchConfigDO config = mapToDO(body);
        config.setId(id);
        config.setUpdateTime(LocalDateTime.now());
        config.setUpdater("1");
        matchConfigMapper.updateById(config);
        return matchConfigMapper.selectById(id);
    }

    @Override
    public void deleteMatchingConfig(Long id) {
        RecruitMatchConfigDO existing = matchConfigMapper.selectById(id);
        if (existing == null) {
            throw exception(MATCH_CONFIG_NOT_FOUND);
        }
        matchConfigMapper.deleteById(id);
    }

    @Override
    public Map<String, Object> getResumeDimensionSummary(Integer resumeId) {
        // 1. 查询简历的 LLM 标准化分析数据
        LambdaQueryWrapper<ResumeLlmStandardizeDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ResumeLlmStandardizeDO::getResumeId, resumeId);
        wrapper.orderByDesc(ResumeLlmStandardizeDO::getCreateTime);
        wrapper.last("LIMIT 1");
        ResumeLlmStandardizeDO standardize = llmStandardizeMapper.selectOne(wrapper);

        if (standardize == null || standardize.getAnalysisData() == null) {
            return new LinkedHashMap<>();
        }

        // 2. 解析 analysis_data JSON
        JSONObject analysisData;
        try {
            analysisData = JSON.parseObject(standardize.getAnalysisData());
        } catch (Exception e) {
            log.warn("解析简历 analysis_data 失败, resumeId: {}", resumeId, e);
            return new LinkedHashMap<>();
        }

        // 3. 查询所有启用匹配的配置
        LambdaQueryWrapper<RecruitMatchConfigDO> configWrapper = new LambdaQueryWrapper<>();
        configWrapper.eq(RecruitMatchConfigDO::getEnabledMatch, true);
        configWrapper.orderByAsc(RecruitMatchConfigDO::getSortOrder);
        List<RecruitMatchConfigDO> configs = matchConfigMapper.selectList(configWrapper);

        // 4. 根据 match_mapping_json 提取对应字段的值
        Map<String, Object> summary = new LinkedHashMap<>();
        for (RecruitMatchConfigDO config : configs) {
            String fieldKey = config.getFieldKey();
            String fieldLabel = config.getFieldLabel();
            if (fieldKey == null || fieldKey.isEmpty()) {
                continue;
            }

            Object value = null;

            // 优先使用 match_mapping_json 中的路径提取
            String mappingJson = config.getMatchMappingJson();
            if (mappingJson != null && !mappingJson.isEmpty()) {
                try {
                    // mapping_json 可能是数组或单个对象
                    Object mappingObj = JSON.parse(mappingJson);
                    if (mappingObj instanceof com.alibaba.fastjson.JSONArray) {
                        com.alibaba.fastjson.JSONArray mappings = (com.alibaba.fastjson.JSONArray) mappingObj;
                        for (int i = 0; i < mappings.size() && value == null; i++) {
                            JSONObject mapping = mappings.getJSONObject(i);
                            String section = mapping.getString("resume_section");
                            String field = mapping.getString("resume_field");
                            if (section != null && field != null) {
                                String fullPath = section + "." + field;
                                Object extracted = extractByPath(analysisData, fullPath);
                                if (extracted != null) {
                                    value = extracted;
                                }
                            }
                        }
                    } else if (mappingObj instanceof JSONObject) {
                        JSONObject mapping = (JSONObject) mappingObj;
                        String section = mapping.getString("resume_section");
                        String field = mapping.getString("resume_field");
                        if (section != null && field != null) {
                            String fullPath = section + "." + field;
                            Object extracted = extractByPath(analysisData, fullPath);
                            if (extracted != null) {
                                value = extracted;
                            }
                        }
                    }
                } catch (Exception e) {
                    log.debug("解析 match_mapping_json 失败, configId: {}", config.getId(), e);
                }
            }

            // 如果 mapping 提取失败，直接用 fieldKey 从 analysisData 提取
            if (value == null) {
                value = extractByPath(analysisData, fieldKey);
            }

            // 使用 configName 作为 key，前端用它来查找
            String configName = config.getConfigName();
            if (configName != null && !configName.isEmpty()) {
                summary.put(configName, value != null ? value : "");
            }
        }

        return summary;
    }

    /**
     * 将前端提交的 Map 转换为 DO
     */
    private RecruitMatchConfigDO mapToDO(Map<String, Object> body) {
        RecruitMatchConfigDO config = new RecruitMatchConfigDO();

        if (body.containsKey("id")) {
            Object idObj = body.get("id");
            if (idObj instanceof Number) {
                config.setId(((Number) idObj).longValue());
            }
        }
        if (body.containsKey("configName")) {
            config.setConfigName(String.valueOf(body.get("configName")));
        }
        if (body.containsKey("entityType")) {
            config.setEntityType(String.valueOf(body.get("entityType")));
        }
        if (body.containsKey("entity_type")) {
            config.setEntityType(String.valueOf(body.get("entity_type")));
        }
        if (body.containsKey("section")) {
            config.setSection(String.valueOf(body.get("section")));
        }
        if (body.containsKey("fieldKey")) {
            config.setFieldKey(String.valueOf(body.get("fieldKey")));
        }
        if (body.containsKey("field_key")) {
            config.setFieldKey(String.valueOf(body.get("field_key")));
        }
        if (body.containsKey("fieldLabel")) {
            config.setFieldLabel(String.valueOf(body.get("fieldLabel")));
        }
        if (body.containsKey("field_label")) {
            config.setFieldLabel(String.valueOf(body.get("field_label")));
        }
        if (body.containsKey("weight")) {
            Object w = body.get("weight");
            if (w instanceof Number) {
                config.setWeight(((Number) w).doubleValue());
            }
        }
        if (body.containsKey("enabledMatch")) {
            Object em = body.get("enabledMatch");
            config.setEnabledMatch(em instanceof Boolean ? (Boolean) em : Boolean.valueOf(String.valueOf(em)));
        }
        if (body.containsKey("enabled_match")) {
            Object em = body.get("enabled_match");
            config.setEnabledMatch(em instanceof Boolean ? (Boolean) em : Boolean.valueOf(String.valueOf(em)));
        }
        if (body.containsKey("enabledStandardize")) {
            Object es = body.get("enabledStandardize");
            config.setEnabledStandardize(es instanceof Boolean ? (Boolean) es : Boolean.valueOf(String.valueOf(es)));
        }
        if (body.containsKey("enabled_standardize")) {
            Object es = body.get("enabled_standardize");
            config.setEnabledStandardize(es instanceof Boolean ? (Boolean) es : Boolean.valueOf(String.valueOf(es)));
        }
        if (body.containsKey("matchMappingJson")) {
            config.setMatchMappingJson(String.valueOf(body.get("matchMappingJson")));
        }
        if (body.containsKey("match_mapping_json")) {
            config.setMatchMappingJson(String.valueOf(body.get("match_mapping_json")));
        }
        if (body.containsKey("sortOrder")) {
            Object so = body.get("sortOrder");
            config.setSortOrder(so instanceof Number ? ((Number) so).intValue() : Integer.valueOf(String.valueOf(so)));
        }
        if (body.containsKey("sort_order")) {
            Object so = body.get("sort_order");
            config.setSortOrder(so instanceof Number ? ((Number) so).intValue() : Integer.valueOf(String.valueOf(so)));
        }
        if (body.containsKey("isDefault")) {
            Object d = body.get("isDefault");
            config.setIsDefault(d instanceof Boolean ? (Boolean) d : Boolean.valueOf(String.valueOf(d)));
        }
        if (body.containsKey("is_default")) {
            Object d = body.get("is_default");
            config.setIsDefault(d instanceof Boolean ? (Boolean) d : Boolean.valueOf(String.valueOf(d)));
        }

        return config;
    }

    /**
     * 按路径从 JSON 对象中提取值
     * 支持点分隔的多级路径，如 "personal_info.name"
     */
    private Object extractByPath(JSONObject root, String path) {
        if (root == null || path == null || path.isEmpty()) {
            return null;
        }
        String[] parts = path.split("\\.");
        Object current = root;
        for (String part : parts) {
            if (current instanceof JSONObject) {
                current = ((JSONObject) current).get(part);
                if (current == null) {
                    return null;
                }
            } else {
                return null;
            }
        }
        return current;
    }
}
