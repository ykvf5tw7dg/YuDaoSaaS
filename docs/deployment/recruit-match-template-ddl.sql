-- 匹配策略模板表
CREATE TABLE IF NOT EXISTS recruit_match_template (
    id INT AUTO_INCREMENT PRIMARY KEY,
    template_name VARCHAR(100) NOT NULL COMMENT '模板名称',
    category_tag VARCHAR(50) COMMENT '分类标签（求职者类型字典值）',
    description TEXT COMMENT '模板描述',
    is_default BIT DEFAULT 0 COMMENT '是否默认模板',
    tenant_id BIGINT DEFAULT 1 COMMENT '租户ID',
    creator VARCHAR(50) DEFAULT 'system',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updater VARCHAR(50),
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted BIT DEFAULT 0,
    INDEX idx_tenant_deleted (tenant_id, deleted),
    INDEX idx_category_tag (category_tag)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '匹配策略模板表';

-- 扩展匹配配置表：增加模板关联字段
ALTER TABLE recruit_matching_config 
ADD COLUMN template_id INT NULL COMMENT '关联模板ID' AFTER entity_type;

-- 添加索引
ALTER TABLE recruit_matching_config 
ADD INDEX idx_template_id (template_id);