-- 若已按旧版 mall_trade.sql 建表（无 tenant_id），在 MySQL 执行本文件以补充列（与多租户拦截器一致）。
-- 列已存在时会报错 1060，可忽略对应语句。

ALTER TABLE `trade_order` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_order_item` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_order_log` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_cart` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_config` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_delivery_express` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_delivery_express_template` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_delivery_express_template_charge` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_delivery_express_template_free` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_delivery_pick_up_store` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_after_sale` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_after_sale_log` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_brokerage_user` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_brokerage_record` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
ALTER TABLE `trade_brokerage_withdraw` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号' AFTER `deleted`;
