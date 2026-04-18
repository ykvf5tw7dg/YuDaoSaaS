-- 商城统计模块表（MySQL 8+），与 TradeStatisticsDO / ProductStatisticsDO 对齐；tenant_id 默认 1 与多租户一致。
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `trade_statistics` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
    `time` datetime NOT NULL COMMENT '统计日期',
    `order_create_count` int DEFAULT NULL COMMENT '创建订单数',
    `order_pay_count` int DEFAULT NULL COMMENT '支付订单商品数',
    `order_pay_price` int DEFAULT NULL COMMENT '总支付金额，单位：分',
    `after_sale_count` int DEFAULT NULL COMMENT '退款订单数',
    `after_sale_refund_price` int DEFAULT NULL COMMENT '总退款金额，单位：分',
    `brokerage_settlement_price` int DEFAULT NULL COMMENT '佣金金额（已结算），单位：分',
    `wallet_pay_price` int DEFAULT NULL COMMENT '总支付金额（余额），单位：分',
    `recharge_pay_count` int DEFAULT NULL COMMENT '充值订单数',
    `recharge_pay_price` int DEFAULT NULL COMMENT '充值金额，单位：分',
    `recharge_refund_count` int DEFAULT NULL COMMENT '充值退款订单数',
    `recharge_refund_price` int DEFAULT NULL COMMENT '充值退款金额，单位：分',
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='交易统计';

CREATE TABLE IF NOT EXISTS `product_statistics` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
    `time` date NOT NULL COMMENT '统计日期',
    `spu_id` bigint NOT NULL COMMENT '商品 SPU 编号',
    `browse_count` int DEFAULT NULL COMMENT '浏览量',
    `browse_user_count` int DEFAULT NULL COMMENT '访客量',
    `favorite_count` int DEFAULT NULL COMMENT '收藏数量',
    `cart_count` int DEFAULT NULL COMMENT '加购数量',
    `order_count` int DEFAULT NULL COMMENT '下单件数',
    `order_pay_count` int DEFAULT NULL COMMENT '支付件数',
    `order_pay_price` int DEFAULT NULL COMMENT '支付金额，单位：分',
    `after_sale_count` int DEFAULT NULL COMMENT '退款件数',
    `after_sale_refund_price` int DEFAULT NULL COMMENT '退款金额，单位：分',
    `browse_convert_percent` int DEFAULT NULL COMMENT '访客支付转化率（百分比）',
    `creator` varchar(64) DEFAULT '',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT '',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` bit(1) NOT NULL DEFAULT b'0',
    `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品统计';
