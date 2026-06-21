SET NAMES utf8mb4;

-- Shop V1.0.0 首次安装脚本：只初始化 Shop 模块相关表、默认配置、菜单和权限。
-- 注意：本脚本不创建 MySQL database，不创建或升级开源底座表，也不创建 shop_schema_version；版本表由 Java 迁移器维护。

-- shop_category：商品分类表，用于维护门店商品的分类树、排序、启停状态和分类备注。
CREATE TABLE IF NOT EXISTS `shop_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类编号',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类名称',
  `parent_id` bigint NOT NULL DEFAULT 0 COMMENT '父分类编号',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 开启，1 关闭',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_parent_id` (`parent_id`) USING BTREE,
  KEY `idx_name` (`name`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 商品分类表';

-- shop_product：商品主表，用于维护商品图片、名称、分类、售价、当前库存、库存预警和上下架状态。
CREATE TABLE IF NOT EXISTS `shop_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品编号',
  `image_url` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '商品图片地址',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '商品名称',
  `category_id` bigint NOT NULL COMMENT '分类编号',
  `sale_price` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '售价',
  `stock_count` int NOT NULL DEFAULT 0 COMMENT '当前库存',
  `warning_stock_count` int NOT NULL DEFAULT 0 COMMENT '预警库存',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 开启，1 关闭',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_category_id` (`category_id`) USING BTREE,
  KEY `idx_name` (`name`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 商品表';

-- shop_stock_record：商品库存流水表，用于记录出售、取消出售、进货、取消进货等库存变动审计。
CREATE TABLE IF NOT EXISTS `shop_stock_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '流水编号',
  `product_id` bigint NOT NULL COMMENT '商品编号',
  `product_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '商品名称快照',
  `biz_type` tinyint NOT NULL COMMENT '业务类型：10 出售扣减，20 取消出售回补，30 进货入库，40 取消进货扣回',
  `biz_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '业务编号',
  `biz_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '业务单号',
  `stock_delta` int NOT NULL COMMENT '库存变动数量，正数增加，负数减少',
  `stock_before` int NULL DEFAULT NULL COMMENT '变动前库存',
  `stock_after` int NULL DEFAULT NULL COMMENT '变动后库存',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_product_id` (`product_id`) USING BTREE,
  KEY `idx_biz` (`biz_type`, `biz_id`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 商品库存流水表';

-- shop_member：会员主表，用于维护线下会员姓名、手机号、当前积分、启停状态和备注。
CREATE TABLE IF NOT EXISTS `shop_member` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '会员编号',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '会员姓名',
  `mobile` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `point` int NOT NULL DEFAULT 0 COMMENT '当前积分',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 开启，1 关闭',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_tenant_mobile` (`tenant_id`, `mobile`) USING BTREE,
  KEY `idx_name` (`name`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 会员表';

-- shop_point_rule：积分规则表，用于配置消费金额和赠送积分的换算比例、生效时间和舍入方式。
CREATE TABLE IF NOT EXISTS `shop_point_rule` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '规则编号',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '规则名称',
  `rate` decimal(10,4) NOT NULL DEFAULT 0.0000 COMMENT '积分比例，例如每 1 元获得多少积分',
  `rounding_mode` tinyint NOT NULL DEFAULT 10 COMMENT '舍入方式：10 向下取整，20 四舍五入，30 向上取整',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 开启，1 关闭',
  `effective_start_time` datetime NULL DEFAULT NULL COMMENT '生效开始时间',
  `effective_end_time` datetime NULL DEFAULT NULL COMMENT '生效结束时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 积分规则表';

-- shop_setting：Shop 业务设置表，用于保存库存预警等模块级配置项。
CREATE TABLE IF NOT EXISTS `shop_setting` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '设置编号',
  `key_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设置键',
  `setting_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设置值',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_tenant_key` (`tenant_id`, `key_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 业务设置表';

-- shop_member_point_record：会员积分流水表，用于记录销售赠送、取消回退、管理员手动调整等积分变动和规则快照。
CREATE TABLE IF NOT EXISTS `shop_member_point_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '流水编号',
  `member_id` bigint NOT NULL COMMENT '会员编号',
  `biz_type` tinyint NOT NULL COMMENT '业务类型：10 购买商品获得积分，20 取消订单退回积分，30 管理员手动增加积分，40 管理员手动减少积分',
  `biz_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '业务编号',
  `biz_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '业务单号',
  `point_delta` int NOT NULL COMMENT '变动积分，正数增加，负数减少',
  `point_after` int NOT NULL COMMENT '变动后积分',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '变动原因',
  `paid_amount` decimal(18,2) NULL DEFAULT NULL COMMENT '参与积分计算的实付金额',
  `rule_id` bigint NULL DEFAULT NULL COMMENT '积分规则编号快照',
  `rule_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '积分规则名称快照',
  `rule_rate` decimal(10,4) NULL DEFAULT NULL COMMENT '积分比例快照',
  `rounding_mode` tinyint NULL DEFAULT NULL COMMENT '舍入方式快照',
  `rule_snapshot` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '积分规则完整快照 JSON',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_member_time` (`member_id`, `create_time`) USING BTREE,
  KEY `idx_biz` (`biz_type`, `biz_id`) USING BTREE,
  KEY `idx_operator_id` (`operator_id`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 会员积分流水表';

-- shop_sale_order：销售订单主表，用于记录线下销售订单、会员快照、实付金额、赠送积分、取消状态和操作人。
CREATE TABLE IF NOT EXISTS `shop_sale_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单编号',
  `no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单号',
  `member_id` bigint NULL DEFAULT NULL COMMENT '会员编号',
  `member_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '会员姓名快照',
  `member_mobile_snapshot` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '会员手机号快照',
  `status` tinyint NOT NULL DEFAULT 10 COMMENT '订单状态：10 正常，20 已取消',
  `total_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '商品原价合计',
  `paid_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '实付金额',
  `paid_adjustment_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '实付合计二次调整金额，正数表示优惠，负数表示加价',
  `paid_adjustment_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '实付合计二次调整原因',
  `give_point` int NOT NULL DEFAULT 0 COMMENT '本单赠送积分',
  `point_rule_snapshot` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '积分规则快照 JSON',
  `order_time` datetime NOT NULL COMMENT '下单时间',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '取消时间',
  `cancel_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '取消原因',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_tenant_no` (`tenant_id`, `no`) USING BTREE,
  KEY `idx_member_id` (`member_id`) USING BTREE,
  KEY `idx_status_time` (`status`, `order_time`) USING BTREE,
  KEY `idx_operator_id` (`operator_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 出售订单表';

-- shop_sale_order_item：销售订单明细表，用于记录订单内每个商品的名称、图片、分类、售价、实付单价和数量快照。
CREATE TABLE IF NOT EXISTS `shop_sale_order_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细编号',
  `order_id` bigint NOT NULL COMMENT '订单编号',
  `product_id` bigint NOT NULL COMMENT '商品编号',
  `product_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '商品名称快照',
  `product_image_snapshot` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '商品图片快照',
  `category_id_snapshot` bigint NULL DEFAULT NULL COMMENT '分类编号快照',
  `category_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '分类名称快照',
  `sale_price_snapshot` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '商品售价快照',
  `actual_price` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '实际付款单价',
  `count` int NOT NULL DEFAULT 0 COMMENT '购买数量',
  `total_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '明细实付金额',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_order_id` (`order_id`) USING BTREE,
  KEY `idx_product_id` (`product_id`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 出售订单明细表';

-- shop_supplier：供应商主表，用于维护供应商联系人、电话、地址、累计进货金额和当前欠款金额。
CREATE TABLE IF NOT EXISTS `shop_supplier` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '供应商编号',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '供应商名称',
  `contact_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '负责人姓名',
  `phone` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '地址',
  `total_purchase_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '进货总金额',
  `debt_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '欠款金额',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 开启，1 关闭',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_name` (`name`) USING BTREE,
  KEY `idx_phone` (`phone`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 供应商表';

-- shop_purchase_order：进货单主表，用于记录进货批次、供应商快照、进货金额、已付金额、欠款、状态和操作人。
CREATE TABLE IF NOT EXISTS `shop_purchase_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '进货单编号',
  `no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '进货单号',
  `supplier_id` bigint NOT NULL COMMENT '供应商编号',
  `supplier_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '供应商名称快照',
  `supplier_contact_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '供应商负责人姓名快照',
  `supplier_phone_snapshot` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '供应商电话快照',
  `supplier_address_snapshot` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '供应商地址快照',
  `status` tinyint NOT NULL DEFAULT 10 COMMENT '进货单状态：10 未结清，20 已结清，30 已取消',
  `purchase_time` datetime NOT NULL COMMENT '进货时间',
  `total_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '进货总金额',
  `paid_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '已付金额',
  `debt_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '欠款金额',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '取消时间',
  `cancel_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '取消原因',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_tenant_no` (`tenant_id`, `no`) USING BTREE,
  KEY `idx_supplier_id` (`supplier_id`) USING BTREE,
  KEY `idx_status_time` (`status`, `purchase_time`) USING BTREE,
  KEY `idx_operator_id` (`operator_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 进货记录表';

-- shop_purchase_order_item：进货单明细表，用于记录每个进货商品的商品快照、进价、数量和明细金额。
CREATE TABLE IF NOT EXISTS `shop_purchase_order_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细编号',
  `order_id` bigint NOT NULL COMMENT '进货单编号',
  `product_id` bigint NOT NULL COMMENT '商品编号',
  `product_name_snapshot` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '商品名称快照',
  `product_image_snapshot` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '商品图片快照',
  `purchase_price` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '进价',
  `count` int NOT NULL DEFAULT 0 COMMENT '进货数量',
  `total_amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '明细金额',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_order_id` (`order_id`) USING BTREE,
  KEY `idx_product_id` (`product_id`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 进货明细表';

-- shop_purchase_payment_record：进货还款记录表，用于记录供应商欠款的每次还款金额、还款时间、备注和操作人。
CREATE TABLE IF NOT EXISTS `shop_purchase_payment_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '还款记录编号',
  `purchase_order_id` bigint NOT NULL COMMENT '进货单编号',
  `supplier_id` bigint NOT NULL COMMENT '供应商编号',
  `amount` decimal(18,2) NOT NULL DEFAULT 0.00 COMMENT '还款金额',
  `payment_time` datetime NOT NULL COMMENT '还款时间',
  `payment_method` tinyint NULL DEFAULT NULL COMMENT '还款方式：10 微信，20 支付宝，30 银行卡',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_purchase_order_id` (`purchase_order_id`) USING BTREE,
  KEY `idx_supplier_id` (`supplier_id`) USING BTREE,
  KEY `idx_payment_time` (`payment_time`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 进货还款记录表';

-- shop_backup_record：备份审计记录表，只记录备份任务和文件元信息；实际 .shopbak 文件以磁盘扫描结果为准。
CREATE TABLE IF NOT EXISTS `shop_backup_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '备份记录编号',
  `source` tinyint NOT NULL COMMENT '备份来源：10 系统自动备份，20 用户手动备份，30 恢复前自动备份',
  `backup_time` datetime NOT NULL COMMENT '备份时间',
  `schema_version` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备份时的 Shop 数据库版本',
  `backup_format_version` int NULL DEFAULT NULL COMMENT '备份文件格式版本',
  `content_hash` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备份内容指纹 SHA-256',
  `year_value` int NOT NULL COMMENT '年份',
  `month_value` int NOT NULL COMMENT '月份',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '文件名称',
  `file_path` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '文件路径',
  `file_size` bigint NULL DEFAULT NULL COMMENT '文件大小，单位字节',
  `encrypted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否加密',
  `asset_count` int NOT NULL DEFAULT 0 COMMENT '备份内图片资产数量',
  `asset_missing_count` int NOT NULL DEFAULT 0 COMMENT '备份时缺失的图片资产数量',
  `status` tinyint NOT NULL DEFAULT 10 COMMENT '备份状态：10 处理中，20 成功，30 失败',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人编号',
  `fail_reason` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '失败原因',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_year_month` (`year_value`, `month_value`) USING BTREE,
  KEY `idx_backup_time` (`backup_time`) USING BTREE,
  KEY `idx_source` (`source`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_content_hash` (`content_hash`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 备份记录表';

-- shop_backup_delete_record：备份删除审计表，用于记录管理员删除备份文件的文件名、路径、原因和操作人。
CREATE TABLE IF NOT EXISTS `shop_backup_delete_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '删除记录编号',
  `source` tinyint NOT NULL COMMENT '删除来源：10 用户主动删除，20 系统自动清理',
  `delete_time` datetime NOT NULL COMMENT '删除时间',
  `file_count` int NOT NULL DEFAULT 0 COMMENT '删除文件数量',
  `file_list` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '删除文件清单 JSON',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_delete_time` (`delete_time`) USING BTREE,
  KEY `idx_source` (`source`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 备份删除记录表';

-- shop_restore_record：恢复审计记录表，用于记录从 .shopbak 恢复的任务状态、耗时、来源文件和失败原因。
CREATE TABLE IF NOT EXISTS `shop_restore_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '恢复记录编号',
  `backup_record_id` bigint NULL DEFAULT NULL COMMENT '被恢复的备份记录编号；从孤立备份文件恢复时为空',
  `before_backup_record_id` bigint NULL DEFAULT NULL COMMENT '恢复前自动备份记录编号',
  `file_path` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '恢复文件路径',
  `schema_version` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '恢复文件对应的 Shop 数据库版本',
  `restore_time` datetime NOT NULL COMMENT '恢复时间',
  `status` tinyint NOT NULL DEFAULT 10 COMMENT '恢复状态：10 处理中，20 成功，30 失败',
  `operator_id` bigint NOT NULL COMMENT '操作人编号',
  `fail_reason` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '失败原因',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_backup_record_id` (`backup_record_id`) USING BTREE,
  KEY `idx_restore_time` (`restore_time`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Shop 数据恢复记录表';

-- 默认业务配置：初始化 Shop 模块运行所需的库存预警等基础配置。
INSERT INTO `shop_setting` (`key_name`, `setting_value`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT 'default_warning_stock_count', '10', '默认库存预警数量', 'system', NOW(), 'system', NOW(), b'0', 0
WHERE NOT EXISTS (
  SELECT 1 FROM `shop_setting` WHERE `tenant_id` = 0 AND `key_name` = 'default_warning_stock_count'
);

INSERT INTO `shop_setting` (`key_name`, `setting_value`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT 'default_warning_stock_count', '10', '默认库存预警数量', 'system', NOW(), 'system', NOW(), b'0', t.`id`
  FROM `system_tenant` t
 WHERE t.`deleted` = b'0'
   AND t.`status` = 0
   AND NOT EXISTS (
     SELECT 1
       FROM `shop_setting` s
      WHERE s.`tenant_id` = t.`id`
        AND s.`key_name` = 'default_warning_stock_count'
        AND s.`deleted` = b'0'
   );

UPDATE `shop_setting`
   SET `remark` = '默认库存预警数量',
       `updater` = 'system',
       `update_time` = NOW()
 WHERE `key_name` = 'default_warning_stock_count'
   AND `deleted` = b'0'
   AND `remark` = '????????';

-- Shop 管理系统配置：只维护 shop.* 配置项，默认值仅首次插入，后续用户修改不被初始化脚本覆盖。
INSERT INTO `shop_setting` (`key_name`, `setting_value`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
('shop.account.allow-register', 'false', '是否允许注册新的 Shop 管理账号', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.api-log.retention-days', '30', 'Shop API 访问日志保留天数', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.api-error-log.retention-days', '90', 'Shop API 错误日志保留天数', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.operate-log.retention-days', '180', 'Shop 操作日志保留天数，仅清理 request_url 包含 /shop/ 的操作日志', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.login-log.retention-days', '180', 'Shop 登录日志保留天数，清理管理后台登录日志', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.backup.auto-enabled', 'true', '是否允许 Shop 数据定时备份任务执行', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.backup.retention-months', '2', 'Shop 备份文件保留月份数，系统自动清理会删除更早月份的 .shopbak 文件', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.backup-record.retention-months', '12', 'Shop 备份记录日志保留月份数，仅清理数据库审计记录，不删除备份文件', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.backup-delete-record.retention-months', '12', 'Shop 备份文件删除日志保留月份数', 'system', NOW(), 'system', NOW(), b'0', 0),
('shop.restore-record.retention-months', '12', 'Shop 恢复记录日志保留月份数', 'system', NOW(), 'system', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE
  `remark` = VALUES(`remark`),
  `updater` = 'system',
  `update_time` = NOW(),
  `deleted` = b'0';

-- Shop 默认定时任务：使用框架调度表注册 Shop 自己的任务，任务处理器和展示范围都限定为 shop 前缀。
INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 数据定时备份', 1, 'shopAutoBackupJob', '', '0 0 2 * * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopAutoBackupJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop API 访问日志清理', 1, 'shopAccessLogCleanJob', 'retentionDays=30', '0 30 3 * * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopAccessLogCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop API 错误日志清理', 1, 'shopErrorLogCleanJob', 'retentionDays=90', '0 45 3 * * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopErrorLogCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 过期备份文件清理', 1, 'shopBackupCleanupJob', 'retentionMonths=2', '0 0 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopBackupCleanupJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 操作日志清理', 1, 'shopOperateLogCleanJob', 'retentionDays=180', '0 10 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopOperateLogCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 登录日志清理', 1, 'shopLoginLogCleanJob', 'retentionDays=180', '0 20 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopLoginLogCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 备份记录日志清理', 1, 'shopBackupRecordCleanJob', 'retentionMonths=12', '0 30 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopBackupRecordCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 备份文件删除记录清理', 1, 'shopBackupDeleteRecordCleanJob', 'retentionMonths=12', '0 40 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopBackupDeleteRecordCleanJob' AND `deleted` = b'0'
);

INSERT INTO `infra_job` (`name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 'Shop 恢复记录日志清理', 1, 'shopRestoreRecordCleanJob', 'retentionMonths=12', '0 50 0 1 * ?', 0, 0, 0, 'system', NOW(), 'system', NOW(), b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `infra_job` WHERE `handler_name` = 'shopRestoreRecordCleanJob' AND `deleted` = b'0'
);

UPDATE `infra_job`
   SET `name` = CASE `handler_name`
       WHEN 'shopAutoBackupJob' THEN 'Shop 数据定时备份'
       WHEN 'shopAccessLogCleanJob' THEN 'Shop API 访问日志清理'
       WHEN 'shopErrorLogCleanJob' THEN 'Shop API 错误日志清理'
       WHEN 'shopBackupCleanupJob' THEN 'Shop 过期备份文件清理'
       WHEN 'shopOperateLogCleanJob' THEN 'Shop 操作日志清理'
       WHEN 'shopLoginLogCleanJob' THEN 'Shop 登录日志清理'
       WHEN 'shopBackupRecordCleanJob' THEN 'Shop 备份记录日志清理'
       WHEN 'shopBackupDeleteRecordCleanJob' THEN 'Shop 备份文件删除记录清理'
       WHEN 'shopRestoreRecordCleanJob' THEN 'Shop 恢复记录日志清理'
       ELSE `name`
       END,
       `status` = 1,
       `handler_param` = CASE
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopAccessLogCleanJob' THEN 'retentionDays=30'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopErrorLogCleanJob' THEN 'retentionDays=90'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopBackupCleanupJob' THEN 'retentionMonths=2'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopOperateLogCleanJob' THEN 'retentionDays=180'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopLoginLogCleanJob' THEN 'retentionDays=180'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopBackupRecordCleanJob' THEN 'retentionMonths=12'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopBackupDeleteRecordCleanJob' THEN 'retentionMonths=12'
       WHEN (`handler_param` IS NULL OR `handler_param` = '') AND `handler_name` = 'shopRestoreRecordCleanJob' THEN 'retentionMonths=12'
       ELSE `handler_param`
       END,
       `cron_expression` = CASE
       WHEN `handler_name` = 'shopAutoBackupJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 0 2 * * ?'
       WHEN `handler_name` = 'shopAccessLogCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 30 3 * * ?'
       WHEN `handler_name` = 'shopErrorLogCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 45 3 * * ?'
       WHEN `handler_name` = 'shopBackupCleanupJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 0 0 1 * ?'
       WHEN `handler_name` = 'shopOperateLogCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 10 0 1 * ?'
       WHEN `handler_name` = 'shopLoginLogCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 20 0 1 * ?'
       WHEN `handler_name` = 'shopBackupRecordCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 30 0 1 * ?'
       WHEN `handler_name` = 'shopBackupDeleteRecordCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 40 0 1 * ?'
       WHEN `handler_name` = 'shopRestoreRecordCleanJob' AND (`cron_expression` IS NULL OR `cron_expression` = '') THEN '0 50 0 1 * ?'
       ELSE `cron_expression`
       END,
       `retry_count` = IFNULL(`retry_count`, 0),
       `retry_interval` = IFNULL(`retry_interval`, 0),
       `monitor_timeout` = IFNULL(`monitor_timeout`, 0),
       `updater` = 'system',
       `update_time` = NOW(),
       `deleted` = b'0'
 WHERE `handler_name` IN ('shopAutoBackupJob', 'shopAccessLogCleanJob', 'shopErrorLogCleanJob', 'shopBackupCleanupJob',
                          'shopOperateLogCleanJob', 'shopLoginLogCleanJob', 'shopBackupRecordCleanJob',
                          'shopBackupDeleteRecordCleanJob', 'shopRestoreRecordCleanJob');

-- 默认积分规则：初始化消费赠送积分规则，后续订单会保存规则快照，避免规则变更影响历史数据。
INSERT INTO `shop_point_rule` (`name`, `rate`, `rounding_mode`, `status`, `effective_start_time`, `effective_end_time`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT '默认积分规则', 1.0000, 10, 0, NULL, NULL, '默认每 1 元赠送 1 积分，可在会员中心调整',
       'system', NOW(), 'system', NOW(), b'0', t.`id`
  FROM `system_tenant` t
 WHERE t.`deleted` = b'0'
   AND t.`status` = 0
   AND NOT EXISTS (
     SELECT 1
       FROM `shop_point_rule` r
      WHERE r.`tenant_id` = t.`id`
        AND r.`status` = 0
        AND r.`deleted` = b'0'
   );

UPDATE `shop_point_rule`
   SET `name` = '默认积分规则',
       `remark` = '默认每 1 元赠送 1 积分，可在会员中心调整',
       `updater` = 'system',
       `update_time` = NOW()
 WHERE `status` = 0
   AND `deleted` = b'0'
   AND `name` = '??????'
   AND `remark` = '??? 1 ??? 1 ???????????';

-- 兼容修正：仅在匹配到历史乱码快照时修正 Shop 自己的积分规则快照文本。
UPDATE `shop_sale_order`
   SET `point_rule_snapshot` = REPLACE(
       REPLACE(`point_rule_snapshot`, '"name":"??????"', '"name":"默认积分规则"'),
       '"remark":"??? 1 ??? 1 ???????????"',
       '"remark":"默认每 1 元赠送 1 积分，可在会员中心调整"'
   )
 WHERE `point_rule_snapshot` LIKE '%"name":"??????"%';

-- 兼容修正：仅在匹配到历史乱码规则名称时修正 Shop 自己的积分流水规则名称。
UPDATE `shop_member_point_record`
   SET `rule_name` = IF(`rule_name` = '??????', '默认积分规则', `rule_name`),
       `rule_snapshot` = REPLACE(
           REPLACE(`rule_snapshot`, '"name":"??????"', '"name":"默认积分规则"'),
           '"remark":"??? 1 ??? 1 ???????????"',
           '"remark":"默认每 1 元赠送 1 积分，可在会员中心调整"'
       )
 WHERE `rule_name` = '??????'
    OR `rule_snapshot` LIKE '%"name":"??????"%';

-- 兼容修正：仅在匹配到历史乱码规则快照时修正 Shop 自己的积分流水规则快照文本。
UPDATE `shop_member_point_record`
   SET `reason` = CASE `biz_type`
       WHEN 10 THEN '购买商品获得积分'
       WHEN 20 THEN '取消订单退回积分'
       WHEN 30 THEN '手动增加积分（原原因已损坏）'
       WHEN 40 THEN '手动减少积分（原原因已损坏）'
       ELSE `reason`
   END
 WHERE `reason` LIKE '%?%';

-- 兼容修正：补齐 Shop 销售订单取消原因的默认文案。
UPDATE `shop_sale_order`
   SET `cancel_reason` = '取消订单（原原因已损坏）'
 WHERE `cancel_reason` LIKE '%???%';

-- 兼容修正：补齐 Shop 进货还款记录备注的默认文案。
UPDATE `shop_purchase_payment_record`
   SET `remark` = '还款备注已损坏'
 WHERE `remark` LIKE '%?%';

-- Shop 管理菜单：写入 system_menu 中的 Shop 顶级菜单和各业务页面菜单，只维护 Shop 权限入口。
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(800000, 'Shop 管理系统', '', 1, 5, 0, '/shop', 'ep:shop', NULL, NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800001, '仪表盘', 'shop:dashboard:query', 2, 1, 800000, 'dashboard', 'ep:data-line', 'shop/dashboard/index', 'ShopDashboard', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800010, '商品管理', '', 1, 2, 800000, 'product', 'ep:goods', NULL, NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800011, '分类管理', 'shop:category:query', 2, 1, 800010, 'category', 'ep:collection-tag', 'shop/category/index', 'ShopCategory', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800012, '商品信息', 'shop:product:query', 2, 2, 800010, 'info', 'ep:goods-filled', 'shop/product/index', 'ShopProduct', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800013, '购物车', 'shop:sale-order:create', 2, 3, 800010, 'cart', 'ep:shopping-cart', 'shop/cart/index', 'ShopCart', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800014, '出售记录', 'shop:sale-order:query', 2, 4, 800010, 'sale-order', 'ep:tickets', 'shop/sale-order/index', 'ShopSaleOrder', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800015, '库存预警设置', 'shop:setting:query', 2, 5, 800010, 'warning-setting', 'ep:warning', 'shop/settings/index', 'ShopSettings', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800020, '会员中心', '', 1, 3, 800000, 'member', 'ep:user', NULL, NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800021, '会员管理', 'shop:member:query', 2, 1, 800020, 'management', 'ep:user-filled', 'shop/member/index', 'ShopMember', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800022, '积分规则', 'shop:point-rule:query', 2, 2, 800020, 'point-rule', 'ep:coin', 'shop/point-rule/index', 'ShopPointRule', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800023, '积分记录', 'shop:member-point-record:query', 2, 3, 800020, 'point-record', 'ep:notebook', 'shop/point-record/index', 'ShopPointRecord', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800030, '进货管理', '', 1, 4, 800000, 'purchase', 'ep:truck', NULL, NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800031, '进货记录', 'shop:purchase-order:query', 2, 1, 800030, 'order', 'ep:document', 'shop/purchase-order/index', 'ShopPurchaseOrder', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800032, '供应商管理', 'shop:supplier:query', 2, 2, 800030, 'supplier', 'ep:office-building', 'shop/supplier/index', 'ShopSupplier', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800040, '数据安全', '', 1, 5, 800000, 'security', 'ep:lock', NULL, NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800041, '数据备份', 'shop:backup:query', 2, 1, 800040, 'backup', 'ep:folder-checked', 'shop/backup/index', 'ShopBackup', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800042, '数据恢复', 'shop:restore:query', 2, 2, 800040, 'restore', 'ep:refresh-left', 'shop/restore/index', 'ShopRestore', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0')
ON DUPLICATE KEY UPDATE
  `name` = VALUES(`name`),
  `permission` = VALUES(`permission`),
  `type` = VALUES(`type`),
  `sort` = VALUES(`sort`),
  `parent_id` = VALUES(`parent_id`),
  `path` = VALUES(`path`),
  `icon` = VALUES(`icon`),
  `component` = VALUES(`component`),
  `component_name` = VALUES(`component_name`),
  `status` = VALUES(`status`),
  `visible` = VALUES(`visible`),
  `keep_alive` = VALUES(`keep_alive`),
  `always_show` = VALUES(`always_show`),
  `updater` = 'system',
  `update_time` = NOW(),
  `deleted` = b'0';

-- Shop 菜单清理：系统管理能力直接使用底座菜单，Shop 不再维护文档、基础设施、日志、字典、配置和定时任务页面。
UPDATE `system_menu`
   SET `status` = 1,
       `visible` = b'0',
       `deleted` = b'1',
       `updater` = 'system',
       `update_time` = NOW()
 WHERE `id` BETWEEN 800050 AND 800066
    OR `id` BETWEEN 800201 AND 800271
    OR (`parent_id` = 800000 AND `name` IN ('文档', '基础设施') AND `path` IN ('document', 'infra'))
    OR (`parent_id` IN (800050, 800060, 800064) AND (`component` LIKE 'shop/system/%' OR `permission` LIKE 'shop:system-%'))
    OR `component` LIKE 'shop/system/%'
    OR `permission` LIKE 'shop:system-%';

UPDATE `system_role_menu`
   SET `deleted` = b'1',
       `updater` = 'system',
       `update_time` = NOW()
 WHERE `menu_id` BETWEEN 800050 AND 800066
    OR `menu_id` BETWEEN 800201 AND 800271
    OR `menu_id` IN (
        SELECT `id`
          FROM `system_menu`
         WHERE (`parent_id` = 800000 AND `name` IN ('文档', '基础设施') AND `path` IN ('document', 'infra'))
            OR (`parent_id` IN (800050, 800060, 800064) AND (`component` LIKE 'shop/system/%' OR `permission` LIKE 'shop:system-%'))
            OR `component` LIKE 'shop/system/%'
            OR `permission` LIKE 'shop:system-%'
    );

-- Shop 菜单兼容修正：仅更新 Shop 模块已知菜单 ID 的名称、路径、组件和状态。
UPDATE `system_menu`
SET `status` = 1,
    `visible` = b'0',
    `deleted` = b'1',
    `updater` = 'system',
    `update_time` = NOW()
WHERE `id` = 800043
   OR `path` = 'backup-files'
   OR `component` = 'shop/backup-files/index';

-- Shop 按钮权限：写入新增、修改、删除、导出、备份、恢复等按钮权限，供前后端权限码使用。
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(800101, '分类新增', 'shop:category:create', 3, 1, 800011, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800102, '分类修改', 'shop:category:update', 3, 2, 800011, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800103, '分类删除', 'shop:category:delete', 3, 3, 800011, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800111, '商品新增', 'shop:product:create', 3, 1, 800012, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800112, '商品修改', 'shop:product:update', 3, 2, 800012, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800113, '商品删除', 'shop:product:delete', 3, 3, 800012, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800121, '出售创建', 'shop:sale-order:create', 3, 1, 800013, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800122, '出售取消', 'shop:sale-order:cancel', 3, 2, 800014, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800131, '会员新增', 'shop:member:create', 3, 1, 800021, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800132, '会员修改', 'shop:member:update', 3, 2, 800021, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800133, '会员删除', 'shop:member:delete', 3, 3, 800021, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800141, '积分规则新增', 'shop:point-rule:create', 3, 1, 800022, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800142, '积分规则修改', 'shop:point-rule:update', 3, 2, 800022, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800143, '积分规则删除', 'shop:point-rule:delete', 3, 3, 800022, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800151, '进货新增', 'shop:purchase-order:create', 3, 1, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800152, '进货取消', 'shop:purchase-order:cancel', 3, 2, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800153, '进货还款', 'shop:purchase-payment:create', 3, 3, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800154, '还款查询', 'shop:purchase-payment:query', 3, 4, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800155, '还款修改', 'shop:purchase-payment:update', 3, 5, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800156, '还款删除', 'shop:purchase-payment:delete', 3, 6, 800031, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800161, '供应商新增', 'shop:supplier:create', 3, 1, 800032, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800162, '供应商修改', 'shop:supplier:update', 3, 2, 800032, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800163, '供应商删除', 'shop:supplier:delete', 3, 3, 800032, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800171, '备份创建', 'shop:backup:create', 3, 1, 800041, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800172, '备份删除', 'shop:backup:delete', 3, 2, 800041, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800173, '完整系统备份', 'shop:backup:create-system', 3, 3, 800041, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800181, '恢复创建', 'shop:restore:create', 3, 1, 800042, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800182, '完整系统恢复', 'shop:restore:create-system', 3, 2, 800042, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'),
(800191, '库存预警修改', 'shop:setting:update', 3, 1, 800015, '', '', '', NULL, 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0')
ON DUPLICATE KEY UPDATE
  `name` = VALUES(`name`),
  `permission` = VALUES(`permission`),
  `type` = VALUES(`type`),
  `sort` = VALUES(`sort`),
  `parent_id` = VALUES(`parent_id`),
  `updater` = 'system',
  `update_time` = NOW(),
  `deleted` = b'0';

-- Shop 菜单角色授权：拥有 Shop 入口的角色同步获得 Shop 新增菜单和按钮，避免新初始化或本地重放后不可见。
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT r.`id`, m.`id`, 'system', NOW(), 'system', NOW(), b'0', r.`tenant_id`
  FROM `system_role` r
  JOIN `system_menu` m
    ON (m.`id` BETWEEN 800000 AND 800042 OR m.`id` BETWEEN 800101 AND 800191)
 WHERE r.`deleted` = b'0'
   AND r.`status` = 0
   AND m.`id` NOT IN (800173, 800182)
   AND (
        r.`code` IN ('super_admin', 'tenant_admin')
        OR EXISTS (
             SELECT 1
               FROM `system_role_menu` shop_root
              WHERE shop_root.`role_id` = r.`id`
                AND shop_root.`menu_id` = 800000
                AND shop_root.`deleted` = b'0'
        )
   )
   AND NOT EXISTS (
        SELECT 1
          FROM `system_role_menu` existing
         WHERE existing.`role_id` = r.`id`
           AND existing.`menu_id` = m.`id`
           AND existing.`deleted` = b'0'
   );
