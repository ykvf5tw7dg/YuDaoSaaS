-- 商城营销中心表（MySQL 8+），与 yudao-module-promotion 当前 DO 对齐；含 tenant_id。
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `promotion_article_category` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(64) NOT NULL,
    `pic_url` varchar(512) DEFAULT NULL,
    `status` tinyint NOT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章分类';

CREATE TABLE IF NOT EXISTS `promotion_article` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `category_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL DEFAULT 0,
    `title` varchar(256) NOT NULL,
    `author` varchar(64) DEFAULT NULL,
    `pic_url` varchar(512) NOT NULL,
    `introduction` varchar(512) DEFAULT NULL,
    `browse_count` int NOT NULL DEFAULT 0,
    `sort` int NOT NULL DEFAULT 0,
    `status` tinyint NOT NULL,
    `recommend_hot` bit(1) NOT NULL DEFAULT b'0',
    `recommend_banner` bit(1) NOT NULL DEFAULT b'0',
    `content` mediumtext NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章';

CREATE TABLE IF NOT EXISTS `promotion_banner` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `title` varchar(128) NOT NULL DEFAULT '',
    `url` varchar(512) DEFAULT NULL,
    `pic_url` varchar(512) NOT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `status` tinyint NOT NULL,
    `position` tinyint NOT NULL DEFAULT 1,
    `memo` varchar(255) DEFAULT NULL,
    `browse_count` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Banner';

CREATE TABLE IF NOT EXISTS `promotion_coupon_template` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `description` varchar(512) DEFAULT NULL,
    `status` tinyint NOT NULL,
    `total_count` int NOT NULL DEFAULT 0,
    `take_limit_count` int NOT NULL DEFAULT 0,
    `take_type` tinyint NOT NULL,
    `use_price` int NOT NULL DEFAULT 0,
    `product_scope` tinyint NOT NULL,
    `product_scope_values` text COMMENT '商品范围编号列表 JSON 字符串（勿用 JSON 类型：空串非法）',
    `validity_type` tinyint NOT NULL,
    `valid_start_time` datetime DEFAULT NULL,
    `valid_end_time` datetime DEFAULT NULL,
    `fixed_start_term` int DEFAULT NULL,
    `fixed_end_term` int DEFAULT NULL,
    `discount_type` tinyint NOT NULL,
    `discount_percent` int DEFAULT NULL,
    `discount_price` int DEFAULT NULL,
    `discount_limit_price` int DEFAULT NULL,
    `take_count` int NOT NULL DEFAULT 0,
    `use_count` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='优惠券模板';

CREATE TABLE IF NOT EXISTS `promotion_coupon` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `template_id` bigint NOT NULL,
    `name` varchar(128) NOT NULL,
    `status` tinyint NOT NULL,
    `user_id` bigint NOT NULL,
    `take_type` tinyint NOT NULL,
    `use_price` int NOT NULL DEFAULT 0,
    `valid_start_time` datetime NOT NULL,
    `valid_end_time` datetime NOT NULL,
    `product_scope` tinyint NOT NULL,
    `product_scope_values` text COMMENT '商品范围 JSON 字符串',
    `discount_type` tinyint NOT NULL,
    `discount_percent` int DEFAULT NULL,
    `discount_price` int DEFAULT NULL,
    `discount_limit_price` int DEFAULT NULL,
    `use_order_id` bigint DEFAULT NULL,
    `use_time` datetime DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='优惠券';

CREATE TABLE IF NOT EXISTS `promotion_discount_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `status` tinyint NOT NULL,
    `start_time` datetime NOT NULL,
    `end_time` datetime NOT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='限时折扣活动';

CREATE TABLE IF NOT EXISTS `promotion_discount_product` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `discount_type` tinyint NOT NULL,
    `discount_percent` int DEFAULT NULL,
    `discount_price` int DEFAULT NULL,
    `activity_name` varchar(128) NOT NULL DEFAULT '',
    `activity_status` tinyint NOT NULL,
    `activity_start_time` datetime NOT NULL,
    `activity_end_time` datetime NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='限时折扣商品';

CREATE TABLE IF NOT EXISTS `promotion_reward_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `status` tinyint NOT NULL,
    `start_time` datetime NOT NULL,
    `end_time` datetime NOT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `condition_type` tinyint NOT NULL,
    `product_scope` tinyint NOT NULL,
    `product_scope_values` text COMMENT '商品范围 JSON 字符串',
    `rules` mediumtext COMMENT '满减送规则 JSON 字符串',
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='满减送活动';

CREATE TABLE IF NOT EXISTS `promotion_seckill_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `spu_id` bigint NOT NULL,
    `name` varchar(128) NOT NULL,
    `status` tinyint NOT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `start_time` datetime NOT NULL,
    `end_time` datetime NOT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `config_ids` text COMMENT '秒杀时段 id 列表 JSON 字符串',
    `total_limit_count` int DEFAULT NULL,
    `single_limit_count` int DEFAULT NULL,
    `stock` int DEFAULT NULL,
    `total_stock` int DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='秒杀活动';

CREATE TABLE IF NOT EXISTS `promotion_seckill_config` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(64) NOT NULL,
    `start_time` varchar(32) NOT NULL,
    `end_time` varchar(32) NOT NULL,
    `slider_pic_urls` text COMMENT '轮播图 URL 列表 JSON 字符串',
    `status` tinyint NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='秒杀时段';

CREATE TABLE IF NOT EXISTS `promotion_seckill_product` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `config_ids` text COMMENT '秒杀时段 id 列表 JSON 字符串',
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `seckill_price` int NOT NULL,
    `stock` int NOT NULL DEFAULT 0,
    `activity_status` tinyint NOT NULL,
    `activity_start_time` datetime NOT NULL,
    `activity_end_time` datetime NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='秒杀商品';

