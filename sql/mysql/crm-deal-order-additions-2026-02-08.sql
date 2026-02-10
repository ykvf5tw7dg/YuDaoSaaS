/*
 * CRM deal order additions (standalone)
 * - Adds crm_deal_order table
 * - Adds menu entries for deal-order management and analytics
 * - Grants new menus to role 1 (admin) and role 3 (crm_admin)
 */

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ------------------------------------------------------------
-- 1) Deal order table
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `crm_deal_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单名称',
  `no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单编号',
  `customer_id` bigint NOT NULL COMMENT '客户编号',
  `business_id` bigint DEFAULT NULL COMMENT '商机编号',
  `contact_id` bigint DEFAULT NULL COMMENT '联系人编号',
  `owner_user_id` bigint DEFAULT NULL COMMENT '负责人编号',
  `order_time` datetime NOT NULL COMMENT '成交时间',
  `total_product_price` decimal(24,6) DEFAULT NULL COMMENT '产品总金额',
  `discount_percent` decimal(24,6) DEFAULT NULL COMMENT '整单折扣',
  `total_price` decimal(24,6) DEFAULT NULL COMMENT '成交金额',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `archived` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否归档',
  `archive_time` datetime DEFAULT NULL COMMENT '归档时间',
  `archive_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '归档原因',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='CRM 成交订单表';

-- ------------------------------------------------------------
-- 2) Menus (idempotent inserts)
-- parent 2397: CRM 系统
-- parent 2560: 数据统计
-- ------------------------------------------------------------
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5047, '成交订单管理', '', 2, 55, 2397, 'deal-order', 'ep:document-checked', 'crm/deal-order/index', 'CrmDealOrder', 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 2397)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5048, '成交订单查询', 'crm:deal-order:query', 3, 1, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5048);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5049, '成交订单创建', 'crm:deal-order:create', 3, 2, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5049);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5050, '成交订单更新', 'crm:deal-order:update', 3, 3, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5050);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5051, '成交订单删除', 'crm:deal-order:delete', 3, 4, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5051);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5052, '成交订单导出', 'crm:deal-order:export', 3, 5, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5052);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5053, '成交订单归档', 'crm:deal-order:archive', 3, 6, 5047, '', '', '', NULL, 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5047)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5053);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `updater`, `deleted`)
SELECT 5054, '成交订单分析', 'crm:statistics-deal-order:query', 2, 2, 2560, 'deal-order', 'ep:data-line', 'crm/statistics/deal-order/index', 'CrmStatisticsDealOrder', 0, b'1', b'1', b'1', '1', '1', b'0'
FROM DUAL
WHERE EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 2560)
  AND NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 5054);

-- ------------------------------------------------------------
-- 3) Grant menus to role 1(admin) and role 3(crm_admin)
-- ------------------------------------------------------------
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `updater`, `tenant_id`)
SELECT t.role_id, t.menu_id, '1', '1', 1
FROM (
  SELECT 1 AS role_id, 5047 AS menu_id UNION ALL
  SELECT 1, 5048 UNION ALL
  SELECT 1, 5049 UNION ALL
  SELECT 1, 5050 UNION ALL
  SELECT 1, 5051 UNION ALL
  SELECT 1, 5052 UNION ALL
  SELECT 1, 5053 UNION ALL
  SELECT 1, 5054 UNION ALL
  SELECT 3, 5047 UNION ALL
  SELECT 3, 5048 UNION ALL
  SELECT 3, 5049 UNION ALL
  SELECT 3, 5050 UNION ALL
  SELECT 3, 5051 UNION ALL
  SELECT 3, 5052 UNION ALL
  SELECT 3, 5053 UNION ALL
  SELECT 3, 5054
) t
WHERE EXISTS (SELECT 1 FROM `system_role` r WHERE r.`id` = t.role_id)
  AND EXISTS (SELECT 1 FROM `system_menu` m WHERE m.`id` = t.menu_id AND m.`deleted` = b'0')
  AND NOT EXISTS (
    SELECT 1 FROM `system_role_menu` rm
    WHERE rm.`role_id` = t.role_id
      AND rm.`menu_id` = t.menu_id
      AND rm.`deleted` = b'0'
  );

SET FOREIGN_KEY_CHECKS = 1;
