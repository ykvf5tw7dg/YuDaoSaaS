/*
  ERP 模块表结构：由 sql/tools/gen_erp_mysql_from_do.py 从 DO 逆向生成。
  在已导入 ruoyi-vue-pro.sql 的库上执行；菜单与字典见主脚本。
  使用 CREATE TABLE IF NOT EXISTS；含 tenant_id（与 TenantBaseDO / 多租户插件一致）。
  官方完整脚本见文档：https://doc.iocoder.cn/erp/build/
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- erp_account
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_account` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `sort` int NULL DEFAULT NULL COMMENT 'sort',
  `default_status` bit(1) NULL DEFAULT NULL COMMENT 'defaultStatus',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_account';

-- ----------------------------
-- erp_finance_payment
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_finance_payment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `payment_time` datetime NULL DEFAULT NULL COMMENT 'paymentTime',
  `finance_user_id` bigint NULL DEFAULT NULL COMMENT 'financeUserId',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT 'supplierId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `payment_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'paymentPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_finance_payment';

-- ----------------------------
-- erp_finance_payment_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_finance_payment_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `payment_id` bigint NULL DEFAULT NULL COMMENT 'paymentId',
  `biz_type` int NULL DEFAULT NULL COMMENT 'bizType',
  `biz_id` bigint NULL DEFAULT NULL COMMENT 'bizId',
  `biz_no` varchar(500) NULL DEFAULT NULL COMMENT 'bizNo',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `paid_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'paidPrice',
  `payment_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'paymentPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_finance_payment_item';

-- ----------------------------
-- erp_finance_receipt
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_finance_receipt` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `receipt_time` datetime NULL DEFAULT NULL COMMENT 'receiptTime',
  `finance_user_id` bigint NULL DEFAULT NULL COMMENT 'financeUserId',
  `customer_id` bigint NULL DEFAULT NULL COMMENT 'customerId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `receipt_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'receiptPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_finance_receipt';

-- ----------------------------
-- erp_finance_receipt_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_finance_receipt_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `receipt_id` bigint NULL DEFAULT NULL COMMENT 'receiptId',
  `biz_type` int NULL DEFAULT NULL COMMENT 'bizType',
  `biz_id` bigint NULL DEFAULT NULL COMMENT 'bizId',
  `biz_no` varchar(500) NULL DEFAULT NULL COMMENT 'bizNo',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `receipted_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'receiptedPrice',
  `receipt_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'receiptPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_finance_receipt_item';

-- ----------------------------
-- erp_product_category
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_product_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `parent_id` bigint NULL DEFAULT NULL COMMENT 'parentId',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `code` varchar(500) NULL DEFAULT NULL COMMENT 'code',
  `sort` int NULL DEFAULT NULL COMMENT 'sort',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_product_category';

-- ----------------------------
-- erp_product
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `bar_code` varchar(500) NULL DEFAULT NULL COMMENT 'barCode',
  `category_id` bigint NULL DEFAULT NULL COMMENT 'categoryId',
  `unit_id` bigint NULL DEFAULT NULL COMMENT 'unitId',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `standard` varchar(500) NULL DEFAULT NULL COMMENT 'standard',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `expiry_day` int NULL DEFAULT NULL COMMENT 'expiryDay',
  `weight` decimal(24, 6) NULL DEFAULT NULL COMMENT 'weight',
  `purchase_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'purchasePrice',
  `sale_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'salePrice',
  `min_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'minPrice',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_product';

-- ----------------------------
-- erp_product_unit
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_product_unit` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_product_unit';

-- ----------------------------
-- erp_purchase_in
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_in` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT 'supplierId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `in_time` datetime NULL DEFAULT NULL COMMENT 'inTime',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `order_no` varchar(1024) NULL DEFAULT NULL COMMENT 'orderNo',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `payment_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'paymentPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `other_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'otherPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_in';

-- ----------------------------
-- erp_purchase_in_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_in_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `in_id` bigint NULL DEFAULT NULL COMMENT 'inId',
  `order_item_id` bigint NULL DEFAULT NULL COMMENT 'orderItemId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_in_items';

-- ----------------------------
-- erp_purchase_order
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT 'supplierId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `order_time` datetime NULL DEFAULT NULL COMMENT 'orderTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `deposit_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'depositPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `in_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'inCount',
  `return_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'returnCount',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_order';

-- ----------------------------
-- erp_purchase_order_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_order_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `in_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'inCount',
  `return_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'returnCount',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_order_items';

-- ----------------------------
-- erp_purchase_return
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_return` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT 'supplierId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `return_time` datetime NULL DEFAULT NULL COMMENT 'returnTime',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `order_no` varchar(1024) NULL DEFAULT NULL COMMENT 'orderNo',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `refund_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'refundPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `other_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'otherPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_return';

-- ----------------------------
-- erp_purchase_return_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_purchase_return_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `return_id` bigint NULL DEFAULT NULL COMMENT 'returnId',
  `order_item_id` bigint NULL DEFAULT NULL COMMENT 'orderItemId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_purchase_return_items';

-- ----------------------------
-- erp_supplier
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_supplier` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `contact` varchar(500) NULL DEFAULT NULL COMMENT 'contact',
  `mobile` varchar(500) NULL DEFAULT NULL COMMENT 'mobile',
  `telephone` varchar(500) NULL DEFAULT NULL COMMENT 'telephone',
  `email` varchar(500) NULL DEFAULT NULL COMMENT 'email',
  `fax` varchar(500) NULL DEFAULT NULL COMMENT 'fax',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `sort` int NULL DEFAULT NULL COMMENT 'sort',
  `tax_no` varchar(500) NULL DEFAULT NULL COMMENT 'taxNo',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `bank_name` varchar(500) NULL DEFAULT NULL COMMENT 'bankName',
  `bank_account` varchar(500) NULL DEFAULT NULL COMMENT 'bankAccount',
  `bank_address` varchar(1024) NULL DEFAULT NULL COMMENT 'bankAddress',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_supplier';

-- ----------------------------
-- erp_customer
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_customer` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `contact` varchar(500) NULL DEFAULT NULL COMMENT 'contact',
  `mobile` varchar(500) NULL DEFAULT NULL COMMENT 'mobile',
  `telephone` varchar(500) NULL DEFAULT NULL COMMENT 'telephone',
  `email` varchar(500) NULL DEFAULT NULL COMMENT 'email',
  `fax` varchar(500) NULL DEFAULT NULL COMMENT 'fax',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `sort` int NULL DEFAULT NULL COMMENT 'sort',
  `tax_no` varchar(500) NULL DEFAULT NULL COMMENT 'taxNo',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `bank_name` varchar(500) NULL DEFAULT NULL COMMENT 'bankName',
  `bank_account` varchar(500) NULL DEFAULT NULL COMMENT 'bankAccount',
  `bank_address` varchar(1024) NULL DEFAULT NULL COMMENT 'bankAddress',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_customer';

-- ----------------------------
-- erp_sale_order
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `customer_id` bigint NULL DEFAULT NULL COMMENT 'customerId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `sale_user_id` bigint NULL DEFAULT NULL COMMENT 'saleUserId',
  `order_time` datetime NULL DEFAULT NULL COMMENT 'orderTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `deposit_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'depositPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `out_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'outCount',
  `return_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'returnCount',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_order';

-- ----------------------------
-- erp_sale_order_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_order_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `out_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'outCount',
  `return_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'returnCount',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_order_items';

-- ----------------------------
-- erp_sale_out
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_out` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `customer_id` bigint NULL DEFAULT NULL COMMENT 'customerId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `sale_user_id` bigint NULL DEFAULT NULL COMMENT 'saleUserId',
  `out_time` datetime NULL DEFAULT NULL COMMENT 'outTime',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `order_no` varchar(1024) NULL DEFAULT NULL COMMENT 'orderNo',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `receipt_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'receiptPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `other_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'otherPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_out';

-- ----------------------------
-- erp_sale_out_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_out_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `out_id` bigint NULL DEFAULT NULL COMMENT 'outId',
  `order_item_id` bigint NULL DEFAULT NULL COMMENT 'orderItemId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_out_items';

-- ----------------------------
-- erp_sale_return
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_return` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `customer_id` bigint NULL DEFAULT NULL COMMENT 'customerId',
  `account_id` bigint NULL DEFAULT NULL COMMENT 'accountId',
  `sale_user_id` bigint NULL DEFAULT NULL COMMENT 'saleUserId',
  `return_time` datetime NULL DEFAULT NULL COMMENT 'returnTime',
  `order_id` bigint NULL DEFAULT NULL COMMENT 'orderId',
  `order_no` varchar(1024) NULL DEFAULT NULL COMMENT 'orderNo',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `refund_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'refundPrice',
  `total_product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalProductPrice',
  `total_tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalTaxPrice',
  `discount_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPercent',
  `discount_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'discountPrice',
  `other_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'otherPrice',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_return';

-- ----------------------------
-- erp_sale_return_items
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_sale_return_items` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `return_id` bigint NULL DEFAULT NULL COMMENT 'returnId',
  `order_item_id` bigint NULL DEFAULT NULL COMMENT 'orderItemId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `tax_percent` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPercent',
  `tax_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'taxPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_sale_return_items';

-- ----------------------------
-- erp_stock_check
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_check` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `check_time` datetime NULL DEFAULT NULL COMMENT 'checkTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_check';

-- ----------------------------
-- erp_stock_check_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_check_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `check_id` bigint NULL DEFAULT NULL COMMENT 'checkId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `stock_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'stockCount',
  `actual_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'actualCount',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_check_item';

-- ----------------------------
-- erp_stock
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock';

-- ----------------------------
-- erp_stock_in
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_in` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT 'supplierId',
  `in_time` datetime NULL DEFAULT NULL COMMENT 'inTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_in';

-- ----------------------------
-- erp_stock_in_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_in_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `in_id` bigint NULL DEFAULT NULL COMMENT 'inId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_in_item';

-- ----------------------------
-- erp_stock_move
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_move` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `move_time` datetime NULL DEFAULT NULL COMMENT 'moveTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_move';

-- ----------------------------
-- erp_stock_move_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_move_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `move_id` bigint NULL DEFAULT NULL COMMENT 'moveId',
  `from_warehouse_id` bigint NULL DEFAULT NULL COMMENT 'fromWarehouseId',
  `to_warehouse_id` bigint NULL DEFAULT NULL COMMENT 'toWarehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_move_item';

-- ----------------------------
-- erp_stock_out
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_out` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `no` varchar(500) NULL DEFAULT NULL COMMENT 'no',
  `customer_id` bigint NULL DEFAULT NULL COMMENT 'customerId',
  `out_time` datetime NULL DEFAULT NULL COMMENT 'outTime',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `file_url` varchar(1024) NULL DEFAULT NULL COMMENT 'fileUrl',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_out';

-- ----------------------------
-- erp_stock_out_item
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_out_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `out_id` bigint NULL DEFAULT NULL COMMENT 'outId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `product_unit_id` bigint NULL DEFAULT NULL COMMENT 'productUnitId',
  `product_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'productPrice',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalPrice',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_out_item';

-- ----------------------------
-- erp_stock_record
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_stock_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint NULL DEFAULT NULL COMMENT 'productId',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT 'warehouseId',
  `count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'count',
  `total_count` decimal(24, 6) NULL DEFAULT NULL COMMENT 'totalCount',
  `biz_type` int NULL DEFAULT NULL COMMENT 'bizType',
  `biz_id` bigint NULL DEFAULT NULL COMMENT 'bizId',
  `biz_item_id` bigint NULL DEFAULT NULL COMMENT 'bizItemId',
  `biz_no` varchar(500) NULL DEFAULT NULL COMMENT 'bizNo',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_stock_record';

-- ----------------------------
-- erp_warehouse
-- ----------------------------
CREATE TABLE IF NOT EXISTS `erp_warehouse` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) NULL DEFAULT NULL COMMENT 'name',
  `address` varchar(1024) NULL DEFAULT NULL COMMENT 'address',
  `sort` bigint NULL DEFAULT NULL COMMENT 'sort',
  `remark` varchar(1024) NULL DEFAULT NULL COMMENT 'remark',
  `principal` varchar(500) NULL DEFAULT NULL COMMENT 'principal',
  `warehouse_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'warehousePrice',
  `truckage_price` decimal(24, 6) NULL DEFAULT NULL COMMENT 'truckagePrice',
  `status` int NULL DEFAULT NULL COMMENT 'status',
  `default_status` bit(1) NULL DEFAULT NULL COMMENT 'defaultStatus',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP erp_warehouse';

SET FOREIGN_KEY_CHECKS = 1;
