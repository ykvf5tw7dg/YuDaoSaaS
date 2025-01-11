DROP TABLE IF EXISTS `haoka_order_operate_log`;
CREATE TABLE `haoka_order_operate_log`  (
                                         `id` bigint(20) NOT NULL COMMENT 'id',
                                         `order_id` bigint(20) NULL COMMENT '订单id',
                                         `msg` text NULL COMMENT '操作记录',
                                         `msg_source` varchar(50) NULL COMMENT '操作记录来源0系统1api',
                                         `msg_type` varchar(50) NULL COMMENT '0成功 1失败',
                                         `remark` varchar(255) NULL COMMENT '备注',
                                         `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '部门ID',
                                         `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
                                         `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
                                         `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
                                         `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
                                         `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
                                         `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号',
                                         PRIMARY KEY (`id`)
)ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单操作日志表' ROW_FORMAT = Dynamic;


-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
           '订单操作日志管理', '', 2, 0, 2912,
           'order-operate-log', '', 'haoka/orderoperatelog/index', 0, 'OrderOperateLog'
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
           '订单操作日志查询', 'haoka:order-operate-log:query', 3, 1, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '订单操作日志创建', 'haoka:order-operate-log:create', 3, 2, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '订单操作日志更新', 'haoka:order-operate-log:update', 3, 3, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '订单操作日志删除', 'haoka:order-operate-log:delete', 3, 4, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '订单操作日志导出', 'haoka:order-operate-log:export', 3, 5, @parentId,
           '', '', '', 0
       );
