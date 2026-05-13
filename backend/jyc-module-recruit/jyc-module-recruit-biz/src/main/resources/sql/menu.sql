-- 招聘系统菜单 SQL
-- 注意：ID 从 2800 开始，避免与现有菜单冲突
-- 新增数据统计菜单：ID 2809-2810

-- 删除已存在的菜单（如果存在）
DELETE FROM `system_menu` WHERE `id` BETWEEN 2800 AND 2830;

-- 1. 顶级菜单：招聘系统
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2800, '招聘系统', '', 1, 210, 0, '/recruit', 'ep:user', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 2. 子菜单：求职者管理
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2801, '求职者管理', 'recruit:user:query', 2, 1, 2800, 'user', 'ep:avatar', 'recruit/user/index', 'RecruitUser', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 3. 权限按钮：查询
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2802, '求职者查询', 'recruit:user:query', 3, 1, 2801, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 4. 权限按钮：发送消息
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2803, '发送消息', 'recruit:user:send-message', 3, 2, 2801, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 5. 权限按钮：启用/禁用
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2804, '启用禁用', 'recruit:user:update', 3, 3, 2801, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 6. 子菜单：招聘申请管理
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2805, '招聘申请', 'recruit:application:query', 2, 2, 2800, 'application', 'ep:document', 'recruit/application/index', 'RecruitApplication', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 7. 权限按钮：申请查询
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2806, '申请查询', 'recruit:application:query', 3, 1, 2805, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 8. 权限按钮：申请审核
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2807, '申请审核', 'recruit:application:update', 3, 2, 2805, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 9. 权限按钮：申请删除
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) 
VALUES (2808, '申请删除', 'recruit:application:delete', 3, 3, 2805, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 10. 子菜单：数据统计
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES (2810, '数据统计', 'recruit:statistics:query', 2, 10, 2781, 'statistics', 'ep:data-analysis', 'recruit/statistics/index', 'RecruitStatistics', 0, true, true, true, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, false);

-- 11. 权限按钮：统计查询
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES (2811, '统计查询', 'recruit:statistics:query', 3, 1, 2810, '', '', '', NULL, 0, true, true, true, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, false);

-- 12. 子菜单：匹配配置
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES (2817, '匹配配置', 'recruit:matching-config:query', 2, 9, 2781, 'matching-config', 'ep:setting', 'recruit/matching-config/index', 'MatchingConfig', 0, true, true, true, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, false);

-- 13. 权限按钮：匹配配置查询
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES (2818, '匹配配置查询', 'recruit:matching-config:query', 3, 1, 2817, '', '', '', NULL, 0, true, true, true, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, false);

-- 14. 权限按钮：匹配配置修改
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES (2819, '匹配配置修改', 'recruit:matching-config:update', 3, 2, 2817, '', '', '', NULL, 0, true, true, true, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, false);

COMMIT;
