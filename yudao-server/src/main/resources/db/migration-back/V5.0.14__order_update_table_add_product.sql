-- 订单新增参数
delete from haoka_orders;
ALTER TABLE haoka_orders
    ADD COLUMN on_sale_product_id bigint(20) NOT NULL COMMENT '在售商品ID' AFTER auto_type,
    ADD COLUMN superior_api_id  bigint(20) NOT NULL COMMENT '上游接口ID' AFTER on_sale_product_id,
    ADD COLUMN superior_product_config_id bigint(20) NOT NULL COMMENT '产品-接口配置' AFTER superior_api_id;
