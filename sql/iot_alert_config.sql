SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for iot_alert_config
-- ----------------------------
DROP TABLE IF EXISTS `iot_alert_config`;
CREATE TABLE `iot_alert_config`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '配置编号',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '配置名称',
  `description` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '配置描述',
  `level` tinyint NOT NULL COMMENT '告警级别',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '配置状态',
  `scene_rule_ids` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联的场景联动规则编号数组',
  `receive_user_ids` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接收的用户编号数组',
  `receive_types` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接收的类型数组',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 告警配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_alert_config
-- ----------------------------
INSERT INTO `iot_alert_config` VALUES (1, '11', '2', 1, 0, '3,1', '1,100', '1,2', '1', '2025-06-27 23:37:06', '1', '2025-06-27 23:40:27', b'0', 1);

-- ----------------------------
-- Table structure for iot_alert_record
-- ----------------------------
DROP TABLE IF EXISTS `iot_alert_record`;
CREATE TABLE `iot_alert_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '记录编号',
  `config_id` bigint NOT NULL COMMENT '告警配置编号',
  `config_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '告警名称',
  `config_level` tinyint NOT NULL COMMENT '告警级别',
  `scene_rule_id` bigint NOT NULL COMMENT '场景联动规则编号',
  `product_id` bigint NULL DEFAULT NULL COMMENT '产品编号',
  `device_id` bigint NULL DEFAULT NULL COMMENT '设备编号',
  `device_message` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '触发的设备消息',
  `process_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否处理',
  `process_remark` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '处理结果（备注）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 告警记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_alert_record
-- ----------------------------
INSERT INTO `iot_alert_record` VALUES (1, 1, '测试配置', 1, 0, 16, 25, '{\"id\":\"dc3d96506bd346f6bc050a40b22351de\",\"reportTime\":1751097989116,\"deviceId\":25,\"tenantId\":1,\"serverId\":\"192_168_64_1_8092\",\"requestId\":\"dc3d96506bd346f6bc050a40b22351de\",\"method\":\"thing.state.update\",\"params\":{\"state\":1},\"data\":null,\"code\":null,\"msg\":null}', b'1', '3213211', '', '2025-06-28 08:08:17', '1', '2025-06-28 08:35:45', b'0', 1);
INSERT INTO `iot_alert_record` VALUES (2, 1, '测试配置', 1, 0, NULL, NULL, '', b'1', '3213211', '', '2025-06-28 08:08:17', '1', '2025-06-28 08:35:45', b'0', 1);

-- ----------------------------
-- Table structure for iot_data_rule
-- ----------------------------
DROP TABLE IF EXISTS `iot_data_rule`;
CREATE TABLE `iot_data_rule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '数据流转规格编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据流转规格名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '数据流转规格描述',
  `status` int NOT NULL COMMENT '数据流转规格状态',
  `source_configs` varchar(10000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据源配置数组',
  `sink_ids` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据目的编号数组',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 数据流转规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_data_rule
-- ----------------------------
INSERT INTO `iot_data_rule` VALUES (4, '1', '2', 0, '[{\"method\":\"thing.property.post\",\"productId\":16,\"deviceId\":25,\"identifier\":null}]', '11,12', '1', '2025-06-25 13:22:11', '1', '2025-06-26 09:44:48', b'0', 1);
INSERT INTO `iot_data_rule` VALUES (5, '111', '', 0, '[{\"method\":\"thing.property.post\",\"productId\":17,\"deviceId\":33,\"identifier\":\"humidity\"}]', '12', '1', '2025-11-24 10:34:27', '1', '2025-11-24 10:34:36', b'1', 1);
INSERT INTO `iot_data_rule` VALUES (6, '1111', '', 0, '[{\"method\":\"thing.property.post\",\"productId\":17,\"deviceId\":33,\"identifier\":null}]', '14', '1', '2025-11-24 12:49:59', '1', '2025-11-24 12:57:09', b'1', 1);
INSERT INTO `iot_data_rule` VALUES (7, '111', '', 0, '[{\"method\":\"thing.property.post\",\"productId\":17,\"deviceId\":33,\"identifier\":null}]', '15', '1', '2025-11-24 13:23:31', '1', '2025-11-24 13:27:34', b'1', 1);
INSERT INTO `iot_data_rule` VALUES (8, '111', '', 0, '[{\"method\":\"thing.property.post\",\"productId\":20,\"deviceId\":0,\"identifier\":null}]', '16', '1', '2025-11-24 13:38:06', '1', '2025-11-24 16:32:31', b'0', 1);

-- ----------------------------
-- Table structure for iot_data_sink
-- ----------------------------
DROP TABLE IF EXISTS `iot_data_sink`;
CREATE TABLE `iot_data_sink`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '数据流转目的编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据流转目的名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '桥梁描述',
  `status` int NOT NULL COMMENT '桥梁状态',
  `type` int NOT NULL COMMENT '桥梁类型',
  `config` json NULL COMMENT '桥梁配置',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 数据流转目的' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_data_sink
-- ----------------------------
INSERT INTO `iot_data_sink` VALUES (11, '插座', '', 0, 30, '{\"tags\": \"test-tag\", \"type\": \"30\", \"group\": \"test-group\", \"topic\": \"test-topic\", \"accessKey\": \" \", \"secretKey\": \" \", \"nameServer\": \"127.0.0.1:9876\"}', '1', '2025-03-14 16:55:18', '1', '2025-03-14 16:58:45', b'0', 1);
INSERT INTO `iot_data_sink` VALUES (12, 'biubiu', 'xx', 0, 1, '{\"url\": \"http://127.0.0.1\", \"body\": \"\", \"type\": \"1\", \"query\": {}, \"method\": \"POST\", \"headers\": {}}', '1', '2025-06-24 22:25:31', '1', '2025-06-24 22:25:37', b'0', 1);
INSERT INTO `iot_data_sink` VALUES (13, '1111', '', 0, 20, '{\"url\": \"jdbc:mysql://127.0.0.1:3306/ruoyi?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8\", \"type\": \"20\", \"password\": \"123456\", \"username\": \"root\", \"tableName\": \"ceshimqtt\", \"fieldMapping\": {\"temperature\": \"temp_value\"}, \"saveMetadata\": true, \"driverClassName\": \"com.mysql.cj.jdbc.Driver\"}', '1', '2025-11-24 12:41:36', '1', '2025-11-24 12:44:12', b'1', 1);
INSERT INTO `iot_data_sink` VALUES (14, '1111', '', 0, 20, '{\"url\": \"jdbc:mysql://127.0.0.1:3306/ruoyi?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8\", \"type\": \"20\", \"password\": \"123456\", \"username\": \"root\", \"tableName\": \"ceshi\", \"fieldMapping\": {\"temperature\": \"temp_value\"}, \"saveMetadata\": true, \"driverClassName\": \"com.mysql.cj.jdbc.Driver\"}', '1', '2025-11-24 12:45:09', '1', '2025-11-24 12:57:12', b'1', 1);
INSERT INTO `iot_data_sink` VALUES (15, '1111', '', 0, 20, '{\"url\": \"jdbc:mysql://127.0.0.1:3306/ruoyi?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8\", \"type\": \"20\", \"password\": \"123456\", \"username\": \"root\", \"tableName\": \"ceshi11\", \"fieldMapping\": {\"humidity\": \"humi_value\"}, \"saveMetadata\": true, \"driverClassName\": \"com.mysql.cj.jdbc.Driver\"}', '1', '2025-11-24 13:23:03', '1', '2025-11-24 13:27:38', b'1', 1);
INSERT INTO `iot_data_sink` VALUES (16, '1111', '', 0, 20, '{\"url\": \"jdbc:mysql://127.0.0.1:3306/ruoyi?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8\", \"type\": \"20\", \"password\": \"123456\", \"username\": \"root\", \"tableName\": \"ceshi11\", \"fieldMapping\": {\"humidity\": \"humi_value\", \"temperature\": \"temp_value\"}, \"saveMetadata\": true, \"driverClassName\": \"com.mysql.cj.jdbc.Driver\"}', '1', '2025-11-24 13:37:26', '1', '2025-11-24 13:37:26', b'0', 1);

-- ----------------------------
-- Table structure for iot_device
-- ----------------------------
DROP TABLE IF EXISTS `iot_device`;
CREATE TABLE `iot_device`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '设备 ID，主键，自增',
  `device_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备名称，在产品内唯一，用于标识设备',
  `nickname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备备注名称，供用户自定义备注',
  `serial_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备序列号',
  `pic_url` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备图片',
  `group_ids` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备分组编号集合',
  `product_id` bigint UNSIGNED NOT NULL COMMENT '产品 ID',
  `product_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '产品 Key',
  `device_type` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '设备类型，参见 IotProductDeviceTypeEnum 枚举',
  `gateway_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '网关设备 ID，子设备需要关联的网关设备 ID',
  `state` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '设备状态，参见 IotDeviceStateEnum 枚举',
  `online_time` datetime NULL DEFAULT NULL COMMENT '最后上线时间',
  `offline_time` datetime NULL DEFAULT NULL COMMENT '最后离线时间',
  `active_time` datetime NULL DEFAULT NULL COMMENT '设备激活时间',
  `ip` varchar(45) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备的 IP 地址',
  `firmware_id` bigint NULL DEFAULT NULL COMMENT 'OTA 固件编号',
  `device_secret` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备密钥，用于设备认证，需安全存储',
  `auth_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '认证类型（如一机一密、动态注册）',
  `location_type` tinyint NOT NULL COMMENT '定位方式，参见 IotLocationTypeEnum 枚举',
  `latitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '设备位置的纬度',
  `longitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '设备位置的经度',
  `area_id` int UNSIGNED NULL DEFAULT NULL COMMENT '地区编码',
  `address` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备详细地址',
  `config` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备配置，JSON 格式',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uniq_device_name_product_id`(`device_name` ASC, `product_id` ASC) USING BTREE,
  INDEX `idx_product_id`(`product_id` ASC) USING BTREE,
  INDEX `idx_gateway_id`(`gateway_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'IoT 设备表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_device
-- ----------------------------
INSERT INTO `iot_device` VALUES (6, '0010', '电表家里2', NULL, NULL, '17', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '705580aaafbd45d2aa0dd74fd3d1b1b2', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-09-21 20:17:28', '1', '2025-07-05 02:01:18', b'1', 1);
INSERT INTO `iot_device` VALUES (8, 'dianbiao1', '智能电表1', NULL, NULL, '16', 5, 'f13f57c63e9', 0, NULL, 2, '2025-11-05 15:59:47', '2025-11-05 16:05:35', '2024-10-31 21:43:55', NULL, NULL, '38a357dd4997418e822b1c679a5dd448', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-10-27 10:33:22', NULL, '2025-11-05 16:05:35', b'0', 1);
INSERT INTO `iot_device` VALUES (9, 'new-123', NULL, NULL, NULL, '17', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, 1, '33dc27fd54be4d0e871b8acdc7335c7f', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-06 09:38:06', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (10, 'test333', NULL, NULL, NULL, '16,17', 10, 'YzvHxd4r67sT4s2B', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, 'f0fc32eab0244d169368ddf5adc03366', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-14 13:34:08', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (11, 'AA:BB', NULL, NULL, NULL, '17', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '805c69c341e2472fb23ec24c0afbeb94', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-14 15:55:26', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (12, 'gateway110', NULL, NULL, NULL, '17', 9, 'PHg5XcqNfDt4tk3p', 2, NULL, 0, NULL, NULL, NULL, NULL, NULL, '0fba9833cead44a8ac743bc273f596a0', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-14 15:58:28', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (13, 'biubiu', NULL, NULL, NULL, '', 11, 'jAufEMTF1W6wnPhn', 1, 12, 0, NULL, NULL, NULL, NULL, NULL, 'e03dff4f4b2f487b9c8febb40d643c94', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-14 16:01:13', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (14, 'test01', NULL, NULL, NULL, '', 9, 'PHg5XcqNfDt4tk3p', 2, NULL, 0, NULL, NULL, NULL, NULL, NULL, '4efe0f34fddc4e978b336f0f851923b3', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-14 19:09:55', '1', '2025-07-05 02:01:18', b'1', 1);
INSERT INTO `iot_device` VALUES (15, '温度传感器001', NULL, NULL, NULL, '16,17', 4, '1de24640dfe', 0, 12, 0, NULL, NULL, NULL, NULL, NULL, '2d92c51a52ec470d8f09ca410a5983b3', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-15 10:45:47', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (16, 'abc_45', NULL, NULL, NULL, '', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '88d121a0da9d4ea58cc48bcdeef6313e', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-16 13:31:29', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (17, 'acb-sdsd', NULL, NULL, NULL, '', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '5ac8a92454d946539dc4e8a52a61e6c8', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-16 13:32:31', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (18, 'dsad', NULL, NULL, NULL, '', 4, '1de24640dfe', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '506bef8827a1468d921eeab356938f15', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-16 13:33:06', '1', '2025-07-05 02:01:18', b'1', 1);
INSERT INTO `iot_device` VALUES (19, 'ssss', NULL, NULL, NULL, '', 12, 'CJVS54fObwZJ9Qe5CJVS54fObwZJ9Qe5', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, '7609964cfa844ee68d1288b35de25b97', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-16 13:57:16', '1', '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (20, '545465464', NULL, NULL, NULL, '', 5, 'f13f57c63e9', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, 'd2776a58bdc6422ea5d48ca502eb1782', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-30 21:33:06', '1', '2025-07-05 02:01:18', b'1', 1);
INSERT INTO `iot_device` VALUES (21, 'fjb_001', NULL, NULL, NULL, '', 15, 'efCs2ruTcmchWF61', 0, NULL, 1, '2025-02-20 16:55:20', NULL, '2025-02-20 16:55:20', NULL, NULL, 'cbd9a823c53644e4bffe163cdb0075dc', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2024-12-31 16:56:40', '1', '2025-11-08 13:52:16', b'1', 1);
INSERT INTO `iot_device` VALUES (22, 'testtest', NULL, NULL, NULL, '', 15, 'efCs2ruTcmchWF61', 0, NULL, 1, '2025-02-20 16:53:33', '2025-02-20 16:53:32', '2025-02-20 16:53:32', NULL, NULL, '03e224e5dfb042ddb367fb632b542cc9', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-01-24 14:05:01', '1', '2025-11-08 13:52:14', b'1', 1);
INSERT INTO `iot_device` VALUES (23, 'bintest', NULL, NULL, NULL, '', 16, '4aymZgOTOOCrDKRT', 0, NULL, 0, '2025-01-24 14:20:19', NULL, '2025-01-24 14:20:19', NULL, NULL, '66cd0ab9f4fb43e99d1fd965dad263db', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-01-24 14:13:13', NULL, '2025-07-05 02:01:18', b'0', 1);
INSERT INTO `iot_device` VALUES (24, 'kejie', NULL, NULL, NULL, '', 4, '1de24640dfe', 0, NULL, 1, '2025-02-20 16:53:44', NULL, '2025-01-29 11:09:55', NULL, NULL, '1625a3918ae7498ba616124d987ae923', NULL, 1, NULL, NULL, NULL, NULL, '{\"abc\":\"efgee\"}', '1', '2025-01-27 13:47:22', '1', '2025-11-08 13:52:13', b'1', 1);
INSERT INTO `iot_device` VALUES (25, 'small', '12345', NULL, NULL, '', 16, '4aymZgOTOOCrDKRT', 0, NULL, 1, '2025-07-19 20:37:51', '2025-06-14 14:36:40', '2025-01-29 11:25:43', NULL, 2, '0baa4c2ecc104ae1a26b4070c218bdf3', NULL, 1, NULL, NULL, NULL, NULL, 'null', '1', '2025-01-27 16:37:08', '1', '2025-11-08 13:52:11', b'1', 1);
INSERT INTO `iot_device` VALUES (27, 'a', 'dylan\'s device', NULL, NULL, NULL, 11, 'jAufEMTF1W6wnPhn', 1, 12, 1, '2025-02-21 09:03:44', NULL, '2025-02-21 09:03:44', NULL, NULL, '9dbc3808b9634894bf8c31fb471ae795', NULL, 1, NULL, NULL, NULL, NULL, '{\"abc\":\"123\"}', NULL, '2025-02-08 20:50:04', '1', '2025-11-08 13:52:10', b'1', 1);
INSERT INTO `iot_device` VALUES (28, 'jiali001', '家里001', '000001', NULL, '17', 7, 'dcba9928e37', 0, NULL, 1, '2025-03-15 16:38:28', NULL, '2025-03-15 16:38:28', NULL, NULL, '4f32b188da644e99b055544376dbecaf', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-03-15 16:37:44', '1', '2025-07-05 02:01:18', b'1', 1);
INSERT INTO `iot_device` VALUES (29, 'jiali001', '家里001', '000001', NULL, '17', 17, 'fqTn4Afs982Nak4N', 0, NULL, 1, '2025-03-15 17:52:21', '2025-03-15 17:52:16', '2025-03-15 17:10:12', NULL, NULL, '0ee694bbc2674fe78584f198195acb70', NULL, 1, NULL, NULL, NULL, NULL, '{\"xx\":\"yy\",\"qq\":2}', '1', '2025-03-15 16:39:40', '1', '2025-11-08 13:52:08', b'1', 1);
INSERT INTO `iot_device` VALUES (30, 'test01', NULL, NULL, NULL, '', 17, 'fqTn4Afs982Nak4N', 0, NULL, 1, '2025-11-05 15:20:35', '2025-11-05 15:18:16', '2025-11-05 15:09:21', NULL, NULL, 'f95acdd454224222b4f412d6c0012a6f', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-05 15:05:07', '1', '2025-11-08 13:52:06', b'1', 1);
INSERT INTO `iot_device` VALUES (31, 'text001', NULL, NULL, NULL, '', 18, 'yHTaUxHqSdjIQDg0', 0, NULL, 1, '2025-11-08 14:11:47', '2025-11-08 14:07:16', '2025-11-06 10:24:11', NULL, NULL, '1ef00d2eb8a54fa38dd01d5d0326c7ee', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-06 10:23:19', '1', '2025-11-08 14:34:09', b'1', 1);
INSERT INTO `iot_device` VALUES (32, 'test0002', NULL, NULL, NULL, '', 18, 'yHTaUxHqSdjIQDg0', 0, NULL, 2, '2025-11-24 15:39:23', '2025-11-24 15:41:58', '2025-11-08 14:36:12', NULL, NULL, '60e24786414548f5a9b9ce5bf26a7ad7', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-08 14:34:58', '1', '2025-11-24 16:04:17', b'1', 1);
INSERT INTO `iot_device` VALUES (33, 'wenshidu', NULL, NULL, NULL, '', 17, 'fqTn4Afs982Nak4N', 0, NULL, 2, '2025-11-24 13:54:01', '2025-11-24 13:57:19', '2025-11-24 08:53:56', NULL, NULL, 'aa4912e5e6424759a41bb687fa6d4184', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-24 08:37:42', NULL, '2025-11-24 13:57:19', b'0', 1);
INSERT INTO `iot_device` VALUES (34, 'wenshiducgq', NULL, NULL, NULL, '', 20, 'T38AuWfBcu03y5A8', 0, NULL, 1, '2025-11-24 16:26:48', NULL, '2025-11-24 16:01:03', NULL, NULL, '63b1e317497c40a0b322f4a4f595ea91', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-24 15:57:16', '1', '2025-11-24 16:35:09', b'1', 1);
INSERT INTO `iot_device` VALUES (35, 'wenshidu123', NULL, NULL, NULL, '', 21, 'ivd1LokA0RoWS7eb', 0, NULL, 2, '2025-11-27 17:13:24', '2025-11-27 17:14:10', '2025-11-24 16:40:39', NULL, NULL, 'ad9ea7c08ac1483abee9a58f67fad0b9', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-24 16:37:52', NULL, '2025-11-27 17:14:10', b'0', 1);
INSERT INTO `iot_device` VALUES (36, 'jidianqi', NULL, NULL, NULL, '', 22, 'fBDgd21sOfQSZxBo', 0, NULL, 2, '2025-11-27 17:12:58', '2025-11-27 17:18:05', '2025-11-27 13:13:51', NULL, NULL, '8cdb36f1c8f647c58c8073d34471566d', NULL, 1, NULL, NULL, NULL, NULL, NULL, '1', '2025-11-27 11:25:36', NULL, '2025-11-27 17:18:05', b'0', 1);

-- ----------------------------
-- Table structure for iot_device_group
-- ----------------------------
DROP TABLE IF EXISTS `iot_device_group`;
CREATE TABLE `iot_device_group`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '分组 ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分组名字',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '分组状态',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '分组描述',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 设备分组表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_device_group
-- ----------------------------
INSERT INTO `iot_device_group` VALUES (16, '灰度分组', 0, '123', '1', '2024-12-14 17:22:20', '1', '2024-12-14 17:43:56', b'0', 1);
INSERT INTO `iot_device_group` VALUES (17, '生产分组', 0, NULL, '1', '2024-12-14 17:22:29', '1', '2024-12-14 17:22:29', b'0', 1);

-- ----------------------------
-- Table structure for iot_ota_firmware
-- ----------------------------
DROP TABLE IF EXISTS `iot_ota_firmware`;
CREATE TABLE `iot_ota_firmware`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '固件编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '固件名称',
  `description` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '固件描述',
  `version` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '版本号',
  `product_id` bigint NOT NULL COMMENT '产品编号',
  `file_url` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '固件文件 URL',
  `file_size` bigint NOT NULL COMMENT '固件文件大小',
  `file_digest_algorithm` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '固件文件签名算法',
  `file_digest_value` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '固件文件签名结果',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT OTA 固件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_ota_firmware
-- ----------------------------
INSERT INTO `iot_ota_firmware` VALUES (1, 'a', 'b', '2', 4, 'http://test.yudao.iocoder.cn/20250630/codegen-AlertConfig_1751276570898.zip', 14929, 'MD5', 'c4a31d28df26bde385b3840418961590', '1', '2025-06-30 19:04:32', '\"1\"', '2025-06-30 19:06:01', b'0', 1);
INSERT INTO `iot_ota_firmware` VALUES (2, '马桶升级啦！', '好马桶！', '1.0.0', 16, 'http://test.yudao.iocoder.cn/20250704/codegen-IotAlertRecord (1)_1751558430387.zip', 14867, 'MD5', 'e329c811cd9ce48cd49b17d902e19a5d', '1', '2025-07-04 00:00:32', '1', '2025-07-04 00:00:32', b'0', 1);

-- ----------------------------
-- Table structure for iot_ota_task
-- ----------------------------
DROP TABLE IF EXISTS `iot_ota_task`;
CREATE TABLE `iot_ota_task`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '任务编号，主键，自增',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '任务描述',
  `firmware_id` bigint UNSIGNED NOT NULL COMMENT '固件编号',
  `status` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '任务状态，参见 IotOtaTaskStatusEnum 枚举',
  `device_scope` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '设备升级范围，参见 IotOtaTaskDeviceScopeEnum 枚举',
  `device_total_count` int UNSIGNED NOT NULL DEFAULT 0 COMMENT '设备总数数量',
  `device_success_count` int UNSIGNED NOT NULL DEFAULT 0 COMMENT '设备成功数量',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'IoT OTA 升级任务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_ota_task
-- ----------------------------
INSERT INTO `iot_ota_task` VALUES (1, 'abc', 'abc', 1, 30, 1, 6, 0, '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task` VALUES (2, '2', '2', 1, 20, 1, 5, 0, '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:56', b'0', 1);
INSERT INTO `iot_ota_task` VALUES (3, '1', '1', 1, 20, 2, 1, 0, '1', '2025-07-03 15:39:16', '\"1\"', '2025-07-03 15:39:20', b'0', 1);
INSERT INTO `iot_ota_task` VALUES (4, '3', '1', 1, 20, 2, 1, 0, '1', '2025-07-03 15:42:50', '\"1\"', '2025-07-03 15:42:54', b'0', 1);
INSERT INTO `iot_ota_task` VALUES (5, 'bbb', 'ccc', 1, 30, 1, 5, 0, '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task` VALUES (6, 'aab', 'bbc', 2, 20, 2, 1, 0, '1', '2025-07-04 00:00:48', NULL, '2025-07-04 17:40:29', b'0', 1);

-- ----------------------------
-- Table structure for iot_ota_task_record
-- ----------------------------
DROP TABLE IF EXISTS `iot_ota_task_record`;
CREATE TABLE `iot_ota_task_record`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '记录编号，主键，自增',
  `firmware_id` bigint UNSIGNED NOT NULL COMMENT '固件编号',
  `task_id` bigint UNSIGNED NOT NULL COMMENT '任务编号',
  `device_id` bigint UNSIGNED NOT NULL COMMENT '设备编号',
  `from_firmware_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '来源的固件编号',
  `status` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '升级状态，参见 IotOtaTaskRecordStatusEnum 枚举',
  `progress` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '升级进度，百分比（0-100）',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '升级进度描述',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'IoT OTA 升级任务记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_ota_task_record
-- ----------------------------
INSERT INTO `iot_ota_task_record` VALUES (1, 1, 1, 9, 1, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (2, 1, 1, 11, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (3, 1, 1, 15, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (4, 1, 1, 16, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (5, 1, 1, 17, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (6, 1, 1, 24, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-02 01:24:32', '\"1\"', '2025-07-03 00:04:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (7, 1, 2, 11, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:47', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (8, 1, 2, 15, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:50', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (9, 1, 2, 16, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:52', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (10, 1, 2, 17, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:53', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (11, 1, 2, 24, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:27:29', '\"1\"', '2025-07-03 15:34:56', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (12, 1, 3, 24, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:39:16', '\"1\"', '2025-07-03 15:39:20', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (13, 1, 4, 24, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 15:42:50', '\"1\"', '2025-07-03 15:42:54', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (14, 1, 5, 11, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (15, 1, 5, 15, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (16, 1, 5, 16, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (17, 1, 5, 17, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (18, 1, 5, 24, NULL, 50, 0, '管理员手动取消升级记录（单个）', '1', '2025-07-03 23:49:57', '\"1\"', '2025-07-03 23:52:58', b'0', 1);
INSERT INTO `iot_ota_task_record` VALUES (19, 2, 6, 25, NULL, 30, 100, '1', '1', '2025-07-04 00:00:48', NULL, '2025-07-04 17:50:17', b'0', 1);

-- ----------------------------
-- Table structure for iot_product
-- ----------------------------
DROP TABLE IF EXISTS `iot_product`;
CREATE TABLE `iot_product`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '产品 ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '产品名称',
  `product_key` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '产品标识',
  `category_id` bigint NOT NULL COMMENT '产品分类 ID',
  `icon` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品图标',
  `pic_url` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品图片',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品描述',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '产品状态，参见 IotProductStatusEnum 枚举',
  `device_type` tinyint NOT NULL COMMENT '设备类型，参见 IotProductDeviceTypeEnum 枚举',
  `location_type` tinyint NOT NULL COMMENT '定位方式，参见 IotLocationTypeEnum 枚举',
  `net_type` tinyint NULL DEFAULT NULL COMMENT '联网方式，参见 IotNetTypeEnum 枚举',
  `codec_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '编解码器类型',
  `protocol_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'STANDARD' COMMENT '协议类型: STANDARD/MODBUS_RTU/MODBUS_TCP',
  `modbus_slave_id` tinyint NULL DEFAULT 1 COMMENT 'Modbus从站ID（默认1）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 产品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_product
-- ----------------------------
INSERT INTO `iot_product` VALUES (4, '直传电表', '1de24640dfe', 4, NULL, NULL, '3', 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-09-07 19:22:53', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (5, '智能电表', 'f13f57c63e9', 3, NULL, NULL, NULL, 1, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-09-21 08:59:19', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (6, '电表 2', 'f0851ee0ebb', 3, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-10-10 20:35:06', '1', '2025-07-05 01:58:13', b'1', 1);
INSERT INTO `iot_product` VALUES (7, '温湿度V1', 'dcba9928e37', 3, NULL, NULL, '温湿度产品', 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-11-24 17:20:47', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (8, '插座', 'zXXHolcC2Hfxd7I1', 13, 'http://test.yudao.iocoder.cn/e71669a0c827bbb96b3e320b6ed19a9fd3d53027833f880fc38a010cac2a2eff.png', 'http://test.yudao.iocoder.cn/3f55f6955a5d453688eef75c66641fdf66e163de250d93124a2746385f1504a6.jpeg', '我是描述！', 0, 2, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-07 19:41:23', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (9, 'ZGW01', 'PHg5XcqNfDt4tk3p', 10, NULL, 'http://test.yudao.iocoder.cn/3f2a1f61740b56b3e532412b52890a2d4cf29742cfd4ec64969e29844472103c.jpg', NULL, 0, 2, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-14 12:04:03', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (10, '小爱同学', 'YzvHxd4r67sT4s2B', 10, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-14 13:33:53', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (11, '插座', 'jAufEMTF1W6wnPhn', 13, NULL, NULL, NULL, 0, 1, 1, NULL, 'Alink', 'STANDARD', 1, '1', '2024-12-14 15:59:14', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (12, '超长的ProductKey', 'CJVS54fObwZJ9Qe5CJVS54fObwZJ9Qe5', 4, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-16 13:38:44', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (13, '好好长的productkey', 'wSmfNFlmUBfBPOgFwSmfNFlmUBfBPOgFwSmfNFlmUBfBPOgFwSmfNFlmUBfBPOgF', 4, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-16 14:06:38', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (14, '测试产品', 'hBtBtQC6ULI4ewBZ', 5, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-26 12:57:21', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (15, '2222', 'efCs2ruTcmchWF61', 4, NULL, NULL, NULL, 0, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2024-12-30 21:12:10', '1', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (16, '智能马桶', '4aymZgOTOOCrDKRT', 14, NULL, NULL, NULL, 1, 0, 1, 0, 'Alink', 'STANDARD', 1, '1', '2025-01-24 14:10:56', '\"1\"', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (17, '温度感应器', 'fqTn4Afs982Nak4N', 4, NULL, NULL, NULL, 1, 0, 1, 1, 'Alink', 'STANDARD', 1, '1', '2025-02-26 10:58:41', '\"1\"', '2025-07-05 01:58:13', b'0', 1);
INSERT INTO `iot_product` VALUES (18, '电压表', 'yHTaUxHqSdjIQDg0', 4, NULL, NULL, NULL, 0, 0, 1, 1, 'HEX', 'MODBUS_RTU', 1, '1', '2025-11-06 10:19:40', '1', '2025-11-24 16:04:23', b'1', 1);
INSERT INTO `iot_product` VALUES (19, '111111', 'USiKjmOWmfR6cOnZ', 4, NULL, NULL, NULL, 0, 0, 1, 1, 'HEX', 'MODBUS_RTU', 1, '1', '2025-11-24 10:09:07', '1', '2025-11-24 10:09:07', b'0', 1);
INSERT INTO `iot_product` VALUES (20, '温湿度传感器', 'T38AuWfBcu03y5A8', 4, NULL, NULL, NULL, 0, 0, 1, 1, 'HEX', 'MODBUS_TCP', 1, '1', '2025-11-24 15:55:19', '1', '2025-11-24 16:35:20', b'1', 1);
INSERT INTO `iot_product` VALUES (21, '温湿度传感器', 'ivd1LokA0RoWS7eb', 4, NULL, NULL, NULL, 0, 0, 1, 0, 'HEX', 'MODBUS_TCP', 1, '1', '2025-11-24 16:36:17', '1', '2025-11-27 11:26:51', b'0', 1);
INSERT INTO `iot_product` VALUES (22, '继电器', 'fBDgd21sOfQSZxBo', 5, NULL, NULL, NULL, 0, 0, 1, 2, 'HEX', 'MODBUS_RTU', 64, '1', '2025-11-27 10:21:23', '1', '2025-11-27 10:21:23', b'0', 1);

-- ----------------------------
-- Table structure for iot_product_category
-- ----------------------------
DROP TABLE IF EXISTS `iot_product_category`;
CREATE TABLE `iot_product_category`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '分类 ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类名字',
  `sort` int NOT NULL COMMENT '分类排序',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '分类状态',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '分类描述',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 产品分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_product_category
-- ----------------------------
INSERT INTO `iot_product_category` VALUES (4, '传感器', 2, 0, '', '1', '2024-09-07 19:22:53', '1', '2024-12-14 08:37:35', b'0', 1);
INSERT INTO `iot_product_category` VALUES (5, '开关', 1, 0, '', '1', '2024-09-21 08:59:19', '1', '2024-12-14 08:31:56', b'0', 1);
INSERT INTO `iot_product_category` VALUES (8, '表计', 3, 0, NULL, '1', '2024-12-14 08:37:29', '1', '2024-12-14 08:37:29', b'0', 1);
INSERT INTO `iot_product_category` VALUES (9, '灯', 4, 0, NULL, '1', '2024-12-14 08:37:43', '1', '2024-12-14 08:37:43', b'0', 1);
INSERT INTO `iot_product_category` VALUES (10, '网关', 5, 0, NULL, '1', '2024-12-14 08:37:51', '1', '2024-12-14 08:37:51', b'0', 1);
INSERT INTO `iot_product_category` VALUES (11, '风扇', 6, 0, NULL, '1', '2024-12-14 08:38:00', '1', '2024-12-14 08:38:00', b'0', 1);
INSERT INTO `iot_product_category` VALUES (12, '门磁', 7, 0, NULL, '1', '2024-12-14 08:38:09', '1', '2024-12-14 08:38:09', b'0', 1);
INSERT INTO `iot_product_category` VALUES (13, '智能插座', 8, 0, NULL, '1', '2024-12-14 08:38:17', '1', '2024-12-14 08:38:17', b'0', 1);
INSERT INTO `iot_product_category` VALUES (14, '新风', 9, 0, NULL, '1', '2024-12-14 08:38:27', '1', '2024-12-14 08:38:27', b'0', 1);
INSERT INTO `iot_product_category` VALUES (15, '智能手表', 10, 0, NULL, '1', '2024-12-14 08:38:34', '1', '2024-12-14 08:38:34', b'0', 1);

-- ----------------------------
-- Table structure for iot_rule_scene
-- ----------------------------
DROP TABLE IF EXISTS `iot_rule_scene`;
CREATE TABLE `iot_rule_scene`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '数据流转编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据流转名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '数据流转描述',
  `status` tinyint NOT NULL COMMENT '数据流转状态',
  `triggers` json NOT NULL COMMENT '触发器数组',
  `actions` json NOT NULL COMMENT '执行器数组',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 场景联动规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_rule_scene
-- ----------------------------
INSERT INTO `iot_rule_scene` VALUES (1, '11', '', 0, '[{\"type\": 1, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": []}], \"productKey\": \"\", \"deviceNames\": [], \"cronExpression\": null}]', '[{\"type\": 1, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"array\": \"1\", \"struct\": \"1\", \"property_test0\": \"1\"}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"efCs2ruTcmchWF61\", \"deviceNames\": []}}]', '1', '2025-03-28 18:03:21', '1', '2025-03-28 18:11:41', b'0', 1);
INSERT INTO `iot_rule_scene` VALUES (2, '111', '', 0, '[{\"type\": 1, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"12\", \"operator\": \"=\", \"identifier\": \"temperature\"}]}], \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"jiali001\"], \"cronExpression\": null}]', '[{\"type\": 3, \"dataBridgeId\": 11, \"deviceControl\": {\"data\": {}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"\", \"deviceNames\": []}}]', '1', '2025-03-29 12:48:39', '1', '2025-03-29 12:48:39', b'0', 1);
INSERT INTO `iot_rule_scene` VALUES (3, '全组件展示', '完全形态', 0, '[{\"type\": 1, \"conditions\": [{\"type\": \"event\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"10\", \"operator\": \"=\", \"identifier\": \"temperature\", \"identifier0\": \"post\"}]}, {\"type\": \"service\", \"identifier\": \"set\", \"parameters\": [{\"value\": null, \"operator\": \"not null\", \"identifier\": \"temperature\", \"identifier0\": \"get\"}]}, {\"type\": \"property\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"50\", \"operator\": \"!=\", \"identifier\": \"humidity\", \"identifier0\": null}]}], \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"test333\"], \"cronExpression\": null}, {\"type\": 2, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": []}], \"productKey\": \"\", \"deviceNames\": [], \"cronExpression\": \"0 0 0 * * ?\"}]', '[{\"type\": 1, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"times\": \"2025-03-29 17:26:14\", \"D32d2d\": \"文本测试\", \"struct\": \"[{\\\"identifier\\\":\\\"对应左侧 identifier 属性值\\\",\\\"value\\\":\\\"1\\\"}]\", \"d3d3d3d3d3\": 1, \"fg3f43f432f3\": 1}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"efCs2ruTcmchWF61\", \"deviceNames\": [\"testtest\", \"fjb_001\"]}}, {\"type\": 2, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"get\": {\"value\": \"2\", \"identifier\": \"temperature\"}}, \"type\": \"service\", \"identifier\": \"${identifier}\", \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"jiali001\"]}}, {\"type\": 3, \"dataBridgeId\": 11, \"deviceControl\": {\"data\": {}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"\", \"deviceNames\": []}}]', '1', '2025-03-29 13:37:51', '1', '2025-03-29 23:01:43', b'0', 1);

-- ----------------------------
-- Table structure for iot_scene_rule
-- ----------------------------
DROP TABLE IF EXISTS `iot_scene_rule`;
CREATE TABLE `iot_scene_rule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '数据流转编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '数据流转名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '数据流转描述',
  `status` tinyint NOT NULL COMMENT '数据流转状态',
  `last_triggered_time` datetime NULL DEFAULT NULL COMMENT '最近触发时间',
  `triggers` json NOT NULL COMMENT '触发器数组',
  `actions` json NOT NULL COMMENT '执行器数组',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'IoT 场景联动规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_scene_rule
-- ----------------------------
INSERT INTO `iot_scene_rule` VALUES (1, '11', '', 0, NULL, '[{\"type\": 1, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": []}], \"productKey\": \"\", \"deviceNames\": [], \"cronExpression\": null}]', '[{\"type\": 1, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"array\": \"1\", \"struct\": \"1\", \"property_test0\": \"1\"}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"efCs2ruTcmchWF61\", \"deviceNames\": []}}]', '1', '2025-03-28 18:03:21', '1', '2025-11-27 17:08:54', b'1', 1);
INSERT INTO `iot_scene_rule` VALUES (2, '111', '', 0, NULL, '[{\"type\": 1, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"12\", \"operator\": \"=\", \"identifier\": \"temperature\"}]}], \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"jiali001\"], \"cronExpression\": null}]', '[{\"type\": 3, \"dataBridgeId\": 11, \"deviceControl\": {\"data\": {}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"\", \"deviceNames\": []}}]', '1', '2025-03-29 12:48:39', '1', '2025-11-27 17:08:56', b'1', 1);
INSERT INTO `iot_scene_rule` VALUES (3, '全组件展示', '完全形态', 0, NULL, '[{\"type\": 1, \"conditions\": [{\"type\": \"event\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"10\", \"operator\": \"=\", \"identifier\": \"temperature\", \"identifier0\": \"post\"}]}, {\"type\": \"service\", \"identifier\": \"set\", \"parameters\": [{\"value\": null, \"operator\": \"not null\", \"identifier\": \"temperature\", \"identifier0\": \"get\"}]}, {\"type\": \"property\", \"identifier\": \"set\", \"parameters\": [{\"value\": \"50\", \"operator\": \"!=\", \"identifier\": \"humidity\", \"identifier0\": null}]}], \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"test333\"], \"cronExpression\": null}, {\"type\": 2, \"conditions\": [{\"type\": \"property\", \"identifier\": \"set\", \"parameters\": []}], \"productKey\": \"\", \"deviceNames\": [], \"cronExpression\": \"0 0 0 * * ?\"}]', '[{\"type\": 1, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"times\": \"2025-03-29 17:26:14\", \"D32d2d\": \"文本测试\", \"struct\": \"[{\\\"identifier\\\":\\\"对应左侧 identifier 属性值\\\",\\\"value\\\":\\\"1\\\"}]\", \"d3d3d3d3d3\": 1, \"fg3f43f432f3\": 1}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"efCs2ruTcmchWF61\", \"deviceNames\": [\"testtest\", \"fjb_001\"]}}, {\"type\": 2, \"dataBridgeId\": null, \"deviceControl\": {\"data\": {\"get\": {\"value\": \"2\", \"identifier\": \"temperature\"}}, \"type\": \"service\", \"identifier\": \"${identifier}\", \"productKey\": \"fqTn4Afs982Nak4N\", \"deviceNames\": [\"jiali001\"]}}, {\"type\": 3, \"dataBridgeId\": 11, \"deviceControl\": {\"data\": {}, \"type\": \"property\", \"identifier\": \"set\", \"productKey\": \"\", \"deviceNames\": []}}]', '1', '2025-03-29 13:37:51', '1', '2025-03-29 23:01:43', b'0', 1);
INSERT INTO `iot_scene_rule` VALUES (4, '温度高自动闭合继电器', '', 0, '2025-11-27 17:14:07', '[{\"type\": 2, \"value\": \"50\", \"deviceId\": 35, \"operator\": \">=\", \"productId\": 21, \"identifier\": \"temperature\", \"cronExpression\": null, \"conditionGroups\": []}]', '[{\"type\": 2, \"params\": \"\", \"deviceId\": 36, \"productId\": 22, \"identifier\": \"do2On\", \"alertConfigId\": null}]', '1', '2025-11-27 11:28:14', '1', '2025-12-12 11:01:54', b'0', 1);
INSERT INTO `iot_scene_rule` VALUES (5, '温度低自动断开继电器', '', 0, '2025-11-27 17:09:44', '[{\"type\": 2, \"value\": \"30\", \"deviceId\": 35, \"operator\": \"<=\", \"productId\": 21, \"identifier\": \"temperature\", \"cronExpression\": null, \"conditionGroups\": []}]', '[{\"type\": 2, \"params\": \"\", \"deviceId\": 36, \"productId\": 22, \"identifier\": \"do2Off\", \"alertConfigId\": null}]', '1', '2025-11-27 11:30:29', NULL, '2025-11-27 17:09:44', b'0', 1);

-- ----------------------------
-- Table structure for iot_thing_model
-- ----------------------------
DROP TABLE IF EXISTS `iot_thing_model`;
CREATE TABLE `iot_thing_model`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '物模型功能编号',
  `identifier` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '功能标识',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '功能名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '功能描述',
  `product_id` bigint UNSIGNED NOT NULL COMMENT '产品ID（关联 IotProductDO 的 id）',
  `product_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '产品Key（关联 IotProductDO 的 productKey）',
  `type` tinyint UNSIGNED NOT NULL COMMENT '功能类型（1 - 属性，2 - 服务，3 - 事件）',
  `property` json NULL COMMENT '属性（存储 ThingModelProperty 的 JSON 数据）',
  `event` json NULL COMMENT '事件（存储 ThingModelEvent 的 JSON 数据）',
  `service` json NULL COMMENT '服务（存储服务的 JSON 数据）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_product_id`(`product_id` ASC) USING BTREE,
  INDEX `idx_product_key`(`product_key` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 133 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'IoT 产品物模型功能表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_thing_model
-- ----------------------------
INSERT INTO `iot_thing_model` VALUES (80, 'close', '关闭插座', NULL, 11, 'jAufEMTF1W6wnPhn', 2, NULL, NULL, '{\"name\": \"关闭插座\", \"method\": null, \"callType\": \"sync\", \"required\": null, \"identifier\": \"close\", \"inputParams\": [{\"name\": \"开关状态\", \"dataType\": \"bool\", \"dataSpecs\": null, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"status\", \"dataSpecsList\": [{\"name\": \"关\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"开\", \"value\": 1, \"dataType\": \"bool\"}]}], \"outputParams\": [{\"name\": \"开关状态\", \"dataType\": \"bool\", \"dataSpecs\": null, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"status\", \"dataSpecsList\": [{\"name\": \"关\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"开\", \"value\": 1, \"dataType\": \"bool\"}]}]}', '1', '2024-12-26 14:45:17', '1', '2024-12-27 11:35:32', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (81, 'power', '电流功率', NULL, 11, 'jAufEMTF1W6wnPhn', 1, '{\"name\": \"电流功率\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"1200\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"accessMode\": \"r\", \"identifier\": \"power\", \"dataSpecsList\": null}', NULL, NULL, '1', '2024-12-26 14:49:12', '1', '2024-12-26 14:49:12', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (82, 'post', '属性上报', '属性上报事件', 11, 'jAufEMTF1W6wnPhn', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"required\": null, \"identifier\": \"post\", \"outputParams\": [{\"name\": \"电流功率\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1200\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"power\", \"dataSpecsList\": null}]}', NULL, '1', '2024-12-26 14:49:13', '1', '2025-06-29 15:36:59', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (83, 'get', '属性获取', '属性获取服务', 11, 'jAufEMTF1W6wnPhn', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"required\": null, \"identifier\": \"get\", \"inputParams\": [{\"name\": \"电流功率\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1200\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"power\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"电流功率\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1200\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"power\", \"dataSpecsList\": null}]}', '1', '2024-12-26 14:49:13', '1', '2025-06-29 15:37:01', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (84, 'soul', '加热', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 1, '{\"name\": \"加热\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"99\", \"min\": \"0\", \"step\": \"2\", \"unit\": \"W/㎡\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"太阳总辐射\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"soul\", \"dataSpecsList\": null}', NULL, NULL, '1', '2024-12-31 16:22:15', '1', '2025-01-03 13:38:31', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (85, 'post', '属性上报', '属性上报事件', 15, 'efCs2ruTcmchWF61', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"required\": null, \"identifier\": \"post\", \"outputParams\": [{\"name\": \"加热\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"99\", \"min\": \"0\", \"step\": \"2\", \"unit\": \"W/㎡\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"太阳总辐射\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"soul\", \"dataSpecsList\": null}, {\"name\": \"属性test0\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"property_test0\", \"dataSpecsList\": null}, {\"name\": \"时间\", \"dataType\": \"date\", \"dataSpecs\": {\"length\": null, \"dataType\": \"text\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"times\", \"dataSpecsList\": null}, {\"name\": \"结构体\", \"dataType\": \"struct\", \"dataSpecs\": null, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"struct\", \"dataSpecsList\": [{\"name\": \"2\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"2222\", \"min\": \"22\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"2dede\", \"childDataType\": \"float\", \"dataSpecsList\": null}]}, {\"name\": \"队列\", \"dataType\": \"array\", \"dataSpecs\": {\"size\": 5, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"array\", \"dataSpecsList\": null}]}', NULL, '1', '2024-12-31 16:22:15', '1', '2025-02-20 16:58:35', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (86, 'set', '属性设置', '属性设置服务', 15, 'efCs2ruTcmchWF61', 2, NULL, NULL, '{\"name\": \"属性设置\", \"method\": \"thing.service.property.set\", \"callType\": \"async\", \"required\": null, \"identifier\": \"set\", \"inputParams\": [{\"name\": \"加热\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"99\", \"min\": \"0\", \"step\": \"2\", \"unit\": \"W/㎡\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"太阳总辐射\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"soul\", \"dataSpecsList\": null}, {\"name\": \"属性test0\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"property_test0\", \"dataSpecsList\": null}, {\"name\": \"时间\", \"dataType\": \"date\", \"dataSpecs\": {\"length\": null, \"dataType\": \"text\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"times\", \"dataSpecsList\": null}, {\"name\": \"结构体\", \"dataType\": \"struct\", \"dataSpecs\": null, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"struct\", \"dataSpecsList\": [{\"name\": \"2\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"2222\", \"min\": \"22\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"2dede\", \"childDataType\": \"float\", \"dataSpecsList\": null}]}, {\"name\": \"队列\", \"dataType\": \"array\", \"dataSpecs\": {\"size\": 5, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"array\", \"dataSpecsList\": null}], \"outputParams\": []}', '1', '2024-12-31 16:22:15', '1', '2025-02-20 16:58:35', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (87, 'get', '属性获取', '属性获取服务', 15, 'efCs2ruTcmchWF61', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"required\": null, \"identifier\": \"get\", \"inputParams\": [{\"name\": \"加热\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"99\", \"min\": \"0\", \"step\": \"2\", \"unit\": \"W/㎡\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"太阳总辐射\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"soul\", \"dataSpecsList\": null}, {\"name\": \"属性test0\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"property_test0\", \"dataSpecsList\": null}, {\"name\": \"时间\", \"dataType\": \"date\", \"dataSpecs\": {\"length\": null, \"dataType\": \"text\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"times\", \"dataSpecsList\": null}, {\"name\": \"结构体\", \"dataType\": \"struct\", \"dataSpecs\": null, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"struct\", \"dataSpecsList\": [{\"name\": \"2\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"2222\", \"min\": \"22\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"2dede\", \"childDataType\": \"float\", \"dataSpecsList\": null}]}, {\"name\": \"队列\", \"dataType\": \"array\", \"dataSpecs\": {\"size\": 5, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"array\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"加热\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"99\", \"min\": \"0\", \"step\": \"2\", \"unit\": \"W/㎡\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"太阳总辐射\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"soul\", \"dataSpecsList\": null}, {\"name\": \"属性test0\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"property_test0\", \"dataSpecsList\": null}, {\"name\": \"时间\", \"dataType\": \"date\", \"dataSpecs\": {\"length\": null, \"dataType\": \"text\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"times\", \"dataSpecsList\": null}, {\"name\": \"结构体\", \"dataType\": \"struct\", \"dataSpecs\": null, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"struct\", \"dataSpecsList\": [{\"name\": \"2\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"2222\", \"min\": \"22\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"2dede\", \"childDataType\": \"float\", \"dataSpecsList\": null}]}, {\"name\": \"队列\", \"dataType\": \"array\", \"dataSpecs\": {\"size\": 5, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"array\", \"dataSpecsList\": null}]}', '1', '2024-12-31 16:22:15', '1', '2025-02-20 16:58:35', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (88, '5A_test', '5a服务', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 2, NULL, NULL, '{\"name\": \"5a服务\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"5A_test\", \"inputParams\": null, \"outputParams\": null}', '1', '2025-01-01 16:49:22', '1', '2025-01-01 16:49:22', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (89, 'property_test0', '属性test0', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 1, '{\"name\": \"属性test0\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"property_test0\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-01 16:58:23', '1', '2025-01-01 16:58:23', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (90, 'event_test0', 'Event_test0', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 3, NULL, '{\"name\": \"Event_test0\", \"type\": \"info\", \"method\": null, \"required\": null, \"identifier\": \"event_test0\", \"outputParams\": null}', NULL, '1', '2025-01-01 16:59:05', '1', '2025-01-01 16:59:05', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (91, 'times', '时间', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 1, '{\"name\": \"时间\", \"dataType\": \"date\", \"required\": null, \"dataSpecs\": {\"length\": null, \"dataType\": \"text\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"times\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-03 20:21:09', '1', '2025-01-03 20:21:09', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (92, 'struct', '结构体', NULL, 15, 'efCs2ruTcmchWF61', 1, '{\"name\": \"结构体\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"rw\", \"identifier\": \"struct\", \"dataSpecsList\": [{\"name\": \"2\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"2222\", \"min\": \"22\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"2dede\", \"childDataType\": \"float\", \"dataSpecsList\": null}]}', NULL, NULL, '1', '2025-01-03 20:21:30', '1', '2025-02-20 16:58:35', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (93, 'array', '队列', NULL, 15, 'efCs2ruTcmchWF610000000000000000000000000000000000000', 1, '{\"name\": \"队列\", \"dataType\": \"array\", \"required\": null, \"dataSpecs\": {\"size\": 5, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"accessMode\": \"rw\", \"identifier\": \"array\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-03 20:21:58', '1', '2025-01-03 20:21:58', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (94, 'water', '出水量', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"出水量\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"var\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"乏\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"water\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-24 14:11:37', '1', '2025-01-24 14:11:37', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (95, 'post', '属性上报', '属性上报事件', 16, '4aymZgOTOOCrDKRT', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"required\": null, \"identifier\": \"post\", \"outputParams\": [{\"name\": \"出水量\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"var\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"乏\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"water\", \"dataSpecsList\": null}, {\"name\": \"高度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"10\", \"step\": \"1\", \"unit\": \"cm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"厘米\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"height\", \"dataSpecsList\": null}, {\"name\": \"宽度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"1\", \"unit\": \"mm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫米\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"width\", \"dataSpecsList\": null}, {\"name\": \"一二\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1000\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"onetwo\", \"dataSpecsList\": null}, {\"name\": \"一三\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"5\", \"min\": \"1\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"oneThree\", \"dataSpecsList\": null}]}', NULL, '1', '2025-01-24 14:11:37', '1', '2025-06-29 16:11:00', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (96, 'set', '属性设置', '属性设置服务', 16, '4aymZgOTOOCrDKRT', 2, NULL, NULL, '{\"name\": \"属性设置\", \"method\": \"thing.service.property.set\", \"callType\": \"async\", \"required\": null, \"identifier\": \"set\", \"inputParams\": [{\"name\": \"出水量\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"var\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"乏\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"water\", \"dataSpecsList\": null}, {\"name\": \"高度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"10\", \"step\": \"1\", \"unit\": \"cm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"厘米\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"height\", \"dataSpecsList\": null}, {\"name\": \"宽度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"1\", \"unit\": \"mm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫米\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"width\", \"dataSpecsList\": null}, {\"name\": \"一二\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1000\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"onetwo\", \"dataSpecsList\": null}, {\"name\": \"一三\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"5\", \"min\": \"1\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"oneThree\", \"dataSpecsList\": null}], \"outputParams\": []}', '1', '2025-01-24 14:11:37', '1', '2025-06-29 16:10:58', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (97, 'get', '属性获取', '属性获取服务', 16, '4aymZgOTOOCrDKRT', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"required\": null, \"identifier\": \"get\", \"inputParams\": [{\"name\": \"出水量\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"var\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"乏\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"water\", \"dataSpecsList\": null}, {\"name\": \"高度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"10\", \"step\": \"1\", \"unit\": \"cm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"厘米\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"height\", \"dataSpecsList\": null}, {\"name\": \"宽度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"1\", \"unit\": \"mm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫米\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"width\", \"dataSpecsList\": null}, {\"name\": \"一二\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1000\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"onetwo\", \"dataSpecsList\": null}, {\"name\": \"一三\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"5\", \"min\": \"1\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"oneThree\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"出水量\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"var\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"乏\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"water\", \"dataSpecsList\": null}, {\"name\": \"高度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"10\", \"step\": \"1\", \"unit\": \"cm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"厘米\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"height\", \"dataSpecsList\": null}, {\"name\": \"宽度\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"1\", \"unit\": \"mm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫米\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"width\", \"dataSpecsList\": null}, {\"name\": \"一二\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"1000\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"onetwo\", \"dataSpecsList\": null}, {\"name\": \"一三\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"5\", \"min\": \"1\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"oneThree\", \"dataSpecsList\": null}]}', '1', '2025-01-24 14:11:37', '1', '2025-06-29 16:10:56', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (98, 'height', '高度', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"高度\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"50\", \"min\": \"10\", \"step\": \"1\", \"unit\": \"cm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"厘米\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"height\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-27 16:36:04', '1', '2025-01-27 16:36:04', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (99, 'width', '宽度', '132', 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"宽度\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"1\", \"unit\": \"mm\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫米\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"width\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-27 16:36:32', '1', '2025-01-27 22:22:40', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (100, 'onetwo', '一二', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"一二\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"1000\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"onetwo\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-28 22:57:42', '1', '2025-01-28 22:57:42', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (101, 'oneThree', '一三', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"一三\", \"dataType\": \"int\", \"required\": null, \"dataSpecs\": {\"max\": \"5\", \"min\": \"1\", \"step\": \"2\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"oneThree\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-01-28 23:03:17', '1', '2025-01-28 23:03:17', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (102, 'kwhp', '正向有功电能', NULL, 5, 'f13f57c63e9', 1, '{\"name\": \"正向有功电能\", \"dataType\": \"double\", \"required\": null, \"dataSpecs\": {\"max\": \"1000000000\", \"min\": \"-1000000000\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"accessMode\": \"r\", \"identifier\": \"kwhp\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-03-03 21:44:12', '1', '2025-03-03 21:44:12', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (103, 'post', '属性上报', '属性上报事件', 5, 'f13f57c63e9', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"required\": null, \"identifier\": \"post\", \"outputParams\": [{\"name\": \"正向有功电能\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"1000000000\", \"min\": \"-1000000000\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"kwhp\", \"dataSpecsList\": null}]}', NULL, '1', '2025-03-03 21:44:12', '1', '2025-03-03 21:44:12', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (104, 'get', '属性获取', '属性获取服务', 5, 'f13f57c63e9', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"required\": null, \"identifier\": \"get\", \"inputParams\": [{\"name\": \"正向有功电能\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"1000000000\", \"min\": \"-1000000000\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"kwhp\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"正向有功电能\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"1000000000\", \"min\": \"-1000000000\", \"step\": \"1\", \"unit\": \"kW·h\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"千瓦时\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"kwhp\", \"dataSpecsList\": null}]}', '1', '2025-03-03 21:44:12', '1', '2025-03-03 21:44:12', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (105, 'temperature', '温度', NULL, 17, 'fqTn4Afs982Nak4N', 1, '{\"name\": \"温度\", \"dataType\": \"double\", \"required\": null, \"dataSpecs\": {\"max\": \"85\", \"min\": \"-40\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"accessMode\": \"r\", \"identifier\": \"temperature\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-03-15 16:32:09', '1', '2025-03-15 16:32:09', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (106, 'post', '属性上报', '属性上报事件', 17, 'fqTn4Afs982Nak4N', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"required\": null, \"identifier\": \"post\", \"outputParams\": [{\"name\": \"温度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"85\", \"min\": \"-40\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"temperature\", \"dataSpecsList\": null}, {\"name\": \"湿度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"百分比\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"humidity\", \"dataSpecsList\": null}]}', NULL, '1', '2025-03-15 16:32:09', '1', '2025-03-15 16:33:53', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (107, 'get', '属性获取', '属性获取服务', 17, 'fqTn4Afs982Nak4N', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"required\": null, \"identifier\": \"get\", \"inputParams\": [{\"name\": \"温度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"85\", \"min\": \"-40\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"temperature\", \"dataSpecsList\": null}, {\"name\": \"湿度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"百分比\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"humidity\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"温度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"85\", \"min\": \"-40\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"temperature\", \"dataSpecsList\": null}, {\"name\": \"湿度\", \"dataType\": \"double\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"百分比\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"humidity\", \"dataSpecsList\": null}]}', '1', '2025-03-15 16:32:09', '1', '2025-03-15 16:33:53', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (108, 'humidity', '湿度', NULL, 17, 'fqTn4Afs982Nak4N', 1, '{\"name\": \"湿度\", \"dataType\": \"double\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"百分比\", \"defaultValue\": null}, \"accessMode\": \"r\", \"identifier\": \"humidity\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-03-15 16:33:53', '1', '2025-03-15 16:33:53', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (109, 'eat', '吃饭', NULL, 16, '4aymZgOTOOCrDKRT', 3, NULL, '{\"name\": \"吃饭\", \"type\": \"info\", \"method\": null, \"required\": null, \"identifier\": \"eat\", \"outputParams\": [{\"name\": \"米\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"10\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"rice\", \"dataSpecsList\": null}]}', NULL, '1', '2025-06-19 13:15:21', '1', '2025-06-19 13:15:21', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (110, 'u100', 'u100', NULL, 16, '4aymZgOTOOCrDKRT', 2, NULL, NULL, '{\"name\": \"u100\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"u100\", \"inputParams\": [{\"name\": \"a\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"20\", \"min\": \"10\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"a\", \"dataSpecsList\": null}, {\"name\": \"b\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"100\", \"min\": \"50\", \"step\": \"20\", \"unit\": \"pH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"PH值\", \"defaultValue\": null}, \"direction\": \"input\", \"paraOrder\": 0, \"identifier\": \"b\", \"dataSpecsList\": null}], \"outputParams\": [{\"name\": \"r1\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"20\", \"min\": \"10\", \"step\": \"5\", \"unit\": \"dS/m\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"土壤EC值\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"r1\", \"dataSpecsList\": null}, {\"name\": \"r2\", \"dataType\": \"int\", \"dataSpecs\": {\"max\": \"30\", \"min\": \"20\", \"step\": \"5\", \"unit\": \"dS/m\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"土壤EC值\", \"defaultValue\": null}, \"direction\": \"output\", \"paraOrder\": 0, \"identifier\": \"r2\", \"dataSpecsList\": null}]}', '1', '2025-06-21 15:18:58', '1', '2025-06-21 15:18:58', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (111, 'demo', 'demo', NULL, 17, 'fqTn4Afs982Nak4N', 1, '{\"name\": \"demo\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"rw\", \"identifier\": \"demo\", \"dataSpecsList\": [{\"name\": \"a\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"20\", \"min\": \"10\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"a\", \"childDataType\": \"int\", \"dataSpecsList\": null}, {\"name\": \"b\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"50\", \"min\": \"20\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"b\", \"childDataType\": \"int\", \"dataSpecsList\": null}]}', NULL, NULL, '1', '2025-06-29 15:45:11', '\"1\"', '2025-06-29 15:45:55', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (112, 'demo_json', 'demo_json', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"demo_json\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"rw\", \"identifier\": \"demo_json\", \"dataSpecsList\": [{\"name\": \"a\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"20\", \"min\": \"10\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"a\", \"childDataType\": \"int\", \"dataSpecsList\": null}, {\"name\": \"b\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"50\", \"step\": \"30\", \"unit\": \"mg/kg\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"毫克每千克\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"b\", \"childDataType\": \"int\", \"dataSpecsList\": null}]}', NULL, NULL, '1', '2025-06-29 16:11:40', '1', '2025-06-29 16:11:40', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (113, 'demo_array_int', 'demo_array_int', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"demo_array_int\", \"dataType\": \"array\", \"required\": null, \"dataSpecs\": {\"size\": 10, \"dataType\": \"array\", \"childDataType\": \"int\", \"dataSpecsList\": null}, \"accessMode\": \"rw\", \"identifier\": \"demo_array_int\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-06-29 16:31:31', '1', '2025-06-29 16:31:31', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (114, 'demo_array_json', 'demo_array_json', NULL, 16, '4aymZgOTOOCrDKRT', 1, '{\"name\": \"demo_array_json\", \"dataType\": \"array\", \"required\": null, \"dataSpecs\": {\"size\": 10, \"dataType\": \"array\", \"childDataType\": \"struct\", \"dataSpecsList\": [{\"name\": \"a\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"10\", \"min\": \"1\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"a\", \"childDataType\": \"int\", \"dataSpecsList\": null}, {\"name\": \"cc\", \"dataType\": \"struct\", \"required\": null, \"dataSpecs\": {\"max\": \"20\", \"min\": \"10\", \"step\": \"5\", \"unit\": \"L/min\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"升每分钟\", \"defaultValue\": null}, \"accessMode\": null, \"identifier\": \"cc\", \"childDataType\": \"int\", \"dataSpecsList\": null}]}, \"accessMode\": \"rw\", \"identifier\": \"demo_array_json\", \"dataSpecsList\": null}', NULL, NULL, '1', '2025-06-29 16:32:02', '\"1\"', '2025-06-29 16:51:30', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (115, 'voltageA', 'A相电压', NULL, 18, 'yHTaUxHqSdjIQDg0', 1, '{\"name\": \"A相电压\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"500\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"V\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"伏特\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"voltageA\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"pollingInterval\": 10, \"registerAddress\": 0}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-06 10:22:45', '1', '2025-11-24 14:20:17', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (116, 'voltageB', 'B相电压', NULL, 18, 'yHTaUxHqSdjIQDg0', 1, '{\"name\": \"B相电压\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"500\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"V\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"伏特\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"voltageB\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"pollingInterval\": 5, \"registerAddress\": 1}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-06 11:35:47', '1', '2025-11-24 14:20:18', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (117, 'voltageC', 'C相电压', NULL, 18, 'yHTaUxHqSdjIQDg0', 1, '{\"name\": \"C相电压\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"500\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"V\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"伏特\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"voltageC\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"collectionMode\": 1, \"pollingInterval\": 5, \"registerAddress\": 2}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-06 13:35:01', '1', '2025-11-24 15:39:53', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (118, 'temperature', '温度', NULL, 20, 'T38AuWfBcu03y5A8', 1, '{\"name\": \"温度\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"temperature\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"collectionMode\": 1, \"pollingInterval\": 5, \"registerAddress\": 0}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-24 15:56:41', '1', '2025-11-24 16:28:49', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (119, 'humidity', '湿度', NULL, 20, 'T38AuWfBcu03y5A8', 1, '{\"name\": \"湿度\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%RH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"相对湿度\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"humidity\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"collectionMode\": 1, \"pollingInterval\": 5, \"registerAddress\": 1}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-24 16:13:52', '1', '2025-11-24 16:30:15', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (120, 'humidity', '湿度', NULL, 20, 'T38AuWfBcu03y5A8', 1, '{\"name\": \"湿度\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%RH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"相对湿度\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"humidity\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"collectionMode\": 1, \"pollingInterval\": 5, \"registerAddress\": 1}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-24 16:31:05', '1', '2025-11-24 16:31:05', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (121, 'temperature', '温度', NULL, 21, 'ivd1LokA0RoWS7eb', 1, '{\"name\": \"温度\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"°C\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"摄氏度\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"temperature\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 3, \"registerCount\": 1, \"collectionMode\": 1, \"pollingInterval\": 20, \"registerAddress\": 1}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-24 16:37:03', '1', '2025-11-27 13:18:53', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (122, 'humidity', '湿度', NULL, 21, 'ivd1LokA0RoWS7eb', 1, '{\"name\": \"湿度\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"0.1\", \"unit\": \"%RH\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"相对湿度\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"humidity\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 3, \"registerCount\": 1, \"collectionMode\": 2, \"pollingInterval\": 15, \"registerAddress\": 0}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-24 16:37:30', '1', '2025-11-27 14:09:23', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (123, 'jdqopen', '继电器开启', NULL, 21, 'ivd1LokA0RoWS7eb', 2, NULL, NULL, '{\"name\": \"继电器开启\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"jdqopen\", \"inputParams\": null, \"outputParams\": null}', '1', '2025-11-27 10:04:32', '1', '2025-11-27 11:25:46', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (124, 'DI1', 'DI1输入状态', NULL, 22, 'fBDgd21sOfQSZxBo', 1, '{\"name\": \"DI1输入状态\", \"dataType\": \"bool\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"r\", \"identifier\": \"DI1\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 2, \"registerCount\": 1, \"collectionMode\": 1, \"pollingInterval\": 10, \"registerAddress\": 0}, \"dataSpecsList\": [{\"name\": \"断开\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"闭合\", \"value\": 1, \"dataType\": \"bool\"}]}', NULL, NULL, '1', '2025-11-27 10:25:12', '1', '2025-11-27 17:16:04', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (125, 'DI2', 'DI2输入状态', NULL, 22, 'fBDgd21sOfQSZxBo', 1, '{\"name\": \"DI2输入状态\", \"dataType\": \"bool\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"r\", \"identifier\": \"DI2\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 2, \"registerCount\": 1, \"collectionMode\": 1, \"pollingInterval\": 15, \"registerAddress\": 1}, \"dataSpecsList\": [{\"name\": \"断开\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"闭合\", \"value\": 1, \"dataType\": \"bool\"}]}', NULL, NULL, '1', '2025-11-27 10:25:40', '1', '2025-11-27 17:04:34', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (126, 'DO1', 'DO1', NULL, 22, 'fBDgd21sOfQSZxBo', 1, '{\"name\": \"DO1\", \"dataType\": \"float\", \"required\": null, \"dataSpecs\": {\"max\": \"100\", \"min\": \"0\", \"step\": \"1\", \"unit\": \"gear\", \"precise\": null, \"dataType\": \"int\", \"unitName\": \"档\", \"defaultValue\": null}, \"accessMode\": \"rw\", \"identifier\": \"DO1\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 1, \"registerCount\": 2, \"collectionMode\": 1, \"pollingInterval\": 300, \"registerAddress\": 0}, \"dataSpecsList\": null}', NULL, NULL, '1', '2025-11-27 10:27:20', '1', '2025-11-27 10:29:00', b'1', 1);
INSERT INTO `iot_thing_model` VALUES (127, 'DO1', 'DO1继电器状态', NULL, 22, 'fBDgd21sOfQSZxBo', 1, '{\"name\": \"DO1继电器状态\", \"dataType\": \"bool\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"rw\", \"identifier\": \"DO1\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 1, \"registerCount\": 1, \"collectionMode\": 1, \"pollingInterval\": 20, \"registerAddress\": 0}, \"dataSpecsList\": [{\"name\": \"断开\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"闭合\", \"value\": 1, \"dataType\": \"bool\"}]}', NULL, NULL, '1', '2025-11-27 11:17:55', '1', '2025-11-27 17:16:11', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (128, 'DO2', 'DO2继电器状态', NULL, 22, 'fBDgd21sOfQSZxBo', 1, '{\"name\": \"DO2继电器状态\", \"dataType\": \"bool\", \"required\": null, \"dataSpecs\": null, \"accessMode\": \"rw\", \"identifier\": \"DO2\", \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"\", \"functionCode\": 1, \"registerCount\": 1, \"collectionMode\": 1, \"pollingInterval\": 25, \"registerAddress\": 1}, \"dataSpecsList\": [{\"name\": \"断开\", \"value\": 0, \"dataType\": \"bool\"}, {\"name\": \"闭合\", \"value\": 1, \"dataType\": \"bool\"}]}', NULL, NULL, '1', '2025-11-27 11:18:19', '1', '2025-11-27 14:07:45', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (129, 'do1On', '闭合DO1', NULL, 22, 'fBDgd21sOfQSZxBo', 2, NULL, NULL, '{\"name\": \"闭合DO1\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"do1On\", \"inputParams\": null, \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"40050000FF00832B\", \"writeValue\": null, \"functionCode\": null, \"registerCount\": null, \"registerAddress\": null}, \"outputParams\": null}', '1', '2025-11-27 11:19:06', '1', '2025-11-27 11:24:14', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (130, 'do1Off', '断开DO1', NULL, 22, 'fBDgd21sOfQSZxBo', 2, NULL, NULL, '{\"name\": \"断开DO1\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"do1Off\", \"inputParams\": null, \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"400500000000C2DB\", \"writeValue\": null, \"functionCode\": null, \"registerCount\": null, \"registerAddress\": null}, \"outputParams\": null}', '1', '2025-11-27 11:19:42', '1', '2025-11-27 11:19:42', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (131, 'do2On', '闭合DO2', NULL, 22, 'fBDgd21sOfQSZxBo', 2, NULL, NULL, '{\"name\": \"闭合DO2\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"do2On\", \"inputParams\": null, \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"40050001FF00D2EB\", \"writeValue\": null, \"functionCode\": null, \"registerCount\": null, \"registerAddress\": null}, \"outputParams\": null}', '1', '2025-11-27 11:20:11', '1', '2025-11-27 11:20:11', b'0', 1);
INSERT INTO `iot_thing_model` VALUES (132, 'do2Off', '断开DO2', NULL, 22, 'fBDgd21sOfQSZxBo', 2, NULL, NULL, '{\"name\": \"断开DO2\", \"method\": null, \"callType\": \"async\", \"required\": null, \"identifier\": \"do2Off\", \"inputParams\": null, \"modbusConfig\": {\"crcHex\": \"\", \"fullFrame\": \"400500010000931B\", \"writeValue\": null, \"functionCode\": null, \"registerCount\": null, \"registerAddress\": null}, \"outputParams\": null}', '1', '2025-11-27 11:20:50', '1', '2025-11-27 11:20:50', b'0', 1);

-- ----------------------------
-- Table structure for iot_think_model_function
-- ----------------------------
DROP TABLE IF EXISTS `iot_think_model_function`;
CREATE TABLE `iot_think_model_function`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '物模型功能编号',
  `identifier` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '功能标识',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '功能名称',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '功能描述',
  `product_id` bigint UNSIGNED NOT NULL COMMENT '产品ID（关联 IotProductDO 的 id）',
  `product_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '产品Key（关联 IotProductDO 的 productKey）',
  `type` tinyint UNSIGNED NOT NULL COMMENT '功能类型（1 - 属性，2 - 服务，3 - 事件）',
  `property` json NULL COMMENT '属性（存储 ThingModelProperty 的 JSON 数据）',
  `event` json NULL COMMENT '事件（存储 ThingModelEvent 的 JSON 数据）',
  `service` json NULL COMMENT '服务（存储服务的 JSON 数据）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_product_id`(`product_id` ASC) USING BTREE,
  INDEX `idx_product_key`(`product_key` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'IoT 产品物模型功能表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iot_think_model_function
-- ----------------------------
INSERT INTO `iot_think_model_function` VALUES (7, 'Temperature', '温度', '当前温度值', 1001, 'smart-sensor-001', 1, '{\"name\": \"温度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 100.0, \"min\": -10.0, \"step\": 0.1, \"unit\": \"℃\"}}, \"required\": true, \"accessMode\": \"r\", \"identifier\": \"Temperature\", \"description\": \"当前温度值\"}', NULL, NULL, '1', '2024-09-17 19:44:17', '1', '2024-09-17 19:45:19', b'1', 1);
INSERT INTO `iot_think_model_function` VALUES (8, 'post', '属性上报', '属性上报事件', 1001, 'smart-sensor-001', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"identifier\": \"post\", \"outputData\": [{\"name\": \"湿度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 100.0, \"min\": 0.0, \"step\": 0.1, \"unit\": \"%\"}}, \"direction\": \"output\", \"identifier\": \"Humidity\", \"description\": \"当前湿度值\"}, {\"name\": \"温度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 222.0, \"min\": -111.0, \"step\": 0.1, \"unit\": \"℃\"}}, \"direction\": \"output\", \"identifier\": \"Temperature\", \"description\": \"当前温度值\"}], \"description\": \"属性上报事件\"}', NULL, '1', '2024-09-17 19:44:17', '1', '2024-09-17 19:57:19', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (9, 'get', '属性获取', '属性获取服务', 1001, 'smart-sensor-001', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"inputData\": [{\"name\": \"属性标识符列表\", \"dataType\": {\"type\": \"array\", \"specs\": {\"item\": {\"type\": \"text\", \"specs\": null}, \"size\": 0}}, \"direction\": \"input\", \"identifier\": \"properties\", \"description\": \"需要获取的属性标识符列表\"}], \"identifier\": \"get\", \"outputData\": [{\"name\": \"湿度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 100.0, \"min\": 0.0, \"step\": 0.1, \"unit\": \"%\"}}, \"direction\": \"output\", \"identifier\": \"Humidity\", \"description\": \"当前湿度值\"}, {\"name\": \"温度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 222.0, \"min\": -111.0, \"step\": 0.1, \"unit\": \"℃\"}}, \"direction\": \"output\", \"identifier\": \"Temperature\", \"description\": \"当前温度值\"}], \"description\": \"属性获取服务\"}', '1', '2024-09-17 19:44:17', '1', '2024-09-17 19:57:19', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (10, 'Humidity', '湿度', '当前湿度值', 1001, 'smart-sensor-001', 1, '{\"name\": \"湿度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 100.0, \"min\": 0.0, \"step\": 0.1, \"unit\": \"%\"}}, \"required\": true, \"accessMode\": \"r\", \"identifier\": \"Humidity\", \"description\": \"当前湿度值\"}', NULL, NULL, '1', '2024-09-17 19:44:23', '1', '2024-09-17 19:44:23', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (11, 'Temperature', '温度', '当前温度值', 1001, 'smart-sensor-001', 1, '{\"name\": \"温度\", \"dataType\": {\"type\": \"float\", \"specs\": {\"max\": 222.0, \"min\": -111.0, \"step\": 0.1, \"unit\": \"℃\"}}, \"required\": true, \"accessMode\": \"r\", \"identifier\": \"Temperature\", \"description\": \"当前温度值\"}', NULL, NULL, '1', '2024-09-17 19:46:00', '1', '2024-09-17 19:55:36', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (13, '1', '1', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"required\": true, \"accessMode\": \"rw\", \"identifier\": null, \"description\": \"1\"}', NULL, NULL, '1', '2024-09-30 11:09:51', '1', '2024-09-30 11:31:25', b'1', 1);
INSERT INTO `iot_think_model_function` VALUES (14, 'post', '属性上报', '属性上报事件', 5, 'f13f57c63e9', 3, NULL, '{\"name\": \"属性上报\", \"type\": \"info\", \"method\": \"thing.event.property.post\", \"identifier\": \"post\", \"outputData\": [{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 2, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}, {\"name\": null, \"dataType\": {\"type\": \"double\", \"specs\": {\"max\": 999999.0, \"min\": 0.0, \"step\": 0.01, \"unit\": \"千瓦时/kW·h\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 999999999, \"min\": 0, \"step\": 1, \"unit\": \"伏\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}], \"description\": \"属性上报事件\"}', NULL, '1', '2024-09-30 11:09:52', '1', '2024-10-10 20:54:32', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (15, 'set', '属性设置', '属性设置服务', 5, 'f13f57c63e9', 2, NULL, NULL, '{\"name\": \"属性设置\", \"method\": \"thing.service.property.set\", \"callType\": \"async\", \"inputData\": [{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"input\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"input\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 2, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"input\", \"identifier\": null, \"description\": null}], \"identifier\": \"set\", \"outputData\": [], \"description\": \"属性设置服务\"}', '1', '2024-09-30 11:09:52', '1', '2024-10-10 20:54:32', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (16, 'get', '属性获取', '属性获取服务', 5, 'f13f57c63e9', 2, NULL, NULL, '{\"name\": \"属性获取\", \"method\": \"thing.service.property.get\", \"callType\": \"async\", \"inputData\": [{\"name\": \"属性标识符列表\", \"dataType\": {\"type\": \"array\", \"specs\": {\"item\": {\"type\": \"text\", \"specs\": null}, \"size\": 0}}, \"direction\": \"input\", \"identifier\": \"properties\", \"description\": \"需要获取的属性标识符列表\"}], \"identifier\": \"get\", \"outputData\": [{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": \"1\"}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 2, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}, {\"name\": null, \"dataType\": {\"type\": \"double\", \"specs\": {\"max\": 999999.0, \"min\": 0.0, \"step\": 0.01, \"unit\": \"千瓦时/kW·h\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}, {\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 999999999, \"min\": 0, \"step\": 1, \"unit\": \"伏\"}}, \"direction\": \"output\", \"identifier\": null, \"description\": null}], \"description\": \"属性获取服务\"}', '1', '2024-09-30 11:09:52', '1', '2024-10-10 20:54:32', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (17, '2', '1', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"required\": true, \"accessMode\": \"rw\", \"identifier\": null, \"description\": \"1\"}', NULL, NULL, '1', '2024-09-30 11:21:26', '1', '2024-09-30 11:21:26', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (18, '1', '2', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 1, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"required\": true, \"accessMode\": \"rw\", \"identifier\": null, \"description\": \"1\"}', NULL, NULL, '1', '2024-09-30 11:39:58', '1', '2024-09-30 11:39:58', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (19, '3', '3', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 2, \"min\": 1, \"step\": 1, \"unit\": \"1\"}}, \"required\": true, \"accessMode\": \"rw\", \"identifier\": null, \"description\": null}', NULL, NULL, '1', '2024-09-30 12:15:15', '1', '2024-09-30 12:15:15', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (20, 'ActiveEnergyImport', '正向有功总电能', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"double\", \"specs\": {\"max\": 999999.0, \"min\": 0.0, \"step\": 0.01, \"unit\": \"千瓦时/kW·h\"}}, \"required\": true, \"accessMode\": \"r\", \"identifier\": null, \"description\": null}', NULL, NULL, '1', '2024-09-30 12:17:33', '1', '2024-09-30 12:17:33', b'0', 1);
INSERT INTO `iot_think_model_function` VALUES (21, 'ua', 'A相电压', NULL, 5, 'f13f57c63e9', 1, '{\"name\": null, \"dataType\": {\"type\": \"int\", \"specs\": {\"max\": 999999999, \"min\": 0, \"step\": 1, \"unit\": \"伏\"}}, \"required\": true, \"accessMode\": \"r\", \"identifier\": null, \"description\": null}', NULL, NULL, '1', '2024-10-10 20:54:32', '1', '2024-10-10 20:54:32', b'0', 1);

SET FOREIGN_KEY_CHECKS = 1;
