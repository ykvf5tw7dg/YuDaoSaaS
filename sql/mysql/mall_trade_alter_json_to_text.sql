-- 已按旧版 mall_trade.sql 建表且列为 JSON 时执行：与 TypeHandler 写入空串等兼容
ALTER TABLE `trade_order` MODIFY COLUMN `give_coupon_template_counts` text NULL COMMENT '赠送券模版 JSON';
ALTER TABLE `trade_order` MODIFY COLUMN `give_coupon_ids` text NULL COMMENT '赠送券 id JSON';
ALTER TABLE `trade_order_item` MODIFY COLUMN `properties` text NULL COMMENT '订单项属性 JSON';
ALTER TABLE `trade_config` MODIFY COLUMN `after_sale_refund_reasons` text NULL;
ALTER TABLE `trade_config` MODIFY COLUMN `after_sale_return_reasons` text NULL;
ALTER TABLE `trade_config` MODIFY COLUMN `brokerage_poster_urls` text NULL;
ALTER TABLE `trade_config` MODIFY COLUMN `brokerage_withdraw_types` text NULL;
ALTER TABLE `trade_delivery_express_template_charge` MODIFY COLUMN `area_ids` text NULL;
ALTER TABLE `trade_delivery_express_template_free` MODIFY COLUMN `area_ids` text NULL;
ALTER TABLE `trade_delivery_pick_up_store` MODIFY COLUMN `verify_user_ids` text NULL;
ALTER TABLE `trade_after_sale` MODIFY COLUMN `apply_pic_urls` text NULL;
ALTER TABLE `trade_after_sale` MODIFY COLUMN `properties` text NULL;
