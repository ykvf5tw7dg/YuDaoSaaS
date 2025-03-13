CREATE TABLE `haoka_clock_record` (
                                      `id` bigint(20) NOT NULL COMMENT 'ID',
                                      `clock_type` int(11) DEFAULT NULL COMMENT '打卡类型',
                                      `clock_user_id` varchar(100) NOT NULL COMMENT '用户ID',
                                      `clock_shop_id` varchar(11) DEFAULT NULL COMMENT '店铺ID',
                                      `clock_room_id` varchar(100) NOT NULL COMMENT '直播间ID',
                                      `clock_time` datetime NOT NULL COMMENT '打卡时间',
                                      `clock_shop_name` varchar(255) DEFAULT NULL COMMENT '店铺名称',
                                      `clock_user_name` varchar(255) DEFAULT NULL COMMENT '姓名',
                                      `dept_id` bigint(20) DEFAULT NULL COMMENT '部门ID',
                                      `creator` varchar(64) NOT NULL DEFAULT '' COMMENT '创建者',
                                      `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                      `updater` varchar(64) NOT NULL DEFAULT '' COMMENT '更新者',
                                      `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                      `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
                                      `tenant_id` bigint(20) NOT NULL DEFAULT '0' COMMENT '租户编号',
                                      PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='打卡记录表';
-- 订单新增参数
ALTER TABLE `haoka_orders`
    ADD COLUMN `order_amount` decimal(10, 2) NULL COMMENT '订单金额' AFTER `sales_attribution_name`,
    ADD COLUMN `pay_amount` decimal(10, 2) NULL COMMENT '支付金额' AFTER `order_amount`;