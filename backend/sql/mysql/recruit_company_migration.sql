-- =============================================
-- 招聘模块 - 公司地址字段拆分迁移脚本
-- 适用环境：生产环境 MySQL 数据库
-- 执行时间：根据数据量，预计 1-5 分钟
-- 创建时间：2026-04-06
-- =============================================

-- =============================================
-- 第一部分：表结构变更
-- =============================================

-- 1.1 添加新字段
ALTER TABLE recruit_company_info
    ADD COLUMN area_id INT NULL COMMENT '地区ID（关联 area.csv）' AFTER core_advantages,
    ADD COLUMN detail_address VARCHAR(255) NULL COMMENT '详细地址' AFTER area_id,
    ADD COLUMN industry_id INT NULL COMMENT '行业ID（字典值）' AFTER industry,
    ADD COLUMN company_size_id INT NULL COMMENT '公司规模ID（字典值）' AFTER company_size;

-- 1.2 修改旧字段注释（可选，保留兼容性）
ALTER TABLE recruit_company_info
    MODIFY COLUMN work_location VARCHAR(255) NULL COMMENT '工作地点（旧字段，兼容保留）';

-- =============================================
-- 第二部分：字典数据初始化
-- =============================================

-- 2.1 添加字典类型
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time)
VALUES ('公司所属行业', 'recruit_company_industry', 0, '', '1', NOW(), '1', NOW(), false, '1970-01-01 00:00:00');

INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time)
VALUES ('公司规模', 'recruit_company_size', 0, '', '1', NOW(), '1', NOW(), false, '1970-01-01 00:00:00');

