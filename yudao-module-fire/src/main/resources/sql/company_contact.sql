-- 企业联系人模块 SQL 记录
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql
-- 功能：将联系人提升到企业级共享，设备添加联系人时从企业联系人库选择

USE `ruoyi-vue-pro`;

-- ===================== 1. 建表 SQL（fire_company_contact 企业联系人库） =====================
CREATE TABLE IF NOT EXISTS `fire_company_contact` (
    `id`            bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `enterprise_id` bigint       NOT NULL COMMENT '企业编号',
    `name`          varchar(50)  NOT NULL DEFAULT '' COMMENT '联系人姓名',
    `phone`         varchar(20)  NOT NULL DEFAULT '' COMMENT '联系电话',
    `sms_notify`    bit(1)       NOT NULL DEFAULT b'1' COMMENT '企业级短信通知总开关（0=禁用 1=启用）',
    `phone_notify`  bit(1)       NOT NULL DEFAULT b'1' COMMENT '企业级电话通知总开关（0=禁用 1=启用）',
    `creator`       varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`       varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`       bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`     bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `uk_enterprise_phone` (`enterprise_id`, `phone`),
    INDEX `idx_enterprise_id` (`enterprise_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业联系人库表';

-- ===================== 2. 变更 fire_device_contact 表（新增 company_contact_id 字段 + 唯一约束） =====================
-- 新增企业联系人编号字段（引用企业联系人库）
ALTER TABLE `fire_device_contact` ADD COLUMN `company_contact_id` bigint DEFAULT NULL COMMENT '企业联系人编号' AFTER `device_id`;
-- 新增唯一约束（同设备同企业联系人不可重复关联）
ALTER TABLE `fire_device_contact` ADD UNIQUE INDEX `uk_device_contact` (`device_id`, `company_contact_id`);

-- ===================== 3. 存量数据迁移 SQL =====================
-- 说明：fire_device_contact 表没有 enterprise_id 字段，需要 JOIN iot_device 获取企业ID
-- 3.1 抽取存量联系人到企业联系人库（按 enterprise_id + phone 去重，同号码不同名字取任一）
INSERT INTO `fire_company_contact` (`enterprise_id`, `name`, `phone`, `sms_notify`, `phone_notify`,
                                    `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT
    d.`enterprise_id`      AS enterprise_id,
    MIN(dc.`name`)         AS name,
    dc.`phone`             AS phone,
    b'1'                   AS sms_notify,
    b'1'                   AS phone_notify,
    MIN(dc.`creator`)      AS creator,
    MIN(dc.`create_time`)  AS create_time,
    MIN(dc.`updater`)      AS updater,
    MIN(dc.`update_time`)  AS update_time,
    b'0'                   AS deleted,
    MIN(dc.`tenant_id`)    AS tenant_id
FROM `fire_device_contact` dc
JOIN `iot_device` d ON dc.`device_id` = d.`id`
WHERE dc.`deleted` = b'0' AND d.`enterprise_id` IS NOT NULL
GROUP BY d.`enterprise_id`, dc.`phone`;

-- 3.2 回填 fire_device_contact.company_contact_id
UPDATE `fire_device_contact` dc
JOIN `iot_device` d ON dc.`device_id` = d.`id`
JOIN `fire_company_contact` cc ON d.`enterprise_id` = cc.`enterprise_id` AND dc.`phone` = cc.`phone`
SET dc.`company_contact_id` = cc.`id`
WHERE dc.`deleted` = b'0' AND dc.`company_contact_id` IS NULL;

-- ===================== 4. 菜单权限 SQL =====================
-- 挂载在消防设备管理菜单下
SELECT @deviceMenuId := id FROM system_menu WHERE name = '消防设备管理' LIMIT 1;

INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('企业联系人查询', 'fire:company-contact:query', 3, 11, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('企业联系人创建', 'fire:company-contact:create', 3, 12, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('企业联系人更新', 'fire:company-contact:update', 3, 13, @deviceMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('企业联系人删除', 'fire:company-contact:delete', 3, 14, @deviceMenuId, '', '', '', 0);
