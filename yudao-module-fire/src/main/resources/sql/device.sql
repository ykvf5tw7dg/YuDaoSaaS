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

-- 按钮父菜单ID（挂在"消防设备管理"子菜单下）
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

-- 建表 SQL（fire_device 表已废弃，现使用 iot_device 表）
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


-- 建表 SQL（消防主机点位点码表）
CREATE TABLE fire_device_pointcode (
    id          bigint NOT NULL AUTO_INCREMENT COMMENT '点位主键ID',
    tenant_id varchar(20) NOT NULL COMMENT '租户编号',
    device_id   bigint NOT NULL COMMENT '所属设备ID',
    device_addr int DEFAULT 1 COMMENT '控制器号',
    loop_card   int DEFAULT NULL COMMENT '回路卡号',
    loop_addr   int DEFAULT 1 COMMENT '回路地址',
    point_addr  int NOT NULL COMMENT '探点地址',
    device_code varchar(50) DEFAULT '' COMMENT '点位二次码',
    description varchar(100) DEFAULT '' COMMENT '点位描述',
    unit_type   int DEFAULT NULL COMMENT '单元类型编码',
    total_thread tinyint DEFAULT 0 COMMENT '0否 1总线 99反馈',
    multi_thread tinyint DEFAULT 0 COMMENT '0否 1多线设备',
    thread_status tinyint DEFAULT 0 COMMENT '有无反馈状态',
    status      tinyint DEFAULT 1 COMMENT '0停用 1启用',
    remark      varchar(500) DEFAULT '' COMMENT '备注',
    create_time datetime DEFAULT NULL,
    deleted     tinyint NOT NULL DEFAULT 0,
    creator     varchar(64) DEFAULT '',
    updater     varchar(64) DEFAULT '',
    update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_device_id (device_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消防主机点位点码表';

-- 修正 describtion 拼写为 description
ALTER TABLE fire_device_pointcode CHANGE describtion description varchar(100) DEFAULT '' COMMENT '点位描述';

-- =============================================
-- 示例点码数据（device_id=113，即"监控室4"）
-- 说明：multi_thread=1 的点位出现在多线盘面板
--       total_thread=1 的点位出现在总线盘面板（可控制）
--       total_thread=99 的点位出现在总线盘面板（仅反馈）
--       total_thread=0 且 multi_thread=0 的点位不在面板上显示
-- =============================================
INSERT INTO fire_device_pointcode (tenant_id, device_id, device_addr, loop_card, loop_addr, point_addr, device_code, description, unit_type, total_thread, multi_thread, thread_status, status, creator, create_time, updater, update_time, deleted) VALUES
-- ---- 探测器类（不在面板上显示）----
('1', 113, 1, NULL, 1, 1,  '01010001', '点型光电感烟火灾探测器', NULL, 0, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 2,  '01010002', '点型感温火灾探测器',     NULL, 0, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 3,  '01010003', '手动火灾报警按钮',       NULL, 0, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 4,  '01010004', '消火栓按钮',             NULL, 0, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
-- ---- 总线盘可控制点位（total_thread=1, multi_thread=0）----
('1', 113, 1, NULL, 1, 5,  '01010005', '1#南电井切非',           4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 6,  '01010006', '1#南电切非',             4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 7,  '01010007', '5#电井切非',             4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 8,  '01010008', '6#南电井切非',           4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 9,  '01010009', '7#电井切非',             4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 10, '01010010', '8#电井切非',             4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 11, '01010011', '9#电井切非',             4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 12, '01010012', '10#电井切非',            4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 13, '01010013', '首层切非',               4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 14, '01010014', '首层切非',               4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 15, '01010015', '11#电井切非',            4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 16, '01010016', '12#电井切非',            4,   1, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
-- ---- 总线盘仅反馈点位（total_thread=99, multi_thread=0）----
('1', 113, 1, NULL, 1, 17, '01010017', '消火栓按钮',             NULL, 99, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 18, '01010018', '水流指示器',             99,  99, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 19, '01010019', '火灾显示盘',             99,  99, 0, 0, 1, '1', NOW(), '1', NOW(), 0),
-- ---- 多线盘点位（multi_thread=1，同时也在总线盘上显示）----
('1', 113, 1, NULL, 1, 20, '01010020', '水泵启动/水泵',           99,  1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 21, '01010021', '水泵启动/水泵',           99,  1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 22, '01010022', '地下泵房消防喷淋泵',       99,  1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 23, '01010023', '天面送风机/正压风机',       6,   1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 24, '01010024', '天面送风机/正压风机',       6,   1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 25, '01010025', '天面送风机/正压风机',       6,   1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 26, '01010026', '天面排烟风机控制柜',       6,   1, 1, 0, 1, '1', NOW(), '1', NOW(), 0),
('1', 113, 1, NULL, 1, 27, '01010027', '天面排烟风机控制柜',       6,   1, 1, 0, 1, '1', NOW(), '1', NOW(), 0);
