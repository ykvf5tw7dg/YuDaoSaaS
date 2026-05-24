-- =============================================
-- 招聘模块 - 匹配维度配置与校准
-- 适用环境：生产环境 MySQL 数据库
-- 创建时间：2026-05-13
-- =============================================

-- 1. 匹配维度配置表
CREATE TABLE IF NOT EXISTS recruit_matching_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    config_name VARCHAR(128) NOT NULL DEFAULT '默认配置' COMMENT '配置名称',
    entity_type VARCHAR(32) NOT NULL COMMENT '实体类型: resume|position',
    section VARCHAR(64) NOT NULL COMMENT '标准化section',
    field_key VARCHAR(64) NOT NULL COMMENT '标准化field',
    field_label VARCHAR(64) COMMENT '前端显示名称',
    prompt_template TEXT COMMENT 'LLM标准化prompt模板(预留)',
    enabled_standardize TINYINT DEFAULT 1 COMMENT '启用标准化',
    enabled_match TINYINT DEFAULT 1 COMMENT '启用匹配',
    weight DOUBLE DEFAULT 0.1 COMMENT '匹配权重',
    match_mapping_json TEXT COMMENT '匹配映射JSON',
    sort_order INT DEFAULT 0 COMMENT '排序',
    is_default TINYINT DEFAULT 0 COMMENT '系统默认',
    creator VARCHAR(64) DEFAULT 'system' COMMENT '创建人',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updater VARCHAR(64) COMMENT '更新人',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    tenant_id BIGINT DEFAULT 1 COMMENT '租户ID'
) COMMENT '匹配维度配置';

-- 2. 匹配校准表
CREATE TABLE IF NOT EXISTS recruit_match_calibration (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    resume_id BIGINT NOT NULL COMMENT '简历ID',
    job_id BIGINT NOT NULL COMMENT '岗位ID',
    direction VARCHAR(16) DEFAULT 'resume_to_job' COMMENT '方向: resume_to_job|job_to_resume',
    match_score DOUBLE COMMENT '算法原始匹配分',
    calibrated_score DOUBLE COMMENT 'HR校准分数',
    calibrator VARCHAR(64) COMMENT '校准人',
    calibrate_reason TEXT COMMENT '校准原因',
    is_cross_industry TINYINT DEFAULT 0 COMMENT '跨行业标志',
    cross_industry_note TEXT COMMENT '跨行业说明',
    creator VARCHAR(64) DEFAULT 'system' COMMENT '创建人',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updater VARCHAR(64) COMMENT '更新人',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    tenant_id BIGINT DEFAULT 1 COMMENT '租户ID',
    UNIQUE KEY uk_resume_job_direction (resume_id, job_id, direction)
) COMMENT '匹配校准记录';

-- 3. 默认维度配置
INSERT IGNORE INTO recruit_matching_config
    (config_name, entity_type, section, field_key, field_label, enabled_standardize, enabled_match, weight, sort_order, is_default, match_mapping_json, tenant_id, creator)
VALUES
    ('默认配置1', 'position', '技能要求', '核心技能', '核心技能', 1, 1, 0.30, 1, 1,
     '[{"resume_section":"能力评估","resume_field":"核心技能"},{"resume_section":"能力评估","resume_field":"技术栈"}]', 1, 'system'),
    ('默认配置2', 'position', '技能要求', '技术栈', '技术栈', 1, 1, 0.20, 2, 1,
     '[{"resume_section":"能力评估","resume_field":"技术栈"},{"resume_section":"能力评估","resume_field":"核心技能"}]', 1, 'system'),
    ('默认配置3', 'position', '经验要求', '行业背景', '行业背景', 1, 1, 0.15, 3, 1,
     '[{"resume_section":"经验分析","resume_field":"行业背景"},{"resume_section":"经验分析","resume_field":"职能经历"}]', 1, 'system'),
    ('默认配置4', 'position', '经验要求', '工作年限', '工作年限', 1, 1, 0.10, 4, 1,
     '[{"resume_section":"基本信息摘要","resume_field":"工作年限"}]', 1, 'system'),
    ('默认配置5', 'position', '教育要求', '学历要求', '学历要求', 1, 1, 0.15, 5, 1,
     '[{"resume_section":"教育背景","resume_field":"最高学历"},{"resume_section":"基本信息摘要","resume_field":"学历"}]', 1, 'system'),
    ('默认配置6', 'position', '软性要求', '软技能', '软技能', 1, 1, 0.10, 6, 1,
     '[{"resume_section":"能力评估","resume_field":"软技能"}]', 1, 'system');
