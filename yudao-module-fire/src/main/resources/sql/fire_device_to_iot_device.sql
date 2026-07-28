-- ============================================================
-- 消防设备数据迁移脚本：fire_device → iot_device
-- ============================================================
-- 前置条件：
--   1. 已执行 fire_device_iot_migration.sql（iot_device 表已有消防扩展列）
--   2. fire_device 表中有待迁移的历史数据
--   3. iot_product 表中已有消防产品（product_key = 'RZqt43zQpGnnktrm'）
--
-- 执行方式：在 MySQL 中直接执行本脚本
-- 注意：不使用 INSERT IGNORE，而是让 MySQL 自动分配新 id（避免与 iot_device 已有数据冲突）
-- ============================================================

USE `ruoyi-vue-pro`;

-- 关闭 MySQL Workbench 安全更新模式（允许 UPDATE ... INNER JOIN 无 WHERE key 子句）
SET SQL_SAFE_UPDATES = 0;

-- 先确认消防产品存在，获取 product_id
SET @fire_product_id = (
    SELECT `id` FROM `iot_product`
    WHERE `product_key` = 'RZqt43zQpGnnktrm' AND `deleted` = 0
    LIMIT 1
);
SET @fire_product_key = 'RZqt43zQpGnnktrm';

-- 如果产品不存在，报错提示
SELECT IF(@fire_product_id IS NULL,
    (SELECT CONCAT('ERROR: 消防产品 product_key=', @fire_product_key, ' 在 iot_product 表中不存在，请先创建！')),
    CONCAT('OK: 消防产品 ID = ', @fire_product_id)
) AS migration_check;

-- ============================================================
-- 步骤 1：记录 fire_device 的旧 id → 新 id 映射（用于后续关联表更新）
-- 创建临时映射表
-- ============================================================
DROP TEMPORARY TABLE IF EXISTS `_fire_device_id_map`;
CREATE TEMPORARY TABLE `_fire_device_id_map` (
    `old_id` bigint NOT NULL,
    `new_id` bigint NOT NULL,
    PRIMARY KEY (`old_id`)
) ENGINE=InnoDB;

-- ============================================================
-- 步骤 2：迁移数据（不指定 id，让 MySQL 自动分配，避免主键冲突）
-- ============================================================
-- 列映射说明：
--   fire_device.device_sn      → iot_device.serial_number
--   fire_device.device_type    → iot_device.fire_device_type
--   fire_device.device_status  → iot_device.fire_device_status
--   fire_device.latitude       → iot_device.latitude   (varchar → decimal, 空串转 NULL)
--   fire_device.longitude      → iot_device.longitude  (varchar → decimal, 空串转 NULL)
--   IoT 必填字段自动填充：product_id, product_key, device_type=0, state=0, device_secret=UUID
-- ============================================================

INSERT INTO `iot_device` (
    -- 不指定 id，让 AUTO_INCREMENT 分配新 id
    -- iot_device 原有字段
    `device_name`,
    `serial_number`,
    `product_id`,
    `product_key`,
    `device_type`,
    `state`,
    `device_secret`,
    `latitude`,
    `longitude`,
    -- 消防扩展字段
    `enterprise_id`,
    `enterprise_name`,
    `place`,
    `type_no`,
    `fire_device_type`,
    `device_model`,
    `device_code`,
    `access_protocol`,
    `network_access_type`,
    `fire_device_status`,
    `online_status`,
    `offline_sms_push`,
    `is_detect`,
    `location_info`,
    `install_time`,
    `custom_params`,
    `installer`,
    `install_address`,
    `install_image`,
    `remark`,
    `tenant_code`,
    -- 系统字段
    `creator`,
    `create_time`,
    `updater`,
    `update_time`,
    `deleted`,
    `tenant_id`
)
SELECT
    -- iot_device 原有字段
    `device_name`,
    `device_sn`,                                          -- device_sn → serial_number
    @fire_product_id,                                     -- product_id
    @fire_product_key COLLATE utf8mb4_unicode_ci,         -- product_key（加 COLLATE 避免排序规则冲突）
    0,                                                    -- device_type = 0（直连设备）
    0,                                                    -- state = 0（未激活）
    REPLACE(UUID(), '-', ''),                             -- device_secret（随机生成）
    -- latitude: varchar → decimal，空串/非数字转 NULL
    CASE WHEN `latitude` IS NOT NULL AND `latitude` != '' AND `latitude` REGEXP '^-?[0-9]+(\\.[0-9]+)?$'
         THEN CAST(`latitude` AS DECIMAL(10,6)) ELSE NULL END,
    -- longitude: varchar → decimal，空串/非数字转 NULL
    CASE WHEN `longitude` IS NOT NULL AND `longitude` != '' AND `longitude` REGEXP '^-?[0-9]+(\\.[0-9]+)?$'
         THEN CAST(`longitude` AS DECIMAL(10,6)) ELSE NULL END,
    -- 消防扩展字段（直接映射）
    `enterprise_id`,
    `enterprise_name`,
    `place`,
    `type_no`,
    `device_type`,                                        -- device_type → fire_device_type
    `device_model`,
    `device_code`,
    `access_protocol`,
    `network_access_type`,
    `device_status`,                                      -- device_status → fire_device_status
    `online_status`,
    `offline_sms_push`,
    `is_detect`,
    `location_info`,
    `install_time`,
    `custom_params`,
    `installer`,
    `install_address`,
    `install_image`,
    `remark`,
    `tenant_code`,
    -- 系统字段
    `creator`,
    `create_time`,
    `updater`,
    `update_time`,
    `deleted`,
    `tenant_id`
