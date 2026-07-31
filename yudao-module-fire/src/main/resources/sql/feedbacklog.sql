-- 反馈日志模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

USE `ruoyi-vue-pro`;

-- 建表 SQL
CREATE TABLE IF NOT EXISTS `fire_feedbacklog` (
    `id`               bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `device_id`        bigint       DEFAULT NULL COMMENT '设备ID',
    `device_name`      varchar(255) DEFAULT '' COMMENT '设备名称',
    `device_sn`        varchar(128) DEFAULT '' COMMENT '设备SN',
    `device_type_name` varchar(128) DEFAULT '' COMMENT '设备型号名称',
    `company_name`     varchar(255) DEFAULT '' COMMENT '企业名称',
    `place_id`         bigint       DEFAULT NULL COMMENT '场所ID',
    `place_name`       varchar(255) DEFAULT '' COMMENT '场所名称',
    `device_addr`      int          DEFAULT NULL COMMENT '主机编号',
    `loop_addr`        int          DEFAULT NULL COMMENT '回路编号',
    `point_addr`       int          DEFAULT NULL COMMENT '探点地址',
    `ctrl_no`          int          DEFAULT NULL COMMENT '控制编号',
    `device_code`      varchar(128) DEFAULT '' COMMENT '二次码',
    `feedback_type`    varchar(16)  DEFAULT '' COMMENT '反馈类型（事件 eventType hex，如 0001/0009/000a 等）',
    `feedback_content` varchar(512) DEFAULT '' COMMENT '反馈内容',
    `feedback_time`    datetime     DEFAULT NULL COMMENT '反馈发生时间',
    `source`           tinyint      DEFAULT 0 COMMENT '来源 0设备上报 1平台手动',
    `remark`           varchar(512) DEFAULT '' COMMENT '备注',
    `creator`          varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`          varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`          bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`        bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    KEY `idx_device_id` (`device_id`),
    KEY `idx_company_name` (`company_name`),
    KEY `idx_place_id` (`place_id`),
    KEY `idx_feedback_type` (`feedback_type`),
    KEY `idx_feedback_time` (`feedback_time`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='反馈日志表';

-- 菜单 SQL（挂在消防模块目录下，parent_id=6735）
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '反馈日志', '', 2, 2, 6735,
    'feedbacklog', '', 'fire/feedbacklog/index', 0, 'Feedbacklog'
);

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 5 个按钮权限
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '反馈日志查询', 'fire:feedbacklog:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '反馈日志创建', 'fire:feedbacklog:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '反馈日志更新', 'fire:feedbacklog:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '反馈日志删除', 'fire:feedbacklog:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '反馈日志导出', 'fire:feedbacklog:export', 3, 5, @parentId,
    '', '', '', 0
);
