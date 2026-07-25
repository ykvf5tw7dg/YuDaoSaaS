-- 消防设备模块 - 初始化设备数据（直接插入 iot_device 表）
-- 对应前端 mockData 中的 12 条设备记录
-- 注意：
--   1. 执行前需先执行 fire_device_iot_migration.sql（iot_device 表已有消防扩展列）
--   2. fire_company 已有数据，enterprise_id 需匹配现有企业 ID
--   3. 现有企业：3=企业1, 4=企业2, 5=企业3, 6=企业4, 7=企业2-1, 8=企业5
--   4. 消防产品 product_key = 'RZqt43zQpGnnktrm'，product_id 通过变量自动获取
--   5. 如果是从 fire_device 迁移旧数据，请使用 fire_device_to_iot_device.sql

USE `ruoyi-vue-pro`;

-- 获取消防产品 ID
SET @fire_product_id = (
    SELECT `id` FROM `iot_product`
    WHERE `product_key` = 'RZqt43zQpGnnktrm' AND `deleted` = 0
    LIMIT 1
);

-- =============================================
-- 设备数据（iot_device + 消防扩展字段）
-- =============================================
-- 列映射说明（与原 fire_device 对比）：
--   device_sn      → serial_number
--   device_type    → fire_device_type
--   device_status  → fire_device_status
--   latitude/longitude → decimal(10,6)，空值填 NULL
--   新增 IoT 必填字段：product_id, product_key, device_type=0, state=0, device_secret
-- =============================================
INSERT INTO `iot_device` (
    `id`,
    -- iot_device 原有字段
    `device_name`, `serial_number`,
    `product_id`, `product_key`, `device_type`, `state`, `device_secret`,
    `latitude`, `longitude`,
    -- 消防扩展字段
    `enterprise_id`, `enterprise_name`, `place`,
    `type_no`, `fire_device_type`, `device_model`,
    `device_code`, `access_protocol`,
    `network_access_type`, `fire_device_status`, `online_status`,
    `offline_sms_push`, `is_detect`,
    `location_info`, `install_time`, `custom_params`,
    `installer`, `install_address`, `install_image`, `remark`,
    -- 系统字段
    `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
) VALUES
-- id=1: 企业1 - 智能用水
(1,
 '智能液压设备', 'AF05ED5FDE00243',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 3, '企业1', '默认场所',
 '05006', '智能用水', '',
 'AF05ED5FDE00243', '',
 '5g/4g/3g', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=2: 企业2 - 智能用水
(2,
 '智能液压设备', 'CC0A582QDE11A97',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 4, '企业2', '默认场所',
 '05005', '智能用水', '',
 '501084584293', '',
 '5g/4g/3g', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=3: 企业3 - 三江
(3,
 '康美大厦三江', '885B2B27B23A',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 5, '企业3', '默认场所',
 '06003003001', '三江', '',
 '885B2B27B23A', '',
 '5g/4g/3g', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=4: 企业4 - 视频设备
(4,
 '康美大厦监控室', 'DHA00000000003',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 6, '企业4', '默认场所',
 '07001', '视频设备', '',
 'DHA00000000003', '',
 '以太网', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=5: 企业2 - 视频设备
(5,
 '监控室', 'DH2HJHNH07HL96L',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 4, '企业2', '默认场所',
 '07001', '视频设备', '',
 'DH2HJHNH07HL96L', '',
 '以太网', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=6: 企业2 - 北大青鸟
(6,
 '农民公寓青鸟', '888CSF194CA7',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 4, '企业2', '默认场所',
 '06003001001', '北大青鸟', '',
 '888CSF194CA7', '',
 '5g/4g/3g', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=7: 企业1 - 视频设备
(7,
 '监控室', 'DH2HJAG2PA7HMI',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 3, '企业1', '默认场所',
 '07001', '视频设备', '',
 'DH2HJAG2PA7HMI', '',
 '以太网', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=8: 企业1 - 三江
(8,
 '常平青鸟三江', '8840253A9BB1',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 3, '企业1', '默认场所',
 '06003003002', '三江', '',
 '8840253A9BB1', '',
 '5g/4g/3g', '1', '0',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=9: 企业1 - 视频设备（故障+在线，fire_device_status='2' 对应字典"故障"）
(9,
 '监控室2', 'DH2HJAG2PA7HMI2',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 3, '企业1', '默认场所',
 '07001', '视频设备', '',
 'DH2HJAG2PA7HMI2', '',
 '以太网', '2', '1',
 b'1', b'1',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=10: 企业2 - 视频设备（在线）
(10,
 '监控室3', 'DH2HJHNH07HL96L3',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 4, '企业2', '默认场所',
 '07001', '视频设备', '',
 'DH2HJHNH07HL96L3', '',
 '以太网', '1', '1',
 b'1', b'1',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=11: 企业3 - 智能用水（在线）
(11,
 '智能液压设备2', 'AF05ED5FDE00244',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 5, '企业3', '默认场所',
 '05006', '智能用水', '',
 'AF05ED5FDE00244', '',
 '5g/4g/3g', '1', '1',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1),

-- id=12: 企业4 - 视频设备（在线）
(12,
 '监控室4', 'DHA00000000004',
 @fire_product_id, 'RZqt43zQpGnnktrm', 0, 0, REPLACE(UUID(), '-', ''),
 NULL, NULL,
 6, '企业4', '默认场所',
 '07001', '视频设备', '',
 'DHA00000000004', '',
 '以太网', '1', '1',
 b'0', b'0',
 '', NULL, '',
 '', '', '', '',
 '1', NOW(), '1', NOW(), b'0', 1);
