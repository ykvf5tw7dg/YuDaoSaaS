/*
 CRM 模块表结构（MySQL）
 依据 yudao-module-crm 中 DO/Mapper 逆向整理。
 使用方式：在已导入 sql/mysql/ruoyi-vue-pro.sql 的数据库上执行本脚本（字典与菜单数据已在主库脚本中）。

 行为说明：
 1) CREATE TABLE IF NOT EXISTS：表不存在则整表创建。
 2) 存储过程 + CALL：对已存在的表补齐缺失的列与普通索引（与上方定义一致）；新表已由 CREATE 建全时不会产生变更。
 3) 不删除列、不修改已有列类型；若需删列/改类型请单独评估后手写 ALTER。
 4) 脚本末尾使用 DELIMITER 定义存储过程，请用 mysql 客户端或支持 DELIMITER 的工具执行；仅支持单条执行的客户端需拆成「先执行过程定义与 CALL」两段。

 若仅修改了上方 CREATE TABLE 段落：依次执行
   python sql/tools/gen_crm_schema_patch.py > sql/mysql/crm_schema_patch_calls.sql
   python sql/tools/merge_crm_sql.py
 以重新合并「补齐」段中的 CALL 列表。
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for crm_business_status_type
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_business_status_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '状态类型名',
  `dept_ids` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '使用的部门编号（逗号分隔）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 商机状态组';

-- ----------------------------
-- Table structure for crm_business_status
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_business_status` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `type_id` bigint NOT NULL COMMENT '状态类型编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '状态名',
  `percent` int NULL DEFAULT NULL COMMENT '赢单率，百分比',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_type_id` (`type_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 商机状态';

-- ----------------------------
-- Table structure for crm_product_category
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_product_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分类名称',
  `parent_id` bigint NOT NULL DEFAULT 0 COMMENT '父级编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_parent_id` (`parent_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 产品分类';

-- ----------------------------
-- Table structure for crm_product
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '产品名称',
  `no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品编码',
  `unit` int NULL DEFAULT NULL COMMENT '单位',
  `price` decimal(24, 6) NOT NULL DEFAULT 0.000000 COMMENT '价格，单位：元',
  `status` int NOT NULL DEFAULT 0 COMMENT '状态',
  `category_id` bigint NULL DEFAULT NULL COMMENT '产品分类编号',
  `description` varchar(4096) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品描述',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人的用户编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE,
  KEY `idx_category_id` (`category_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 产品';

-- ----------------------------
-- Table structure for crm_customer
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_customer` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '客户名称',
  `follow_up_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '跟进状态',
  `contact_last_time` datetime NULL DEFAULT NULL COMMENT '最后跟进时间',
  `contact_last_content` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '最后跟进内容',
  `contact_next_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人的用户编号',
  `owner_time` datetime NULL DEFAULT NULL COMMENT '成为负责人的时间',
  `lock_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '锁定状态',
  `deal_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '成交状态',
  `mobile` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机',
  `telephone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `qq` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'QQ',
  `wechat` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '微信',
  `email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `area_id` int NULL DEFAULT NULL COMMENT '所在地',
  `detail_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `industry_id` int NULL DEFAULT NULL COMMENT '所属行业',
  `level` int NULL DEFAULT NULL COMMENT '客户等级',
  `source` int NULL DEFAULT NULL COMMENT '客户来源',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 客户';

-- ----------------------------
-- Table structure for crm_clue
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_clue` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '线索名称',
  `follow_up_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '跟进状态',
  `contact_last_time` datetime NULL DEFAULT NULL COMMENT '最后跟进时间',
  `contact_last_content` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '最后跟进内容',
  `contact_next_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人的用户编号',
  `transform_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '转化状态',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `mobile` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `telephone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `qq` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'QQ',
  `wechat` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '微信',
  `email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `area_id` int NULL DEFAULT NULL COMMENT '所在地',
  `detail_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `industry_id` int NULL DEFAULT NULL COMMENT '所属行业',
  `level` int NULL DEFAULT NULL COMMENT '客户等级',
  `source` int NULL DEFAULT NULL COMMENT '客户来源',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 线索';

-- ----------------------------
-- Table structure for crm_contact
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_contact` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系人姓名',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `contact_last_time` datetime NULL DEFAULT NULL COMMENT '最后跟进时间',
  `contact_last_content` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '最后跟进内容',
  `contact_next_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人用户编号',
  `mobile` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `telephone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `qq` bigint NULL DEFAULT NULL COMMENT 'QQ',
  `wechat` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '微信',
  `area_id` int NULL DEFAULT NULL COMMENT '所在地',
  `detail_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `sex` int NULL DEFAULT NULL COMMENT '性别',
  `master` bit(1) NULL DEFAULT NULL COMMENT '是否关键决策人',
  `post` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '职位',
  `parent_id` bigint NULL DEFAULT NULL COMMENT '直属上级',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 联系人';

-- ----------------------------
-- Table structure for crm_business
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_business` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '商机名称',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `follow_up_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '跟进状态',
  `contact_last_time` datetime NULL DEFAULT NULL COMMENT '最后跟进时间',
  `contact_next_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人的用户编号',
  `status_type_id` bigint NULL DEFAULT NULL COMMENT '商机状态组编号',
  `status_id` bigint NULL DEFAULT NULL COMMENT '商机状态编号',
  `end_status` int NULL DEFAULT NULL COMMENT '结束状态',
  `end_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '结束时的备注',
  `deal_time` datetime NULL DEFAULT NULL COMMENT '预计成交日期',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '产品总金额，单位：元',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT '整单折扣，百分比',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '商机总金额，单位：元',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 商机';

-- ----------------------------
-- Table structure for crm_business_product
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_business_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `business_id` bigint NOT NULL COMMENT '商机编号',
  `product_id` bigint NOT NULL COMMENT '产品编号',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '产品单价，单位：元',
  `business_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '商机价格，单位：元',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT '数量',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '总计价格，单位：元',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_business_id` (`business_id`) USING BTREE,
  KEY `idx_product_id` (`product_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 商机产品';

-- ----------------------------
-- Table structure for crm_contact_business
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_contact_business` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `contact_id` bigint NOT NULL COMMENT '联系人编号',
  `business_id` bigint NOT NULL COMMENT '商机编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_contact_id` (`contact_id`) USING BTREE,
  KEY `idx_business_id` (`business_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 联系人与商机关联';

-- ----------------------------
-- Table structure for crm_contract
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_contract` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '合同编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '合同名称',
  `no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '合同编号',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `business_id` bigint NULL DEFAULT NULL COMMENT '商机编号',
  `contact_last_time` datetime NULL DEFAULT NULL COMMENT '最后跟进时间',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人的用户编号',
  `process_instance_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工作流编号',
  `audit_status` int NULL DEFAULT NULL COMMENT '审批状态',
  `order_date` datetime NULL DEFAULT NULL COMMENT '下单日期',
  `start_time` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '产品总金额，单位：元',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT '整单折扣',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '合同总金额',
  `sign_contact_id` bigint NULL DEFAULT NULL COMMENT '客户签约人',
  `sign_user_id` bigint NULL DEFAULT NULL COMMENT '公司签约人',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE,
  KEY `idx_business_id` (`business_id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE,
  KEY `idx_process_instance_id` (`process_instance_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 合同';

-- ----------------------------
-- Table structure for crm_contract_config
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_contract_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `notify_enabled` bit(1) NULL DEFAULT NULL COMMENT '是否开启提前提醒',
  `notify_days` int NULL DEFAULT NULL COMMENT '提前提醒天数',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 合同配置';

-- ----------------------------
-- Table structure for crm_contract_product
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_contract_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `contract_id` bigint NOT NULL COMMENT '合同编号',
  `product_id` bigint NOT NULL COMMENT '产品编号',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '产品单价，单位：元',
  `contract_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '合同价格，单位：元',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT '数量',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT '总计价格，单位：元',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_contract_id` (`contract_id`) USING BTREE,
  KEY `idx_product_id` (`product_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 合同产品';

-- ----------------------------
-- Table structure for crm_receivable_plan
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_receivable_plan` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `period` int NULL DEFAULT NULL COMMENT '期数',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `contract_id` bigint NULL DEFAULT NULL COMMENT '合同编号',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人编号',
  `return_time` datetime NULL DEFAULT NULL COMMENT '计划回款日期',
  `return_type` int NULL DEFAULT NULL COMMENT '计划回款类型',
  `price` decimal(24, 6) NULL DEFAULT NULL COMMENT '计划回款金额，单位：元',
  `receivable_id` bigint NULL DEFAULT NULL COMMENT '回款编号',
  `remind_days` int NULL DEFAULT NULL COMMENT '提前几天提醒',
  `remind_time` datetime NULL DEFAULT NULL COMMENT '提醒日期',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE,
  KEY `idx_contract_id` (`contract_id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE,
  KEY `idx_receivable_id` (`receivable_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 回款计划';

-- ----------------------------
-- Table structure for crm_receivable
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_receivable` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回款编号',
  `plan_id` bigint NULL DEFAULT NULL COMMENT '回款计划编号',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `contract_id` bigint NULL DEFAULT NULL COMMENT '合同编号',
  `owner_user_id` bigint NULL DEFAULT NULL COMMENT '负责人编号',
  `return_time` datetime NULL DEFAULT NULL COMMENT '回款日期',
  `return_type` int NULL DEFAULT NULL COMMENT '回款方式',
  `price` decimal(24, 6) NULL DEFAULT NULL COMMENT '回款金额，单位：元',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `process_instance_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工作流编号',
  `audit_status` int NULL DEFAULT NULL COMMENT '审批状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_customer_id` (`customer_id`) USING BTREE,
  KEY `idx_contract_id` (`contract_id`) USING BTREE,
  KEY `idx_owner_user_id` (`owner_user_id`) USING BTREE,
  KEY `idx_plan_id` (`plan_id`) USING BTREE,
  KEY `idx_process_instance_id` (`process_instance_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 回款';

-- ----------------------------
-- Table structure for crm_permission
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_permission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `biz_type` int NOT NULL COMMENT '数据类型',
  `biz_id` bigint NOT NULL COMMENT '数据编号',
  `user_id` bigint NOT NULL COMMENT '用户编号',
  `level` int NOT NULL COMMENT '权限级别',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_biz` (`biz_type`, `biz_id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 数据权限';

-- ----------------------------
-- Table structure for crm_follow_up_record
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_follow_up_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `biz_type` int NOT NULL COMMENT '数据类型',
  `biz_id` bigint NOT NULL COMMENT '数据编号',
  `type` int NULL DEFAULT NULL COMMENT '跟进类型',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '跟进内容',
  `next_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `pic_urls` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '图片（逗号分隔）',
  `file_urls` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '附件（逗号分隔）',
  `business_ids` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '关联商机编号（逗号分隔）',
  `contact_ids` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '关联联系人编号（逗号分隔）',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_biz` (`biz_type`, `biz_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 跟进记录';

-- ----------------------------
-- Table structure for crm_customer_limit_config
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_customer_limit_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `type` int NOT NULL COMMENT '规则类型',
  `user_ids` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规则适用人群（逗号分隔）',
  `dept_ids` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规则适用部门（逗号分隔）',
  `max_count` int NULL DEFAULT NULL COMMENT '数量上限',
  `deal_count_enabled` bit(1) NULL DEFAULT NULL COMMENT '成交客户是否占有拥有客户数',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 客户限制配置';

-- ----------------------------
-- Table structure for crm_customer_pool_config
-- ----------------------------
CREATE TABLE IF NOT EXISTS `crm_customer_pool_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `enabled` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否启用客户公海',
  `contact_expire_days` int NULL DEFAULT NULL COMMENT '未跟进放入公海天数',
  `deal_expire_days` int NULL DEFAULT NULL COMMENT '未成交放入公海天数',
  `notify_enabled` bit(1) NULL DEFAULT NULL COMMENT '是否开启提前提醒',
  `notify_days` int NULL DEFAULT NULL COMMENT '提前提醒天数',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 客户公海配置';

-- ==================== 补齐已存在表中缺失的列与索引（与上方定义一致；新表已由 CREATE 建全则此处为 no-op） ====================
DELIMITER $$

DROP PROCEDURE IF EXISTS `crm_add_column_if_missing`$$
CREATE PROCEDURE `crm_add_column_if_missing`(IN p_table VARCHAR(64), IN p_column VARCHAR(64), IN p_coldef TEXT)
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table)
     AND NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table AND COLUMN_NAME = p_column) THEN
    SET @crm_alter_sql = CONCAT('ALTER TABLE `', p_table, '` ADD COLUMN `', p_column, '` ', p_coldef);
    PREPARE crm_ps FROM @crm_alter_sql;
    EXECUTE crm_ps;
    DEALLOCATE PREPARE crm_ps;
  END IF;
END$$

DROP PROCEDURE IF EXISTS `crm_add_index_if_missing`$$
CREATE PROCEDURE `crm_add_index_if_missing`(IN p_table VARCHAR(64), IN p_index VARCHAR(64), IN p_cols_sql TEXT)
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table)
     AND NOT EXISTS (SELECT 1 FROM information_schema.STATISTICS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table AND INDEX_NAME = p_index) THEN
    SET @crm_idx_sql = CONCAT('ALTER TABLE `', p_table, '` ADD INDEX `', p_index, '` ', p_cols_sql);
    PREPARE crm_ps2 FROM @crm_idx_sql;
    EXECUTE crm_ps2;
    DEALLOCATE PREPARE crm_ps2;
  END IF;
END$$

DELIMITER ;
CALL crm_add_column_if_missing('crm_business_status_type', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_business_status_type', 'name', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '''' COMMENT ''状态类型名''');
CALL crm_add_column_if_missing('crm_business_status_type', 'dept_ids', 'varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''使用的部门编号（逗号分隔）''');
CALL crm_add_column_if_missing('crm_business_status_type', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_business_status_type', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_business_status_type', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_business_status_type', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_business_status_type', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_business_status_type', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_business_status', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_business_status', 'type_id', 'bigint NOT NULL COMMENT ''状态类型编号''');
CALL crm_add_column_if_missing('crm_business_status', 'name', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '''' COMMENT ''状态名''');
CALL crm_add_column_if_missing('crm_business_status', 'percent', 'int NULL DEFAULT NULL COMMENT ''赢单率，百分比''');
CALL crm_add_column_if_missing('crm_business_status', 'sort', 'int NOT NULL DEFAULT 0 COMMENT ''排序''');
CALL crm_add_column_if_missing('crm_business_status', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_business_status', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_business_status', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_business_status', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_business_status', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_business_status', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_product_category', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''分类编号''');
CALL crm_add_column_if_missing('crm_product_category', 'name', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '''' COMMENT ''分类名称''');
CALL crm_add_column_if_missing('crm_product_category', 'parent_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''父级编号''');
CALL crm_add_column_if_missing('crm_product_category', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_product_category', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_product_category', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_product_category', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_product_category', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_product_category', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_product', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_product', 'name', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '''' COMMENT ''产品名称''');
CALL crm_add_column_if_missing('crm_product', 'no', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''产品编码''');
CALL crm_add_column_if_missing('crm_product', 'unit', 'int NULL DEFAULT NULL COMMENT ''单位''');
CALL crm_add_column_if_missing('crm_product', 'price', 'decimal(24, 6) NOT NULL DEFAULT 0.000000 COMMENT ''价格，单位：元''');
CALL crm_add_column_if_missing('crm_product', 'status', 'int NOT NULL DEFAULT 0 COMMENT ''状态''');
CALL crm_add_column_if_missing('crm_product', 'category_id', 'bigint NULL DEFAULT NULL COMMENT ''产品分类编号''');
CALL crm_add_column_if_missing('crm_product', 'description', 'varchar(4096) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''产品描述''');
CALL crm_add_column_if_missing('crm_product', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人的用户编号''');
CALL crm_add_column_if_missing('crm_product', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_product', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_product', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_product', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_product', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_product', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_customer', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_customer', 'name', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''客户名称''');
CALL crm_add_column_if_missing('crm_customer', 'follow_up_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''跟进状态''');
CALL crm_add_column_if_missing('crm_customer', 'contact_last_time', 'datetime NULL DEFAULT NULL COMMENT ''最后跟进时间''');
CALL crm_add_column_if_missing('crm_customer', 'contact_last_content', 'varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''最后跟进内容''');
CALL crm_add_column_if_missing('crm_customer', 'contact_next_time', 'datetime NULL DEFAULT NULL COMMENT ''下次联系时间''');
CALL crm_add_column_if_missing('crm_customer', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人的用户编号''');
CALL crm_add_column_if_missing('crm_customer', 'owner_time', 'datetime NULL DEFAULT NULL COMMENT ''成为负责人的时间''');
CALL crm_add_column_if_missing('crm_customer', 'lock_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''锁定状态''');
CALL crm_add_column_if_missing('crm_customer', 'deal_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''成交状态''');
CALL crm_add_column_if_missing('crm_customer', 'mobile', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''手机''');
CALL crm_add_column_if_missing('crm_customer', 'telephone', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''电话''');
CALL crm_add_column_if_missing('crm_customer', 'qq', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''QQ''');
CALL crm_add_column_if_missing('crm_customer', 'wechat', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''微信''');
CALL crm_add_column_if_missing('crm_customer', 'email', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''邮箱''');
CALL crm_add_column_if_missing('crm_customer', 'area_id', 'int NULL DEFAULT NULL COMMENT ''所在地''');
CALL crm_add_column_if_missing('crm_customer', 'detail_address', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''详细地址''');
CALL crm_add_column_if_missing('crm_customer', 'industry_id', 'int NULL DEFAULT NULL COMMENT ''所属行业''');
CALL crm_add_column_if_missing('crm_customer', 'level', 'int NULL DEFAULT NULL COMMENT ''客户等级''');
CALL crm_add_column_if_missing('crm_customer', 'source', 'int NULL DEFAULT NULL COMMENT ''客户来源''');
CALL crm_add_column_if_missing('crm_customer', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_customer', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_customer', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_customer', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_customer', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_customer', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_customer', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_clue', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_clue', 'name', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''线索名称''');
CALL crm_add_column_if_missing('crm_clue', 'follow_up_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''跟进状态''');
CALL crm_add_column_if_missing('crm_clue', 'contact_last_time', 'datetime NULL DEFAULT NULL COMMENT ''最后跟进时间''');
CALL crm_add_column_if_missing('crm_clue', 'contact_last_content', 'varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''最后跟进内容''');
CALL crm_add_column_if_missing('crm_clue', 'contact_next_time', 'datetime NULL DEFAULT NULL COMMENT ''下次联系时间''');
CALL crm_add_column_if_missing('crm_clue', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人的用户编号''');
CALL crm_add_column_if_missing('crm_clue', 'transform_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''转化状态''');
CALL crm_add_column_if_missing('crm_clue', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_clue', 'mobile', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''手机号''');
CALL crm_add_column_if_missing('crm_clue', 'telephone', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''电话''');
CALL crm_add_column_if_missing('crm_clue', 'qq', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''QQ''');
CALL crm_add_column_if_missing('crm_clue', 'wechat', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''微信''');
CALL crm_add_column_if_missing('crm_clue', 'email', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''邮箱''');
CALL crm_add_column_if_missing('crm_clue', 'area_id', 'int NULL DEFAULT NULL COMMENT ''所在地''');
CALL crm_add_column_if_missing('crm_clue', 'detail_address', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''详细地址''');
CALL crm_add_column_if_missing('crm_clue', 'industry_id', 'int NULL DEFAULT NULL COMMENT ''所属行业''');
CALL crm_add_column_if_missing('crm_clue', 'level', 'int NULL DEFAULT NULL COMMENT ''客户等级''');
CALL crm_add_column_if_missing('crm_clue', 'source', 'int NULL DEFAULT NULL COMMENT ''客户来源''');
CALL crm_add_column_if_missing('crm_clue', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_clue', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_clue', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_clue', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_clue', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_clue', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_clue', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_contact', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_contact', 'name', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''联系人姓名''');
CALL crm_add_column_if_missing('crm_contact', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_contact', 'contact_last_time', 'datetime NULL DEFAULT NULL COMMENT ''最后跟进时间''');
CALL crm_add_column_if_missing('crm_contact', 'contact_last_content', 'varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''最后跟进内容''');
CALL crm_add_column_if_missing('crm_contact', 'contact_next_time', 'datetime NULL DEFAULT NULL COMMENT ''下次联系时间''');
CALL crm_add_column_if_missing('crm_contact', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人用户编号''');
CALL crm_add_column_if_missing('crm_contact', 'mobile', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''手机号''');
CALL crm_add_column_if_missing('crm_contact', 'telephone', 'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''电话''');
CALL crm_add_column_if_missing('crm_contact', 'email', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''电子邮箱''');
CALL crm_add_column_if_missing('crm_contact', 'qq', 'bigint NULL DEFAULT NULL COMMENT ''QQ''');
CALL crm_add_column_if_missing('crm_contact', 'wechat', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''微信''');
CALL crm_add_column_if_missing('crm_contact', 'area_id', 'int NULL DEFAULT NULL COMMENT ''所在地''');
CALL crm_add_column_if_missing('crm_contact', 'detail_address', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''详细地址''');
CALL crm_add_column_if_missing('crm_contact', 'sex', 'int NULL DEFAULT NULL COMMENT ''性别''');
CALL crm_add_column_if_missing('crm_contact', 'master', 'bit(1) NULL DEFAULT NULL COMMENT ''是否关键决策人''');
CALL crm_add_column_if_missing('crm_contact', 'post', 'varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''职位''');
CALL crm_add_column_if_missing('crm_contact', 'parent_id', 'bigint NULL DEFAULT NULL COMMENT ''直属上级''');
CALL crm_add_column_if_missing('crm_contact', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_contact', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_contact', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_contact', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_contact', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_contact', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_contact', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_business', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_business', 'name', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''商机名称''');
CALL crm_add_column_if_missing('crm_business', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_business', 'follow_up_status', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''跟进状态''');
CALL crm_add_column_if_missing('crm_business', 'contact_last_time', 'datetime NULL DEFAULT NULL COMMENT ''最后跟进时间''');
CALL crm_add_column_if_missing('crm_business', 'contact_next_time', 'datetime NULL DEFAULT NULL COMMENT ''下次联系时间''');
CALL crm_add_column_if_missing('crm_business', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人的用户编号''');
CALL crm_add_column_if_missing('crm_business', 'status_type_id', 'bigint NULL DEFAULT NULL COMMENT ''商机状态组编号''');
CALL crm_add_column_if_missing('crm_business', 'status_id', 'bigint NULL DEFAULT NULL COMMENT ''商机状态编号''');
CALL crm_add_column_if_missing('crm_business', 'end_status', 'int NULL DEFAULT NULL COMMENT ''结束状态''');
CALL crm_add_column_if_missing('crm_business', 'end_remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''结束时的备注''');
CALL crm_add_column_if_missing('crm_business', 'deal_time', 'datetime NULL DEFAULT NULL COMMENT ''预计成交日期''');
CALL crm_add_column_if_missing('crm_business', 'total_product_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''产品总金额，单位：元''');
CALL crm_add_column_if_missing('crm_business', 'discount_percent', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''整单折扣，百分比''');
CALL crm_add_column_if_missing('crm_business', 'total_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''商机总金额，单位：元''');
CALL crm_add_column_if_missing('crm_business', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_business', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_business', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_business', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_business', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_business', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_business', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_business_product', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_business_product', 'business_id', 'bigint NOT NULL COMMENT ''商机编号''');
CALL crm_add_column_if_missing('crm_business_product', 'product_id', 'bigint NOT NULL COMMENT ''产品编号''');
CALL crm_add_column_if_missing('crm_business_product', 'product_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''产品单价，单位：元''');
CALL crm_add_column_if_missing('crm_business_product', 'business_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''商机价格，单位：元''');
CALL crm_add_column_if_missing('crm_business_product', 'count', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''数量''');
CALL crm_add_column_if_missing('crm_business_product', 'total_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''总计价格，单位：元''');
CALL crm_add_column_if_missing('crm_business_product', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_business_product', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_business_product', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_business_product', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_business_product', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_business_product', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_contact_business', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_contact_business', 'contact_id', 'bigint NOT NULL COMMENT ''联系人编号''');
CALL crm_add_column_if_missing('crm_contact_business', 'business_id', 'bigint NOT NULL COMMENT ''商机编号''');
CALL crm_add_column_if_missing('crm_contact_business', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_contact_business', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_contact_business', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_contact_business', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_contact_business', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_contact_business', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_contract', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''合同编号''');
CALL crm_add_column_if_missing('crm_contract', 'name', 'varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''合同名称''');
CALL crm_add_column_if_missing('crm_contract', 'no', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''合同编号''');
CALL crm_add_column_if_missing('crm_contract', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_contract', 'business_id', 'bigint NULL DEFAULT NULL COMMENT ''商机编号''');
CALL crm_add_column_if_missing('crm_contract', 'contact_last_time', 'datetime NULL DEFAULT NULL COMMENT ''最后跟进时间''');
CALL crm_add_column_if_missing('crm_contract', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人的用户编号''');
CALL crm_add_column_if_missing('crm_contract', 'process_instance_id', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''工作流编号''');
CALL crm_add_column_if_missing('crm_contract', 'audit_status', 'int NULL DEFAULT NULL COMMENT ''审批状态''');
CALL crm_add_column_if_missing('crm_contract', 'order_date', 'datetime NULL DEFAULT NULL COMMENT ''下单日期''');
CALL crm_add_column_if_missing('crm_contract', 'start_time', 'datetime NULL DEFAULT NULL COMMENT ''开始时间''');
CALL crm_add_column_if_missing('crm_contract', 'end_time', 'datetime NULL DEFAULT NULL COMMENT ''结束时间''');
CALL crm_add_column_if_missing('crm_contract', 'total_product_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''产品总金额，单位：元''');
CALL crm_add_column_if_missing('crm_contract', 'discount_percent', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''整单折扣''');
CALL crm_add_column_if_missing('crm_contract', 'total_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''合同总金额''');
CALL crm_add_column_if_missing('crm_contract', 'sign_contact_id', 'bigint NULL DEFAULT NULL COMMENT ''客户签约人''');
CALL crm_add_column_if_missing('crm_contract', 'sign_user_id', 'bigint NULL DEFAULT NULL COMMENT ''公司签约人''');
CALL crm_add_column_if_missing('crm_contract', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_contract', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_contract', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_contract', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_contract', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_contract', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_contract', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_contract_config', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_contract_config', 'notify_enabled', 'bit(1) NULL DEFAULT NULL COMMENT ''是否开启提前提醒''');
CALL crm_add_column_if_missing('crm_contract_config', 'notify_days', 'int NULL DEFAULT NULL COMMENT ''提前提醒天数''');
CALL crm_add_column_if_missing('crm_contract_config', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_contract_config', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_contract_config', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_contract_config', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_contract_config', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_contract_config', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_contract_product', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''主键''');
CALL crm_add_column_if_missing('crm_contract_product', 'contract_id', 'bigint NOT NULL COMMENT ''合同编号''');
CALL crm_add_column_if_missing('crm_contract_product', 'product_id', 'bigint NOT NULL COMMENT ''产品编号''');
CALL crm_add_column_if_missing('crm_contract_product', 'product_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''产品单价，单位：元''');
CALL crm_add_column_if_missing('crm_contract_product', 'contract_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''合同价格，单位：元''');
CALL crm_add_column_if_missing('crm_contract_product', 'count', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''数量''');
CALL crm_add_column_if_missing('crm_contract_product', 'total_price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''总计价格，单位：元''');
CALL crm_add_column_if_missing('crm_contract_product', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_contract_product', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_contract_product', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_contract_product', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_contract_product', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_contract_product', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'period', 'int NULL DEFAULT NULL COMMENT ''期数''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'contract_id', 'bigint NULL DEFAULT NULL COMMENT ''合同编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'return_time', 'datetime NULL DEFAULT NULL COMMENT ''计划回款日期''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'return_type', 'int NULL DEFAULT NULL COMMENT ''计划回款类型''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''计划回款金额，单位：元''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'receivable_id', 'bigint NULL DEFAULT NULL COMMENT ''回款编号''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'remind_days', 'int NULL DEFAULT NULL COMMENT ''提前几天提醒''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'remind_time', 'datetime NULL DEFAULT NULL COMMENT ''提醒日期''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_receivable_plan', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_receivable', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_receivable', 'no', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''回款编号''');
CALL crm_add_column_if_missing('crm_receivable', 'plan_id', 'bigint NULL DEFAULT NULL COMMENT ''回款计划编号''');
CALL crm_add_column_if_missing('crm_receivable', 'customer_id', 'bigint NULL DEFAULT NULL COMMENT ''客户编号''');
CALL crm_add_column_if_missing('crm_receivable', 'contract_id', 'bigint NULL DEFAULT NULL COMMENT ''合同编号''');
CALL crm_add_column_if_missing('crm_receivable', 'owner_user_id', 'bigint NULL DEFAULT NULL COMMENT ''负责人编号''');
CALL crm_add_column_if_missing('crm_receivable', 'return_time', 'datetime NULL DEFAULT NULL COMMENT ''回款日期''');
CALL crm_add_column_if_missing('crm_receivable', 'return_type', 'int NULL DEFAULT NULL COMMENT ''回款方式''');
CALL crm_add_column_if_missing('crm_receivable', 'price', 'decimal(24, 6) NULL DEFAULT NULL COMMENT ''回款金额，单位：元''');
CALL crm_add_column_if_missing('crm_receivable', 'remark', 'varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''备注''');
CALL crm_add_column_if_missing('crm_receivable', 'process_instance_id', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''工作流编号''');
CALL crm_add_column_if_missing('crm_receivable', 'audit_status', 'int NULL DEFAULT NULL COMMENT ''审批状态''');
CALL crm_add_column_if_missing('crm_receivable', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_receivable', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_receivable', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_receivable', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_receivable', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_receivable', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_permission', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_permission', 'biz_type', 'int NOT NULL COMMENT ''数据类型''');
CALL crm_add_column_if_missing('crm_permission', 'biz_id', 'bigint NOT NULL COMMENT ''数据编号''');
CALL crm_add_column_if_missing('crm_permission', 'user_id', 'bigint NOT NULL COMMENT ''用户编号''');
CALL crm_add_column_if_missing('crm_permission', 'level', 'int NOT NULL COMMENT ''权限级别''');
CALL crm_add_column_if_missing('crm_permission', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_permission', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_permission', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_permission', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_permission', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_permission', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'biz_type', 'int NOT NULL COMMENT ''数据类型''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'biz_id', 'bigint NOT NULL COMMENT ''数据编号''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'type', 'int NULL DEFAULT NULL COMMENT ''跟进类型''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'content', 'text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT ''跟进内容''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'next_time', 'datetime NULL DEFAULT NULL COMMENT ''下次联系时间''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'pic_urls', 'text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT ''图片（逗号分隔）''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'file_urls', 'text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT ''附件（逗号分隔）''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'business_ids', 'text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT ''关联商机编号（逗号分隔）''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'contact_ids', 'text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT ''关联联系人编号（逗号分隔）''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_follow_up_record', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'type', 'int NOT NULL COMMENT ''规则类型''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'user_ids', 'varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''规则适用人群（逗号分隔）''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'dept_ids', 'varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT ''规则适用部门（逗号分隔）''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'max_count', 'int NULL DEFAULT NULL COMMENT ''数量上限''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'deal_count_enabled', 'bit(1) NULL DEFAULT NULL COMMENT ''成交客户是否占有拥有客户数''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_customer_limit_config', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'id', 'bigint NOT NULL AUTO_INCREMENT COMMENT ''编号''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'enabled', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否启用客户公海''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'contact_expire_days', 'int NULL DEFAULT NULL COMMENT ''未跟进放入公海天数''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'deal_expire_days', 'int NULL DEFAULT NULL COMMENT ''未成交放入公海天数''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'notify_enabled', 'bit(1) NULL DEFAULT NULL COMMENT ''是否开启提前提醒''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'notify_days', 'int NULL DEFAULT NULL COMMENT ''提前提醒天数''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'creator', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''创建者''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'create_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT ''创建时间''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'updater', 'varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '''' COMMENT ''更新者''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'update_time', 'datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT ''更新时间''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'deleted', 'bit(1) NOT NULL DEFAULT b''0'' COMMENT ''是否删除''');
CALL crm_add_column_if_missing('crm_customer_pool_config', 'tenant_id', 'bigint NOT NULL DEFAULT 0 COMMENT ''租户编号''');
CALL crm_add_index_if_missing('crm_business_status', 'idx_type_id', '(`type_id`)');
CALL crm_add_index_if_missing('crm_product_category', 'idx_parent_id', '(`parent_id`)');
CALL crm_add_index_if_missing('crm_product', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_product', 'idx_category_id', '(`category_id`)');
CALL crm_add_index_if_missing('crm_customer', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_clue', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_clue', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_contact', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_contact', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_business', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_business', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_business_product', 'idx_business_id', '(`business_id`)');
CALL crm_add_index_if_missing('crm_business_product', 'idx_product_id', '(`product_id`)');
CALL crm_add_index_if_missing('crm_contact_business', 'idx_contact_id', '(`contact_id`)');
CALL crm_add_index_if_missing('crm_contact_business', 'idx_business_id', '(`business_id`)');
CALL crm_add_index_if_missing('crm_contract', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_contract', 'idx_business_id', '(`business_id`)');
CALL crm_add_index_if_missing('crm_contract', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_contract', 'idx_process_instance_id', '(`process_instance_id`)');
CALL crm_add_index_if_missing('crm_contract_product', 'idx_contract_id', '(`contract_id`)');
CALL crm_add_index_if_missing('crm_contract_product', 'idx_product_id', '(`product_id`)');
CALL crm_add_index_if_missing('crm_receivable_plan', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_receivable_plan', 'idx_contract_id', '(`contract_id`)');
CALL crm_add_index_if_missing('crm_receivable_plan', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_receivable_plan', 'idx_receivable_id', '(`receivable_id`)');
CALL crm_add_index_if_missing('crm_receivable', 'idx_customer_id', '(`customer_id`)');
CALL crm_add_index_if_missing('crm_receivable', 'idx_contract_id', '(`contract_id`)');
CALL crm_add_index_if_missing('crm_receivable', 'idx_owner_user_id', '(`owner_user_id`)');
CALL crm_add_index_if_missing('crm_receivable', 'idx_plan_id', '(`plan_id`)');
CALL crm_add_index_if_missing('crm_receivable', 'idx_process_instance_id', '(`process_instance_id`)');
CALL crm_add_index_if_missing('crm_permission', 'idx_biz', '(`biz_type`, `biz_id`)');
CALL crm_add_index_if_missing('crm_permission', 'idx_user_id', '(`user_id`)');
CALL crm_add_index_if_missing('crm_follow_up_record', 'idx_biz', '(`biz_type`, `biz_id`)');

DROP PROCEDURE IF EXISTS `crm_add_column_if_missing`;
DROP PROCEDURE IF EXISTS `crm_add_index_if_missing`;

SET FOREIGN_KEY_CHECKS = 1;
