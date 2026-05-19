package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchConfigDO;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchTemplateDO;
import com.jyc.module.recruit.dal.mysql.RecruitMatchConfigMapper;
import com.jyc.module.recruit.dal.mysql.RecruitMatchTemplateMapper;
import com.jyc.module.recruit.service.MatchTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.MATCH_TEMPLATE_NOT_EXISTS;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.MATCH_TEMPLATE_NAME_EXISTS;

/**
 * 匹配策略模板 Service 实现类
 */
@Service
@Validated
@Slf4j
public class MatchTemplateServiceImpl implements MatchTemplateService {

    @Resource
    private RecruitMatchTemplateMapper matchTemplateMapper;

    @Resource
    private RecruitMatchConfigMapper matchConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createTemplate(RecruitMatchTemplateDO template) {
        // 校验名称唯一
        validateTemplateNameUnique(null, template.getTemplateName());

        // 如果设置为默认模板，先清除其他默认模板
        if (Boolean.TRUE.equals(template.getIsDefault())) {
            clearDefaultTemplate();
        }

        // MyBatis-Plus 自动填充 creator、createTime、tenantId、deleted
        // 插入模板
        matchTemplateMapper.insert(template);

        // 复制默认匹配配置到新模板
        copyDefaultMatchConfigs(template.getId());

        return template.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateTemplate(RecruitMatchTemplateDO template) {
        // 校验存在
        validateTemplateExists(template.getId());
        // 校验名称唯一
        validateTemplateNameUnique(template.getId(), template.getTemplateName());

        // 如果设置为默认模板，先清除其他默认模板
        if (Boolean.TRUE.equals(template.getIsDefault())) {
            clearDefaultTemplate();
        }

        // MyBatis-Plus 自动填充 updater、updateTime
        // 更新模板
        matchTemplateMapper.updateById(template);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTemplate(Long id) {
        // 校验存在
        validateTemplateExists(id);
        
        // 删除模板关联的匹配配置
        deleteMatchConfigsByTemplateId(id);
        
        // 删除模板
        matchTemplateMapper.deleteById(id);
    }

    @Override
    public RecruitMatchTemplateDO getTemplate(Long id) {
        return matchTemplateMapper.selectById(id);
    }

    @Override
    public List<RecruitMatchTemplateDO> getTemplateList() {
        LambdaQueryWrapper<RecruitMatchTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RecruitMatchTemplateDO::getIsDefault)
               .orderByDesc(RecruitMatchTemplateDO::getCreateTime);
        return matchTemplateMapper.selectList(wrapper);
    }

    @Override
    public List<RecruitMatchTemplateDO> getTemplatesByCategory(String categoryTag) {
        LambdaQueryWrapper<RecruitMatchTemplateDO> wrapper = new LambdaQueryWrapper<>();
        if (categoryTag != null && !categoryTag.isEmpty()) {
            wrapper.eq(RecruitMatchTemplateDO::getCategoryTag, categoryTag);
        }
        wrapper.orderByDesc(RecruitMatchTemplateDO::getIsDefault)
               .orderByDesc(RecruitMatchTemplateDO::getCreateTime);
        return matchTemplateMapper.selectList(wrapper);
    }

    @Override
    public RecruitMatchTemplateDO getDefaultTemplate() {
        LambdaQueryWrapper<RecruitMatchTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RecruitMatchTemplateDO::getIsDefault, true);
        wrapper.last("LIMIT 1");
        return matchTemplateMapper.selectOne(wrapper);
    }

    /**
     * 校验模板是否存在
     */
    private void validateTemplateExists(Long id) {
        if (matchTemplateMapper.selectById(id) == null) {
            throw exception(MATCH_TEMPLATE_NOT_EXISTS);
        }
    }

    /**
     * 校验模板名称唯一
     */
    private void validateTemplateNameUnique(Long id, String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        LambdaQueryWrapper<RecruitMatchTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RecruitMatchTemplateDO::getTemplateName, name);
        RecruitMatchTemplateDO template = matchTemplateMapper.selectOne(wrapper);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的模板
        if (id == null) {
            throw exception(MATCH_TEMPLATE_NAME_EXISTS);
        }
        if (!template.getId().equals(id)) {
            throw exception(MATCH_TEMPLATE_NAME_EXISTS);
        }
    }

    /**
     * 清除其他默认模板标记
     */
    private void clearDefaultTemplate() {
        RecruitMatchTemplateDO updateTemplate = new RecruitMatchTemplateDO();
        updateTemplate.setIsDefault(false);
        // MyBatis-Plus 自动填充 updater、updateTime

        LambdaQueryWrapper<RecruitMatchTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RecruitMatchTemplateDO::getIsDefault, true);
        matchTemplateMapper.update(updateTemplate, wrapper);
    }

    /**
     * 复制默认匹配配置到新模板
     */
    private void copyDefaultMatchConfigs(Long templateId) {
        // 查询默认配置（templateId 为 null 且 isDefault 为 true 的配置）
        LambdaQueryWrapper<RecruitMatchConfigDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNull(RecruitMatchConfigDO::getTemplateId);
        wrapper.eq(RecruitMatchConfigDO::getIsDefault, true);
        List<RecruitMatchConfigDO> defaultConfigs = matchConfigMapper.selectList(wrapper);

        if (CollUtil.isEmpty(defaultConfigs)) {
            // 如果没有默认配置，查询所有 templateId 为 null 的配置
            LambdaQueryWrapper<RecruitMatchConfigDO> allWrapper = new LambdaQueryWrapper<>();
            allWrapper.isNull(RecruitMatchConfigDO::getTemplateId);
            defaultConfigs = matchConfigMapper.selectList(allWrapper);
        }

        // 复制配置到新模板
        for (RecruitMatchConfigDO config : defaultConfigs) {
            RecruitMatchConfigDO newConfig = new RecruitMatchConfigDO();
            newConfig.setConfigName(config.getConfigName());
            newConfig.setEntityType(config.getEntityType());
            newConfig.setSection(config.getSection());
            newConfig.setFieldKey(config.getFieldKey());
            newConfig.setFieldLabel(config.getFieldLabel());
            newConfig.setWeight(config.getWeight());
            newConfig.setEnabledMatch(config.getEnabledMatch());
            newConfig.setEnabledStandardize(config.getEnabledStandardize());
            newConfig.setMatchMappingJson(config.getMatchMappingJson());
            newConfig.setSortOrder(config.getSortOrder());
            newConfig.setIsDefault(false); // 复制的配置不是默认配置
            newConfig.setTemplateId(templateId);
            // MyBatis-Plus 自动填充 creator、createTime、tenantId、deleted
            matchConfigMapper.insert(newConfig);
        }

        log.info("复制 {} 条匹配配置到模板 {}", defaultConfigs.size(), templateId);
    }

    /**
     * 删除模板关联的匹配配置
     */
    private void deleteMatchConfigsByTemplateId(Long templateId) {
        LambdaQueryWrapper<RecruitMatchConfigDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RecruitMatchConfigDO::getTemplateId, templateId);
        matchConfigMapper.delete(wrapper);
        log.info("删除模板 {} 关联的匹配配置", templateId);
    }
}