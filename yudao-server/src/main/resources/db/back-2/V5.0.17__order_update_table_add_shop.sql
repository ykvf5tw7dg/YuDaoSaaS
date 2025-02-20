-- 订单新增参数
delete from haoka_orders;
ALTER TABLE haoka_orders
    ADD COLUMN shop_id varchar(50) COMMENT '店铺ID' AFTER is_urgent,
    ADD COLUMN shop_name  varchar(50) COMMENT '店铺名称' AFTER shop_id,
    ADD COLUMN room_id varchar(50) COMMENT '直播间ID' AFTER shop_name,
    ADD COLUMN room_name varchar(50) COMMENT '直播间名称' AFTER room_id,
    ADD COLUMN sales_attribution varchar(50) COMMENT '销售归属' AFTER room_name,
    ADD COLUMN sales_attribution_name varchar(50) COMMENT '销售归属名称' AFTER sales_attribution;
