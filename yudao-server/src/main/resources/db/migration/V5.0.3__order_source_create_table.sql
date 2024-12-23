/*
 Navicat Premium Data Transfer

 Source Server         : 120.46.194.67 root
 Source Server Type    : MySQL
 Source Server Version : 50744 (5.7.44)
 Source Host           : 120.46.194.67:3306
 Source Schema         : haoka_dev

 Target Server Type    : MySQL
 Target Server Version : 50744 (5.7.44)
 File Encoding         : 65001

 Date: 23/12/2024 17:45:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for haoka_order_source
-- ----------------------------
DROP TABLE IF EXISTS `haoka_order_source`;
CREATE TABLE `haoka_order_source`  (
                                       `id` bigint(20) NOT NULL COMMENT '来源id',
                                       `source_remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源备注',
                                       `channel` bigint(20) NULL DEFAULT NULL COMMENT '渠道ID，唯一标识某个渠道',
                                       `cost_updated_at` datetime NULL DEFAULT NULL COMMENT '成本更新时间',
                                       `shop_id` bigint(20) NULL DEFAULT NULL COMMENT '店铺ID',
                                       `seller_id` bigint(20) NULL DEFAULT NULL COMMENT '卖家ID',
                                       `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
                                       `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                       `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
                                       `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                       `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
                                       `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号',
                                       PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单来源配置' ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
