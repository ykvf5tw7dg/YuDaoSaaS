-- 为 iot_device 表添加 device_password 字段
-- 用于 Modbus TCP 设备通过密码认证

ALTER TABLE `iot_device` 
ADD COLUMN `device_password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Modbus 设备密码，用于 TCP 首包认证' AFTER `device_secret`;

-- 添加索引以提高查询性能
CREATE INDEX `idx_device_password` ON `iot_device` (`device_password`);