-- 2.2 添加行业字典数据
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES
(1, '新材料', '1', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(2, '新能源', '2', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(3, '半导体', '3', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(4, '智能制造', '4', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(5, '生物科技', '5', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(6, 'AI应用与大模型', '6', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(7, 'AI硬件与机器人', '7', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(8, '互联网与电商', '8', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(9, '科技服务', '9', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(10, '其他', '10', 'recruit_company_industry', 0, '', '', '', '1', NOW(), '1', NOW(), false);

-- 2.3 添加公司规模字典数据
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES
(1, '1-50人', '1', 'recruit_company_size', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(2, '50-100人', '2', 'recruit_company_size', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(3, '100-500人', '3', 'recruit_company_size', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(4, '500-1000人', '4', 'recruit_company_size', 0, '', '', '', '1', NOW(), '1', NOW(), false),
(5, '1000人以上', '5', 'recruit_company_size', 0, '', '', '', '1', NOW(), '1', NOW(), false);

-- =============================================
-- 第三部分：现有数据迁移
-- =============================================

-- 3.1 迁移地址数据：将 work_location 复制到 detail_address
UPDATE recruit_company_info
SET detail_address = work_location
WHERE work_location IS NOT NULL AND deleted = 0;

-- 3.2 根据 work_location 解析并设置 area_id
-- 直辖市（使用市级代码）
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
UPDATE recruit_company_info SET area_id = 530100 WHERE work_location LIKE '%昆明%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 410100 WHERE work_location LIKE '%郑州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 430100 WHERE work_location LIKE '%长沙%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 340100 WHERE work_location LIKE '%合肥%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 350100 WHERE work_location LIKE '%福州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 360100 WHERE work_location LIKE '%南昌%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 370100 WHERE work_location LIKE '%济南%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 140100 WHERE work_location LIKE '%太原%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 150100 WHERE work_location LIKE '%呼和浩特%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 210100 WHERE work_location LIKE '%沈阳%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 220100 WHERE work_location LIKE '%长春%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 230100 WHERE work_location LIKE '%哈尔滨%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 450100 WHERE work_location LIKE '%南宁%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 460100 WHERE work_location LIKE '%海口%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 520100 WHERE work_location LIKE '%贵阳%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 620100 WHERE work_location LIKE '%兰州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 630100 WHERE work_location LIKE '%西宁%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 640100 WHERE work_location LIKE '%银川%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 650100 WHERE work_location LIKE '%乌鲁木齐%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 210200 WHERE work_location LIKE '%大连%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 330200 WHERE work_location LIKE '%宁波%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 320200 WHERE work_location LIKE '%苏州%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 370200 WHERE work_location LIKE '%青岛%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 370300 WHERE work_location LIKE '%淄博%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 320500 WHERE work_location LIKE '%苏州%' AND deleted = 0;

-- 深圳区级地址（优先匹配更精确的）
UPDATE recruit_company_info SET area_id = 440305 WHERE work_location LIKE '%南山区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440304 WHERE work_location LIKE '%福田区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440303 WHERE work_location LIKE '%罗湖区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440306 WHERE work_location LIKE '%宝安区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440307 WHERE work_location LIKE '%龙岗区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440308 WHERE work_location LIKE '%盐田区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440309 WHERE work_location LIKE '%龙华区%' AND deleted = 0;
UPDATE recruit_company_info SET area_id = 440310 WHERE work_location LIKE '%坪山区%' AND deleted = 0;

-- 3.3 根据 company_size 字符串值映射到 company_size_id
UPDATE recruit_company_info SET company_size_id = 1 WHERE company_size IN ('1-50人', '1-50', '小于50人', '10人', '20人', '50人以下') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 2 WHERE company_size IN ('50-100人', '50-100', '100人以下') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 3 WHERE company_size IN ('100-500人', '100-500', '100人', '200人', '500人以下') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 4 WHERE company_size IN ('500-1000人', '500-1000', '500人', '1000人以下') AND deleted = 0;
UPDATE recruit_company_info SET company_size_id = 5 WHERE company_size IN ('1000人以上', '1000+', '1000人', '1000') AND deleted = 0;

-- =============================================
-- 第四部分：数据验证查询（可选执行）
-- =============================================

-- 查看迁移后的数据统计
SELECT
    '迁移前公司总数' AS metric,
    COUNT(*) AS value
FROM recruit_company_info WHERE deleted = 0;

SELECT
    '已设置area_id的公司数' AS metric,
    COUNT(*) AS value
FROM recruit_company_info WHERE area_id IS NOT NULL AND deleted = 0;

SELECT
    '已设置detail_address的公司数' AS metric,
    COUNT(*) AS value
FROM recruit_company_info WHERE detail_address IS NOT NULL AND deleted = 0;

SELECT
    '已设置company_size_id的公司数' AS metric,
    COUNT(*) AS value
FROM recruit_company_info WHERE company_size_id IS NOT NULL AND deleted = 0;

SELECT
    '已设置industry_id的公司数' AS metric,
    COUNT(*) AS value
FROM recruit_company_info WHERE industry_id IS NOT NULL AND deleted = 0;

-- 查看未迁移成功的公司（需要人工处理）
SELECT id, company_name, work_location, company_size, industry
FROM recruit_company_info
WHERE deleted = 0
  AND (area_id IS NULL OR company_size_id IS NULL)
ORDER BY id;

-- =============================================
-- 第五部分：回滚脚本（如需回滚）
-- =============================================

/*
-- 回滚：删除新增字段
ALTER TABLE recruit_company_info
    DROP COLUMN area_id,
    DROP COLUMN detail_address,
    DROP COLUMN industry_id,
    DROP COLUMN company_size_id;

-- 回滚：删除字典数据
DELETE FROM system_dict_data WHERE dict_type = 'recruit_company_industry';
DELETE FROM system_dict_data WHERE dict_type = 'recruit_company_size';
DELETE FROM system_dict_type WHERE type = 'recruit_company_industry';
DELETE FROM system_dict_type WHERE type = 'recruit_company_size';
*/

-- =============================================
-- 第六部分：清理旧字段（建议数据验证后执行）
-- =============================================

/*
-- 数据验证无误后，可删除旧字段
ALTER TABLE recruit_company_info DROP COLUMN work_location;
*/

-- 迁移完成
SELECT '迁移脚本执行完成' AS status;