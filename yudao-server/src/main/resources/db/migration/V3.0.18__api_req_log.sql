DROP TABLE IF EXISTS `haoka_superior_api_log`;
CREATE TABLE `haoka_superior_api_log`
(
    `id`                    bigint(20) NOT NULL PRIMARY KEY COMMENT 'ID',
    `haoka_superior_api_id` bigint(20) COMMENT '上游接口ID',
    `haoka_order_id`        bigint(20) COMMENT '订单ID',
    `haoka_product_id`      bigint(20) COMMENT '产品ID',

    `time`                  datetime             DEFAULT CURRENT_TIMESTAMP COMMENT '请求时间',

    `api_type`              int(11) NOT NULL COMMENT '接口类型:提单/查单/回调',
    `url`                   text COMMENT 'URl',
    `param`                 text COMMENT '参数',
    `response`              text COMMENT '响应',
    `success`               bit(1) COMMENT '成功',
    `inner_note`            text COMMENT '备注',
    `error_info`            text COMMENT '错误',


    `dept_id`               bigint(20) COMMENT '部门ID',
    `creator`               varchar(64) NOT NULL DEFAULT '' COMMENT '创建者',
    `create_time`           datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`               varchar(64) NOT NULL DEFAULT '' COMMENT '更新者',
    `update_time`           datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`               bit(1)      NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`             bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号'
) COMMENT = '订单接口记录';
