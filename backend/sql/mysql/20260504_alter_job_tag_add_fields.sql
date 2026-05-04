-- 职位标签表新增字段
-- 创建时间: 2026-05-04

-- 添加标签类型和权重字段
ALTER TABLE `recruit_job_tag` 
ADD COLUMN `tag_type` varchar(50) DEFAULT NULL COMMENT '标签类型：filter-筛选，display-展示，sort-排序，可多选逗号分隔' AFTER `color`,
ADD COLUMN `weight` int DEFAULT NULL COMMENT '权重（排序标签使用，范围1-100）' AFTER `tag_type`;

-- 迁移现有数据：全部设置为筛选标签
UPDATE `recruit_job_tag` 
SET `tag_type` = 'filter' 
WHERE `tag_type` IS NULL AND `deleted` = 0;