-- CRM 客户表添加企业详情字段
-- 执行时间：根据数据量，约 1-10 分钟

-- 添加企业全称字段
ALTER TABLE crm_customer ADD COLUMN company_name VARCHAR(100) COMMENT '企业全称';

-- 添加公司介绍字段
ALTER TABLE crm_customer ADD COLUMN company_intro TEXT COMMENT '公司介绍';

-- 添加成立时间字段
ALTER TABLE crm_customer ADD COLUMN founded_date DATE COMMENT '成立时间';

-- 添加融资情况字段（字典：crm_funding_status）
ALTER TABLE crm_customer ADD COLUMN funding_status TINYINT COMMENT '融资情况';

-- 添加创始人背景字段
ALTER TABLE crm_customer ADD COLUMN founder_background TEXT COMMENT '创始人背景';

-- 添加联系人姓名字段
ALTER TABLE crm_customer ADD COLUMN contact_name VARCHAR(50) COMMENT '联系人姓名';

-- 添加联系人背景字段
ALTER TABLE crm_customer ADD COLUMN contact_background TEXT COMMENT '联系人背景';