package com.jyc.module.recruit.service;

import com.jyc.module.recruit.dal.dataobject.RecruitMatchTemplateDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 匹配策略模板 Service 接口
 */
public interface MatchTemplateService {

    /**
     * 创建匹配策略模板
     *
     * @param template 模板信息
     * @return 模板ID
     */
    Long createTemplate(@Valid RecruitMatchTemplateDO template);

    /**
     * 更新匹配策略模板
     *
     * @param template 模板信息
     */
    void updateTemplate(@Valid RecruitMatchTemplateDO template);

    /**
     * 删除匹配策略模板
     *
     * @param id 模板ID
     */
    void deleteTemplate(Long id);

    /**
     * 获取匹配策略模板
     *
     * @param id 模板ID
     * @return 模板信息
     */
    RecruitMatchTemplateDO getTemplate(Long id);

    /**
     * 获取所有匹配策略模板列表
     *
     * @return 模板列表
     */
    List<RecruitMatchTemplateDO> getTemplateList();

    /**
     * 根据分类标签获取模板列表
     *
     * @param categoryTag 分类标签
     * @return 模板列表
     */
    List<RecruitMatchTemplateDO> getTemplatesByCategory(String categoryTag);

    /**
     * 获取默认模板
     *
     * @return 默认模板，如果不存在返回null
     */
    RecruitMatchTemplateDO getDefaultTemplate();
}