CREATE TABLE IF NOT EXISTS `promotion_combination_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `spu_id` bigint DEFAULT NULL,
    `total_limit_count` int NOT NULL DEFAULT 0,
    `single_limit_count` int NOT NULL DEFAULT 0,
    `start_time` datetime NOT NULL,
    `end_time` datetime NOT NULL,
    `user_size` int NOT NULL DEFAULT 2,
    `virtual_group` bit(1) NOT NULL DEFAULT b'0',
    `status` tinyint NOT NULL,
    `limit_duration` int NOT NULL DEFAULT 24,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='拼团活动';

CREATE TABLE IF NOT EXISTS `promotion_combination_product` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `combination_price` int NOT NULL,
    `activity_status` tinyint NOT NULL,
    `activity_start_time` datetime NOT NULL,
    `activity_end_time` datetime NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='拼团商品';

CREATE TABLE IF NOT EXISTS `promotion_combination_record` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `combination_price` int NOT NULL DEFAULT 0,
    `spu_id` bigint NOT NULL,
    `spu_name` varchar(256) NOT NULL DEFAULT '',
    `pic_url` varchar(512) DEFAULT NULL,
    `sku_id` bigint NOT NULL,
    `count` int NOT NULL DEFAULT 1,
    `user_id` bigint NOT NULL,
    `nickname` varchar(64) DEFAULT NULL,
    `avatar` varchar(512) DEFAULT NULL,
    `head_id` bigint NOT NULL DEFAULT 0,
    `status` tinyint NOT NULL,
    `order_id` bigint DEFAULT NULL,
    `user_size` int NOT NULL,
    `user_count` int NOT NULL DEFAULT 0,
    `virtual_group` bit(1) NOT NULL DEFAULT b'0',
    `expire_time` datetime DEFAULT NULL,
    `start_time` datetime DEFAULT NULL,
    `end_time` datetime DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='拼团记录';

CREATE TABLE IF NOT EXISTS `promotion_bargain_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `start_time` datetime NOT NULL,
    `end_time` datetime NOT NULL,
    `status` tinyint NOT NULL,
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `bargain_first_price` int NOT NULL,
    `bargain_min_price` int NOT NULL,
    `stock` int NOT NULL DEFAULT 0,
    `total_stock` int NOT NULL DEFAULT 0,
    `help_max_count` int NOT NULL DEFAULT 0,
    `bargain_count` int NOT NULL DEFAULT 0,
    `total_limit_count` int NOT NULL DEFAULT 0,
    `random_min_price` int NOT NULL DEFAULT 0,
    `random_max_price` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='砍价活动';

CREATE TABLE IF NOT EXISTS `promotion_bargain_record` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `user_id` bigint NOT NULL,
    `activity_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `bargain_first_price` int NOT NULL,
    `bargain_price` int NOT NULL,
    `status` tinyint NOT NULL,
    `end_time` datetime DEFAULT NULL,
    `order_id` bigint DEFAULT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='砍价记录';

CREATE TABLE IF NOT EXISTS `promotion_bargain_help` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `record_id` bigint NOT NULL,
    `user_id` bigint NOT NULL,
    `reduce_price` int NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='砍价助力';

CREATE TABLE IF NOT EXISTS `promotion_point_activity` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `spu_id` bigint NOT NULL,
    `status` tinyint NOT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `sort` int NOT NULL DEFAULT 0,
    `stock` int NOT NULL DEFAULT 0,
    `total_stock` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分商城活动';

CREATE TABLE IF NOT EXISTS `promotion_point_product` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `activity_id` bigint NOT NULL,
    `spu_id` bigint NOT NULL,
    `sku_id` bigint NOT NULL,
    `count` int NOT NULL DEFAULT 1,
    `point` int NOT NULL DEFAULT 0,
    `price` int NOT NULL DEFAULT 0,
    `stock` int NOT NULL DEFAULT 0,
    `activity_status` tinyint NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分商城商品';

CREATE TABLE IF NOT EXISTS `promotion_diy_template` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(128) NOT NULL,
    `used` bit(1) NOT NULL DEFAULT b'0',
    `used_time` datetime DEFAULT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `preview_pic_urls` text COMMENT '预览图 URL 列表 JSON 字符串',
    `property` mediumtext NOT NULL,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装修模板';

CREATE TABLE IF NOT EXISTS `promotion_diy_page` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `template_id` bigint NOT NULL,
    `name` varchar(128) NOT NULL,
    `remark` varchar(512) DEFAULT NULL,
    `preview_pic_urls` text COMMENT '预览图 URL 列表 JSON 字符串',
    `property` mediumtext,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装修页面';

CREATE TABLE IF NOT EXISTS `promotion_kefu_conversation` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `user_id` bigint NOT NULL,
    `last_message_time` datetime DEFAULT NULL,
    `last_message_content` varchar(1024) DEFAULT NULL,
    `last_message_content_type` tinyint DEFAULT NULL,
    `admin_pinned` bit(1) NOT NULL DEFAULT b'0',
    `user_deleted` bit(1) NOT NULL DEFAULT b'0',
    `admin_deleted` bit(1) NOT NULL DEFAULT b'0',
    `admin_unread_message_count` int NOT NULL DEFAULT 0,
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='客服会话';

CREATE TABLE IF NOT EXISTS `promotion_kefu_message` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `conversation_id` bigint NOT NULL,
    `sender_id` bigint NOT NULL,
    `sender_type` tinyint NOT NULL,
    `receiver_id` bigint NOT NULL,
    `receiver_type` tinyint NOT NULL,
    `content_type` tinyint NOT NULL,
    `content` text NOT NULL,
    `read_status` bit(1) NOT NULL DEFAULT b'0',
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='客服消息';
