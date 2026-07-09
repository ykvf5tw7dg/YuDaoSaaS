-- 物联网卡模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.iotcard.IotCardDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

USE `ruoyi-vue-pro`;

-- 建表 SQL
CREATE TABLE IF NOT EXISTS `fire_iot_card` (
    `id`              bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `enterprise_name` varchar(255) DEFAULT ''    COMMENT '企业名称',
    `device_sn`       varchar(255) DEFAULT ''    COMMENT '设备SN',
    `operator`        varchar(64)  DEFAULT ''    COMMENT '运营商',
    `iccid`           varchar(64)  DEFAULT ''    COMMENT 'ICCID',
    `imsi`            varchar(64)  DEFAULT ''    COMMENT 'IMSI',
    `msisdn`          varchar(64)  DEFAULT ''    COMMENT 'MSISDN',
    `card_type`       varchar(64)  DEFAULT ''    COMMENT '卡类型',
    `card_status`     varchar(64)  DEFAULT ''    COMMENT '卡状态',
    `overdue_status`  varchar(64)  DEFAULT ''    COMMENT '逾期状态',
    `overdue_time`    datetime     DEFAULT NULL  COMMENT '逾期时间',
    `remark`          varchar(500) DEFAULT NULL  COMMENT '备注',
    `creator`         varchar(64)  DEFAULT ''    COMMENT '创建者',
    `create_time`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`         varchar(64)  DEFAULT ''    COMMENT '更新者',
    `update_time`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`         bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`       bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='物联网卡表';

-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '物联网卡管理', '', 2, 2, 6735,
    'iot-card', '', 'fire/iotcard/index', 0, 'IotCard'
);

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '物联网卡查询', 'fire:iot-card:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '物联网卡创建', 'fire:iot-card:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '物联网卡更新', 'fire:iot-card:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '物联网卡删除', 'fire:iot-card:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '物联网卡导出', 'fire:iot-card:export', 3, 5, @parentId,
    '', '', '', 0
);
