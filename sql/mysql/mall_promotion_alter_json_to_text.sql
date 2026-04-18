-- 已按旧版 mall_promotion.sql 建表且列为 JSON 时执行：避免 product_scope_values 写入 '' 报错
ALTER TABLE `promotion_coupon_template` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串';
ALTER TABLE `promotion_coupon` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串';
ALTER TABLE `promotion_reward_activity` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串';
ALTER TABLE `promotion_reward_activity` MODIFY COLUMN `rules` mediumtext NULL COMMENT '满减送规则 JSON 字符串';
ALTER TABLE `promotion_seckill_activity` MODIFY COLUMN `config_ids` text NULL COMMENT '秒杀时段 id JSON 字符串';
ALTER TABLE `promotion_seckill_config` MODIFY COLUMN `slider_pic_urls` text NULL COMMENT '轮播图 JSON 字符串';
ALTER TABLE `promotion_seckill_product` MODIFY COLUMN `config_ids` text NULL COMMENT '秒杀时段 id JSON 字符串';
ALTER TABLE `promotion_diy_template` MODIFY COLUMN `preview_pic_urls` text NULL COMMENT '预览图 JSON 字符串';
ALTER TABLE `promotion_diy_page` MODIFY COLUMN `preview_pic_urls` text NULL COMMENT '预览图 JSON 字符串';
