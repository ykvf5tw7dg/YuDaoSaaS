-- 消防设备模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `ruoyi-vue-pro`
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE `ruoyi-vue-pro`;

-- 目录 SQL（消防设备管理作为目录，挂载子菜单）
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '消防设备管理', '', 1, 2, 0,
    '/fire', '', '', 0, ''
);

-- 目录ID
SELECT @dirId := LAST_INSERT_ID();

-- 子菜单 SQL（消防设备管理 - 连接原设备列表页面）
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '消防设备管理', '', 2, 0, @dirId,
    'device', '', 'fire/device/index', 0, 'Device'
);

-- 子菜单 SQL（设备基本信息）
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '设备基本信息', '', 2, 1, @dirId,
    'devicedetail/basic', '', 'fire/devicedetail/basic/index', 0, 'FireDeviceDetailBasic'
);

-- 按钮父菜单ID（挂在"设备基本信息"下）
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '消防设备查询', 'fire:device:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '消防设备创建', 'fire:device:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '消防设备更新', 'fire:device:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '消防设备删除', 'fire:device:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '消防设备导出', 'fire:device:export', 3, 5, @parentId,
    '', '', '', 0
);

-- 建表 SQL
CREATE TABLE IF NOT EXISTS `fire_device` (
    `id`                  bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `enterprise_id`       bigint       DEFAULT NULL COMMENT '企业ID',
    `enterprise_name`     varchar(255) DEFAULT '' COMMENT '企业名称',
    `place`               varchar(255) DEFAULT '' COMMENT '场所',
    `type_no`             varchar(255) DEFAULT '' COMMENT '类型编号',
    `device_type`         varchar(255) DEFAULT '' COMMENT '设备类型',
    `device_model`        varchar(255) DEFAULT '' COMMENT '设备型号',
    `device_name`         varchar(255) NOT NULL COMMENT '设备名称',
    `device_sn`           varchar(255) NOT NULL COMMENT '设备SN',
    `device_code`         varchar(255) NOT NULL COMMENT '设备编码',
    `access_protocol`     varchar(64)  DEFAULT '' COMMENT '接入协议',
    `network_access_type` varchar(255) DEFAULT '' COMMENT '网络接入方式',
    `device_status`       varchar(255) DEFAULT '' COMMENT '设备状态',
    `online_status`       varchar(255) DEFAULT '' COMMENT '在线状态',
    `offline_sms_push`    bit(1)       DEFAULT b'0' COMMENT '离线短信推送',
    `is_detect`           bit(1)       DEFAULT b'0' COMMENT '是否检测',
    `location_info`       varchar(512) DEFAULT '' COMMENT '位置信息',
    `longitude`           varchar(64)  DEFAULT '' COMMENT '经度',
    `latitude`            varchar(64)  DEFAULT '' COMMENT '纬度',
    `install_time`        datetime     DEFAULT NULL COMMENT '安装时间',
    `custom_params`       varchar(512) DEFAULT '' COMMENT '自定义参数',
    `installer`           varchar(128) DEFAULT '' COMMENT '安装人员',
    `install_address`     varchar(512) DEFAULT '' COMMENT '设备安装地址',
    `install_image`       varchar(512) DEFAULT '' COMMENT '设备安装图片',
    `remark`              varchar(500) DEFAULT NULL COMMENT '备注',
    `creator`             varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time`         datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`             varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`         datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`             bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`           bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消防设备表';
