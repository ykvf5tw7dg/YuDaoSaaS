-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '抓单记录管理', '', 2, 0, 3016,
    'order-sync-log', '', 'haoka/ordersynclog/index', 0, 'OrderSyncLog'
);

-- 按钮父菜单ID
-- 暂时只支持 MySQL。如果你是 Oracle、PostgreSQL、SQLServer 的话，需要手动修改 @parentId 的部分的代码
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '抓单记录查询', 'haoka:order-sync-log:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '抓单记录创建', 'haoka:order-sync-log:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '抓单记录更新', 'haoka:order-sync-log:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '抓单记录删除', 'haoka:order-sync-log:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '抓单记录导出', 'haoka:order-sync-log:export', 3, 5, @parentId,
    '', '', '', 0
);
CREATE TABLE `haoka_order_sync_log` (
                                        `id` bigint(20) NOT NULL COMMENT '主键ID',
                                        `sync_type` varchar(50) DEFAULT NULL COMMENT '同步类型(电商渠道)',
                                        `sync_shop_id` varchar(50) DEFAULT NULL COMMENT '同步店铺ID',
                                        `sync_end_time` bigint(20) DEFAULT NULL COMMENT '同步结束时间',
                                        `sync_create_time` bigint(20) DEFAULT NULL COMMENT '同步开始时间',
                                        `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
                                        `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                        `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
                                        `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                        `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
                                        `tenant_id` bigint(20) NOT NULL DEFAULT '0' COMMENT '租户编号',
                                        PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='抓单记录表';

