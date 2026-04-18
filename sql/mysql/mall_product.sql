-- 商城商品模块表（MySQL 8+），与 yudao-module-product 当前 DO 对齐；含 tenant_id 以适配多租户。
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `product_category` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `parent_id` bigint NOT NULL DEFAULT 0,
    `name` varchar(255) NOT NULL,
    `pic_url` varchar(512) NOT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `status` tinyint NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类';

CREATE TABLE IF NOT EXISTS `product_brand` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(255) NOT NULL,
    `pic_url` varchar(512) NOT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `description` varchar(1024) DEFAULT NULL,
    `status` tinyint NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品品牌';

CREATE TABLE IF NOT EXISTS `product_property` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(64) NOT NULL DEFAULT '',
    `remark` varchar(255) DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品属性项';

CREATE TABLE IF NOT EXISTS `product_property_value` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `property_id` bigint NOT NULL,
    `name` varchar(128) NOT NULL DEFAULT '',
    `remark` varchar(255) DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品属性值';

CREATE TABLE IF NOT EXISTS `product_spu` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `keyword` varchar(256) NOT NULL DEFAULT '',
    `introduction` varchar(256) NOT NULL DEFAULT '',
    `description` text NOT NULL,
    `category_id` bigint NOT NULL,
    `brand_id` bigint DEFAULT NULL,
    `pic_url` varchar(512) NOT NULL,
    `slider_pic_urls` text COMMENT '轮播图 JSON 字符串',
    `sort` int NOT NULL DEFAULT 0,
    `status` tinyint NOT NULL,
    `spec_type` bit(1) NOT NULL DEFAULT b'0',
    `price` int NOT NULL DEFAULT -1,
    `market_price` int NOT NULL DEFAULT 0,
    `cost_price` int NOT NULL DEFAULT -1,
    `stock` int NOT NULL DEFAULT 0,
    `delivery_types` text COMMENT '配送方式数组 JSON 字符串',
    `delivery_template_id` bigint NOT NULL DEFAULT 0,
    `give_integral` int NOT NULL DEFAULT 0,
    `sub_commission_type` bit(1) NOT NULL DEFAULT b'0',
    `sales_count` int NOT NULL DEFAULT 0,
    `virtual_sales_count` int NOT NULL DEFAULT 0,
    `browse_count` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品 SPU';

CREATE TABLE IF NOT EXISTS `product_sku` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `spu_id` bigint NOT NULL,
    `properties` text COMMENT 'SKU 属性 JSON 字符串',
    `price` int NOT NULL DEFAULT -1,
    `market_price` int DEFAULT NULL,
    `cost_price` int NOT NULL DEFAULT -1,
    `bar_code` varchar(64) DEFAULT NULL,
    `pic_url` varchar(512) NOT NULL,
    `stock` int DEFAULT NULL,
    `weight` double DEFAULT NULL,
    `volume` double DEFAULT NULL,
    `first_brokerage_price` int DEFAULT NULL,
    `second_brokerage_price` int DEFAULT NULL,
    `sales_count` int DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品 SKU';

CREATE TABLE IF NOT EXISTS `product_favorite` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `user_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品收藏';

CREATE TABLE IF NOT EXISTS `product_browse_history` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `spu_id` bigint NOT NULL,
    `user_id` bigint NOT NULL,
    `user_deleted` bit(1) NOT NULL DEFAULT b'0',
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品浏览记录';

CREATE TABLE IF NOT EXISTS `product_comment` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `user_id` bigint DEFAULT NULL,
    `user_nickname` varchar(255) DEFAULT NULL,
    `user_avatar` varchar(1024) DEFAULT NULL,
    `anonymous` bit(1) DEFAULT b'0',
    `order_id` bigint DEFAULT NULL,
    `order_item_id` bigint DEFAULT NULL,
    `spu_id` bigint DEFAULT NULL,
    `spu_name` varchar(255) DEFAULT NULL,
    `sku_id` bigint DEFAULT NULL,
    `sku_pic_url` varchar(512) DEFAULT NULL,
    `sku_properties` text COMMENT 'SKU 属性 JSON 字符串',
    `visible` bit(1) DEFAULT b'1',
    `scores` tinyint DEFAULT NULL,
    `description_scores` tinyint DEFAULT NULL,
    `benefit_scores` tinyint DEFAULT NULL,
    `content` varchar(1024) DEFAULT NULL,
    `pic_urls` text COMMENT '评论图片 JSON 字符串',
    `reply_status` bit(1) DEFAULT b'0',
    `reply_user_id` bigint DEFAULT NULL,
    `reply_content` varchar(1024) DEFAULT NULL,
    `reply_time` datetime DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品评论';