FROM `fire_device`
WHERE `deleted` = 0
ORDER BY `id`;  -- 按 id 顺序插入，保证映射关系可预测

-- ============================================================
-- 步骤 3：构建 old_id → new_id 映射
-- 通过 serial_number（= 原 device_sn）匹配，跨会话也能正确重建
-- ============================================================
INSERT INTO `_fire_device_id_map` (`old_id`, `new_id`)
SELECT fd.`id` AS old_id, iot.`id` AS new_id
FROM `fire_device` fd
INNER JOIN `iot_device` iot ON iot.`serial_number` = fd.`device_sn`
WHERE fd.`deleted` = 0
  AND iot.`product_key` COLLATE utf8mb4_unicode_ci = @fire_product_key
  AND iot.`deleted` = 0;

-- ============================================================
-- 步骤 4：更新关联表中的 device_id 引用
-- fire_alarmlog.device_id、fire_hitchlog.device_id、fire_device_pointcode.device_id
-- ============================================================

-- 更新 fire_alarmlog 的 device_id
UPDATE `fire_alarmlog` al
INNER JOIN `_fire_device_id_map` m ON al.`device_id` = m.`old_id`
SET al.`device_id` = m.`new_id`;

-- 更新 fire_hitchlog 的 device_id
UPDATE `fire_hitchlog` hl
INNER JOIN `_fire_device_id_map` m ON hl.`device_id` = m.`old_id`
SET hl.`device_id` = m.`new_id`;

-- 更新 fire_device_pointcode 的 device_id
UPDATE `fire_device_pointcode` pc
INNER JOIN `_fire_device_id_map` m ON pc.`device_id` = m.`old_id`
SET pc.`device_id` = m.`new_id`;

-- ============================================================
-- 迁移结果验证
-- ============================================================
SELECT
    (SELECT COUNT(*) FROM `fire_device` WHERE `deleted` = 0) AS fire_device_count,
    (SELECT COUNT(*) FROM `iot_device`
     WHERE `product_key` COLLATE utf8mb4_unicode_ci = @fire_product_key
       AND `deleted` = 0) AS iot_fire_device_count,
    IF(
        (SELECT COUNT(*) FROM `fire_device` WHERE `deleted` = 0) =
        (SELECT COUNT(*) FROM `iot_device`
         WHERE `product_key` COLLATE utf8mb4_unicode_ci = @fire_product_key
           AND `deleted` = 0),
        'OK: 迁移数量一致',
        'WARN: 数量不一致，请检查'
    ) AS migration_result;

-- 显示 id 映射关系（方便排查）
SELECT * FROM `_fire_device_id_map` ORDER BY `old_id`;

-- 清理临时表
DROP TEMPORARY TABLE IF EXISTS `_fire_device_id_map`;

-- 恢复安全更新模式
SET SQL_SAFE_UPDATES = 1;
