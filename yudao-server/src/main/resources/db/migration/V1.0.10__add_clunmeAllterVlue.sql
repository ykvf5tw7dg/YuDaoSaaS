-- 为 haoka_province 表添加字段
UPDATE  `haoka_province` set `tenant_id` = 1 ;

-- 为 haoka_city 表添加字段
UPDATE  `haoka_city` set `tenant_id` = 1 ;

-- 为 haoka_area 表添加字段
UPDATE  `haoka_area` set `tenant_id` = 1 ;

-- 为 haoka_street 表添加字段
UPDATE  `haoka_street` set `tenant_id` = 1 ;

-- 为 haoka_village 表添加字段
UPDATE  `haoka_village` set `tenant_id` = 1 ;
