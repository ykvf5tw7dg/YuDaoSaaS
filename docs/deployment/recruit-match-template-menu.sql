-- 添加匹配策略模板菜单
-- 父菜单ID：2781（招聘管理）

-- 1. 添加菜单
INSERT INTO system_menu (
    name, permission, type, sort, parent_id, path, icon, component, component_name,
    status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
) VALUES (
    '匹配策略模板', 'recruit:match-template:list', 2, 30, 2781, 'match-template', 'ep:setting', 
    'recruit/matchTemplate/index', 'MatchTemplate',
    0, 1, 1, 1, 'system', NOW(), 'system', NOW(), 0
);

-- 获取新菜单ID
SET @menu_id = LAST_INSERT_ID();

-- 2. 添加按钮权限
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, status, visible, creator, create_time, updater, update_time, deleted)
VALUES 
('查询模板', 'recruit:match-template:query', 3, 1, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0),
('创建模板', 'recruit:match-template:create', 3, 2, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0),
('更新模板', 'recruit:match-template:update', 3, 3, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0),
('删除模板', 'recruit:match-template:delete', 3, 4, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0),
('复制模板', 'recruit:match-template:copy', 3, 5, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0),
('设为默认', 'recruit:match-template:set-default', 3, 6, @menu_id, '', '', '', 0, 1, 'system', NOW(), 'system', NOW(), 0);

-- 3. 给超级管理员角色分配菜单权限
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT 1, id, 'system', NOW(), 'system', NOW(), 0, 1
FROM system_menu 
WHERE parent_id = @menu_id OR id = @menu_id
AND deleted = 0;