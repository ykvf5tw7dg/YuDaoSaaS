-- ============================================================
-- 体验官咨询管理菜单 SQL
-- 依赖：需要系统已存在「招聘管理」父菜单
-- ============================================================

-- 1. 查询招聘管理父菜单 ID（如果已存在则使用）
-- SELECT id FROM system_menu WHERE name = '招聘管理' AND deleted = 0;

-- 2. 插入「咨询管理」子菜单
INSERT INTO system_menu (
    name, permission, type, sort, parent_id,
    path, component, icon,
    status, visible, keep_alive,
    creator, create_time, updater, update_time, deleted
)
SELECT
    '咨询管理', 'recruit:consultation:query', 2, 10,
    parent.id,
    'consultation', 'recruit/consultation/index', 'ep:phone',
    0, 1, 1,
    '1', NOW(), '1', NOW(), 0
FROM (SELECT id FROM system_menu WHERE name = '招聘管理' AND deleted = 0 LIMIT 1) AS parent
WHERE NOT EXISTS (
    SELECT 1 FROM system_menu WHERE name = '咨询管理' AND parent_id = parent.id AND deleted = 0
);

-- 3. 查询刚插入的咨询管理菜单 ID
-- SELECT id FROM system_menu WHERE name = '咨询管理' AND permission = 'recruit:consultation:query' AND deleted = 0;

-- 4. 插入「咨询标记已联系」按钮权限
INSERT INTO system_menu (
    name, permission, type, sort, parent_id,
    status, visible, keep_alive,
    creator, create_time, updater, update_time, deleted
)
SELECT
    '咨询标记已联系', 'recruit:consultation:update', 3, 1,
    menu.id,
    0, 1, 1,
    '1', NOW(), '1', NOW(), 0
FROM (SELECT id FROM system_menu WHERE name = '咨询管理' AND permission = 'recruit:consultation:query' AND deleted = 0 LIMIT 1) AS menu
WHERE NOT EXISTS (
    SELECT 1 FROM system_menu WHERE permission = 'recruit:consultation:update' AND parent_id = menu.id AND deleted = 0
);
