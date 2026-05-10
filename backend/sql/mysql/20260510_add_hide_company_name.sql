-- 添加隐藏公司名称字段
-- 职位发布时可选择隐藏公司名称，用于匿名招聘场景
ALTER TABLE `recruit_job_requirement`
ADD COLUMN `hide_company_name` tinyint(1) DEFAULT 0 COMMENT '隐藏公司名称：0-显示，1-隐藏' AFTER `company_info_id`;