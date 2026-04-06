-- =============================================
-- 招聘模块 - 公司地址字段拆分迁移脚本
-- 执行时间：根据数据量，预计 1-5 分钟
-- =============================================

-- 1. 添加新字段
ALTER TABLE recruit_company_info ADD COLUMN area_id INT NULL COMMENT '地区ID（关联 area.csv）' AFTER core_advantages;
ALTER TABLE recruit_company_info ADD COLUMN detail_address VARCHAR(255) NULL COMMENT '详细地址' AFTER area_id;

-- 2. 迁移数据：将 work_location 复制到 detail_address
UPDATE recruit_company_info SET detail_address = work_location WHERE work_location IS NOT NULL AND deleted = 0;

-- 3. 根据 work_location 解析并设置 area_id
-- 直辖市
UPDATE recruit_company_info SET area_id = 110100 WHERE work_location LIKE '%北京%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 310100 WHERE work_location LIKE '%上海%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 120100 WHERE work_location LIKE '%天津%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 500100 WHERE work_location LIKE '%重庆%' AND deleted = 0;

-- 省会及主要城市
UPDATE recruit_company_info SET area_id = 440300 WHERE work_location LIKE '%深圳%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440100 WHERE work_location LIKE '%广州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 330100 WHERE work_location LIKE '%杭州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 320100 WHERE work_location LIKE '%南京%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 510100 WHERE work_location LIKE '%成都%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 420100 WHERE work_location LIKE '%武汉%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 610100 WHERE work_location LIKE '%西安%' AND deleted = 0;

-- 区级地址（优先匹配更精确的）
UPDATE recruit_company_info SET area_id = 440305 WHERE work_location LIKE '%南山区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440304 WHERE work_location LIKE '%福田区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440303 WHERE work_location LIKE '%罗湖区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440306 WHERE work_location LIKE '%宝安区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440307 WHERE work_location LIKE '%龙岗区%' AND deleted = 0;

-- 4. 更新 company_size_id（根据 company_size 字符串值映射）
UPDATE recruit_company_info SET company_size_id = 1 WHERE company_size IN ('1-50人', '1-50', '小于50人') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 2 WHERE company_size IN ('50-100人', '50-100') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 3 WHERE company_size IN ('100-500人', '100-500') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 4 WHERE company_size IN ('500-1000人', '500-1000') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 5 WHERE company_size IN ('1000人以上', '1000+') AND deleted = 0;

-- 5. 删除旧字段（可选，建议保留一段时间后再删除）
-- ALTER TABLE recruit_company_info DROP COLUMN work_location;