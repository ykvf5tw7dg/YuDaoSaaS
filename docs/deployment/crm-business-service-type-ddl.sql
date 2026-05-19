-- =============================================
-- CRM 商机模块 - 多服务类型字段扩展 DDL
-- 服务类型：1-招聘 2-HR驻场 3-协助运营 4-人力外包
-- =============================================

-- 添加服务类型字段
ALTER TABLE crm_business ADD COLUMN service_type TINYINT DEFAULT 1 COMMENT '服务类型：1-招聘 2-HR驻场 3-协助运营 4-人力外包';

-- 招聘服务相关字段
ALTER TABLE crm_business ADD COLUMN position_name VARCHAR(100) COMMENT '岗位名称';
ALTER TABLE crm_business ADD COLUMN position_type TINYINT COMMENT '岗位类型';
ALTER TABLE crm_business ADD COLUMN salary_range VARCHAR(50) COMMENT '薪资范围';
ALTER TABLE crm_business ADD COLUMN requirement TEXT COMMENT '岗位要求';
ALTER TABLE crm_business ADD COLUMN hiring_count INT COMMENT '招聘人数';
ALTER TABLE crm_business ADD COLUMN urgency_level TINYINT COMMENT '紧急程度';

-- HR驻场服务相关字段
ALTER TABLE crm_business ADD COLUMN onsite_staff_count INT COMMENT '驻场人数';
ALTER TABLE crm_business ADD COLUMN onsite_position VARCHAR(100) COMMENT '驻场岗位';
ALTER TABLE crm_business ADD COLUMN onsite_requirement TEXT COMMENT '驻场要求';

-- 协助运营服务相关字段
ALTER TABLE crm_business ADD COLUMN service_start_date DATE COMMENT '服务开始日期';
ALTER TABLE crm_business ADD COLUMN service_end_date DATE COMMENT '服务结束日期';
ALTER TABLE crm_business ADD COLUMN service_content TEXT COMMENT '服务内容';
ALTER TABLE crm_business ADD COLUMN deliverables TEXT COMMENT '交付物';

-- 人力外包服务相关字段
ALTER TABLE crm_business ADD COLUMN outsource_count INT COMMENT '外包人数';
ALTER TABLE crm_business ADD COLUMN outsource_position_type VARCHAR(100) COMMENT '外包岗位类型';

-- 公共字段
ALTER TABLE crm_business ADD COLUMN news TEXT COMMENT '相关动态';

-- 添加索引
ALTER TABLE crm_business ADD INDEX idx_service_type (service_type);