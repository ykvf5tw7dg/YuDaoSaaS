-- 订单新增参数
ALTER TABLE haoka_orders
    ADD COLUMN order_create_request text NULL COMMENT '订单提交参数' AFTER face,
    ADD COLUMN order_create_response text NULL COMMENT '订单响应参数' AFTER order_create_request,
    ADD COLUMN auto_type int(11) NULL COMMENT '生产方式' AFTER order_create_response,
    ADD COLUMN is_urgent int(11) NULL COMMENT '是否加急' AFTER auto_type;