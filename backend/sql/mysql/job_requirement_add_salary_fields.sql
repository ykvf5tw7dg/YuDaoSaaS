-- 职位表新增薪资结构化字段
-- 日期: 2026-05-08
-- 说明: 将薪资范围从单一字符串拆分为结构化字段，支持后续薪资搜索、筛选、统计和排序

ALTER TABLE `recruit_job_requirement`
  ADD COLUMN `salary_min` INT DEFAULT NULL COMMENT '最低薪资（单位：K/月）' AFTER `salary_range`,
  ADD COLUMN `salary_max` INT DEFAULT NULL COMMENT '最高薪资（单位：K/月）' AFTER `salary_min`,
  ADD COLUMN `salary_months` INT DEFAULT 12 COMMENT '年薪月数（默认12薪）' AFTER `salary_max`;

-- 数据回填：从已有的 salary_range 字符串解析填充
-- 匹配格式: "X-YK" → salary_min=X, salary_max=Y
-- 匹配格式: "X-YK·N薪" → salary_min=X, salary_max=Y, salary_months=N
-- 匹配格式: "XK" → salary_min=X (仅最低薪资)
-- 匹配格式: "面议" → 保持 NULL

UPDATE `recruit_job_requirement`
SET
  `salary_min` = CAST(REGEXP_SUBSTR(`salary_range`, '^([0-9]+)') AS UNSIGNED),
  `salary_max` = CAST(REGEXP_SUBSTR(`salary_range`, '-([0-9]+)K', 1, 1, '', '$1') AS UNSIGNED)
WHERE `salary_range` IS NOT NULL
  AND `salary_range` REGEXP '^[0-9]+-[0-9]+K';

UPDATE `recruit_job_requirement`
SET
  `salary_min` = CAST(REGEXP_SUBSTR(`salary_range`, '^([0-9]+)') AS UNSIGNED)
WHERE `salary_range` IS NOT NULL
  AND `salary_range` REGEXP '^[0-9]+K$';

UPDATE `recruit_job_requirement`
SET `salary_months` = CAST(REGEXP_SUBSTR(`salary_range`, '·([0-9]+)薪', 1, 1, '', '$1') AS UNSIGNED)
WHERE `salary_range` REGEXP '·[0-9]+薪';
