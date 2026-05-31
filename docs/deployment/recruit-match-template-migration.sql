-- 匹配策略模板功能上线前数据迁移脚本
-- 执行时间：上线前
-- 说明：将现有 recruit_matching_config 数据关联到默认模板

-- 1. 创建默认模板（如果不存在）
INSERT INTO recruit_match_template (
    template_name, category_tag, description, is_default, tenant_id, creator, create_time, deleted
)
SELECT 
    '默认模板',
    '5', -- 通用类型
    '系统默认匹配策略模板，包含所有维度的均衡权重配置',
    1,
    1,
    'system',
    NOW(),
    0
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM recruit_match_template WHERE is_default = 1 AND deleted = 0 AND tenant_id = 1
);

-- 2. 获取默认模板ID
SET @default_template_id = (SELECT id FROM recruit_match_template WHERE is_default = 1 AND deleted = 0 AND tenant_id = 1 LIMIT 1);

-- 3. 将现有匹配配置关联到默认模板
-- 注意：只更新 template_id 为 NULL 的记录，避免重复更新
UPDATE recruit_matching_config 
SET template_id = @default_template_id 
WHERE template_id IS NULL AND deleted = 0;

-- 4. 验证迁移结果
SELECT 
    '迁移完成' AS status,
    COUNT(*) AS updated_count 
FROM recruit_matching_config 
WHERE template_id = @default_template_id AND deleted = 0;