-- 设备联系人模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

USE `ruoyi-vue-pro`;

-- 建表 SQL
CREATE TABLE IF NOT EXISTS `fire_device_contact` (
    `id`                bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `device_id`         bigint       NOT NULL DEFAULT 0 COMMENT '设备编号',
    `company_contact_id` bigint      DEFAULT NULL COMMENT '企业联系人编号（引用 fire_company_contact.id）',
    `name`              varchar(50)  NOT NULL DEFAULT '' COMMENT '联系人姓名（快照）',
    `phone`             varchar(20)  NOT NULL DEFAULT '' COMMENT '联系电话（快照）',
    `sms_notify`        bit(1)       NOT NULL DEFAULT b'0' COMMENT '设备级短信通知开关（0=禁用 1=启用）',
    `phone_notify`      bit(1)       NOT NULL DEFAULT b'0' COMMENT '设备级电话通知开关（0=禁用 1=启用）',
    `creator`           varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time`       datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`           varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`       datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id`         bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    INDEX `idx_device_id` (`device_id`),
    UNIQUE INDEX `uk_device_contact` (`device_id`, `company_contact_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备联系人表';

-- 按钮权限 SQL
-- 注意：parent_id 需要设为消防设备管理菜单的 ID，请先查询 system_menu 表找到设备管理的菜单 ID
-- 这里使用变量方式，先查出设备管理菜单 ID
SELECT @deviceMenuId := id FROM system_menu WHERE name = '消防设备管理' LIMIT 1;

INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('设备联系人查询', 'fire:device-contact:query', 3, 1, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('设备联系人创建', 'fire:device-contact:create', 3, 2, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('设备联系人更新', 'fire:device-contact:update', 3, 3, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('设备联系人删除', 'fire:device-contact:delete', 3, 4, @deviceMenuId, '', '', '', 0);
