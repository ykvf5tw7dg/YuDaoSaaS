ALTER TABLE haoka_orders ADD call_status bigint(20) NULL COMMENT '订单联系状态码';
-- 1未联系 2未接通 3同意 4不同意 5后续跟进 6 有资源再联系

ALTER TABLE haoka_orders ADD font varchar(255) NULL COMMENT '身份证人像面';
ALTER TABLE haoka_orders ADD backend varchar(255) NULL COMMENT '身份证国徽面';
ALTER TABLE haoka_orders ADD face varchar(255) NULL COMMENT '身份证人脸';