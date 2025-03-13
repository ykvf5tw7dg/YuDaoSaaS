DROP TABLE IF EXISTS `haoka_sms_task`;
CREATE TABLE `haoka_sms_task`
(
    `id`                         bigint(20) NOT NULL PRIMARY KEY COMMENT 'ID',
    `name`                       varchar(512) NOT NULL COMMENT '任务名称',
    `order_status`               bigint(20) COMMENT '订单状态',
    `order_source_list`          longtext COMMENT '订单来源',
    `order_on_sale_product_list` longtext COMMENT '商品名称',
    `call_status`                int(11) COMMENT '是否外呼',
    `send_time`                  int(11) NOT NULL COMMENT '发送时间段',
    `sms_channel_id`             bigint(20) NOT NULL COMMENT '短信渠道',
    `sms_type`                   int(11) NOT NULL COMMENT '短信类型',
    `sms_template_id`            int(20) NOT NULL COMMENT '短信内容',
    `test_phone`                 varchar(2048) COMMENT '测试手机',
    `dept_id`                    bigint(20) COMMENT '部门ID',
    `creator`                    varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    `create_time`                datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`                    varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    `update_time`                datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`                    bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`                  bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号'
) COMMENT = '短信任务';

ALTER TABLE `system_sms_log`
    ADD COLUMN `task_name` varchar(1024) NULL COMMENT '任务名称' AFTER `deleted`,
ADD COLUMN `order_id` bigint(20) NULL COMMENT '订单ID' AFTER `task_name`;
