-- 消防设备管理关联 IoT 设备模块 — 数据库迁移脚本
-- 在 iot_device 表新增消防业务扩展字段
-- 对应 DO: cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO
-- 备注：执行前请确认 iot_device 表已存在

USE `ruoyi-vue-pro`;

-- 新增消防扩展字段到 iot_device 表
ALTER TABLE `iot_device`
  ADD COLUMN `enterprise_id` bigint DEFAULT NULL COMMENT '企业ID' AFTER `config`,
  ADD COLUMN `enterprise_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '企业名称' AFTER `enterprise_id`,
  ADD COLUMN `place` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '场所' AFTER `enterprise_name`,
  ADD COLUMN `type_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '类型编号' AFTER `place`,
  ADD COLUMN `fire_device_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '消防设备类型（字典 fire_device_type）' AFTER `type_no`,
  ADD COLUMN `device_model` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '设备型号' AFTER `fire_device_type`,
  ADD COLUMN `device_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '设备编码' AFTER `device_model`,
  ADD COLUMN `access_protocol` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '接入协议' AFTER `device_code`,
  ADD COLUMN `network_access_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '网络接入方式' AFTER `access_protocol`,
  ADD COLUMN `fire_device_status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '消防设备状态（正常/故障，字典 fire_device_status）' AFTER `network_access_type`,
  ADD COLUMN `online_status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '在线状态（字典 fire_online_status）' AFTER `fire_device_status`,
  ADD COLUMN `offline_sms_push` bit(1) DEFAULT b'0' COMMENT '离线短信推送' AFTER `online_status`,
  ADD COLUMN `is_detect` bit(1) DEFAULT b'0' COMMENT '是否检测' AFTER `offline_sms_push`,
  ADD COLUMN `location_info` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '位置信息' AFTER `is_detect`,
  ADD COLUMN `install_time` datetime DEFAULT NULL COMMENT '安装时间' AFTER `location_info`,
  ADD COLUMN `custom_params` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '自定义参数' AFTER `install_time`,
  ADD COLUMN `installer` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '安装人员' AFTER `custom_params`,
  ADD COLUMN `install_address` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '设备安装地址' AFTER `installer`,
  ADD COLUMN `install_image` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '设备安装图片' AFTER `install_address`,
  ADD COLUMN `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注' AFTER `install_image`,
  ADD COLUMN `tenant_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场所编码' AFTER `remark`;

-- 为常用查询字段添加索引
CREATE INDEX `idx_enterprise_id` ON `iot_device` (`enterprise_id`);
CREATE INDEX `idx_fire_device_status` ON `iot_device` (`fire_device_status`);
CREATE INDEX `idx_online_status` ON `iot_device` (`online_status`);
