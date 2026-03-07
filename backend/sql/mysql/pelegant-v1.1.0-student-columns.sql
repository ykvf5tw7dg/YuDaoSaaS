-- 学生表新增字段迁移脚本
-- 版本: v1.1.0
-- 描述: 为学生表添加性别、状态和就业状态字段

ALTER TABLE `pelegant_student` 
ADD COLUMN `gender` VARCHAR(10) COMMENT '性别',
ADD COLUMN `status` INTEGER COMMENT '状态: 1-active, 2-inactive, 3-graduated',
ADD COLUMN `employment_status` VARCHAR(50) COMMENT '就业状态';

-- 更新记录
-- 2025-06-03 添加学生表三个新字段
