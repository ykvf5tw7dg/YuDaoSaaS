-- 主机点位故障日志模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

USE `ruoyi-vue-pro`;

-- 建表 SQL
CREATE TABLE IF NOT EXISTS `fire_hitchlog` (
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
    `hitch_content`    varchar(512) DEFAULT '' COMMENT '故障内容',
    `hitch_status`     int          DEFAULT 0 COMMENT '故障状态（0未处理 1已处理 9主机复位），关联字典fire_hitch_status',
    `remark`           varchar(512) DEFAULT '' COMMENT '备注',
    `hand_time`        datetime     DEFAULT NULL COMMENT '处理时间',
    `latitude`         varchar(64)  DEFAULT '' COMMENT '纬度',
    `longitude`        varchar(64)  DEFAULT '' COMMENT '经度',
    `address`          varchar(512) DEFAULT '' COMMENT '故障地址',
    `creator`          varchar(64)  DEFAULT ''    COMMENT '创建者',
    `create_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间（故障上报时间）',
    `updater`          varchar(64)  DEFAULT ''    COMMENT '更新者',
    `update_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`          bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`        bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    KEY `idx_device_id` (`device_id`),
    KEY `idx_company_name` (`company_name`),
    KEY `idx_hitch_status` (`hitch_status`),
    KEY `idx_place_id` (`place_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='主机点位故障日志表';

-- 菜单 SQL（挂在消防模块目录下，排在报警日志下方）
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '主机点位故障日志', '', 2, 1, 6735,
    'hitchlog', '', 'fire/hitchlog/index', 0, 'Hitchlog'
);

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 5 个按钮权限
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '主机点位故障日志查询', 'fire:hitchlog:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '主机点位故障日志创建', 'fire:hitchlog:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '主机点位故障日志更新', 'fire:hitchlog:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '主机点位故障日志删除', 'fire:hitchlog:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '主机点位故障日志导出', 'fire:hitchlog:export', 3, 5, @parentId,
    '', '', '', 0
);
