DROP TABLE IF EXISTS `haoka_black_list`;
CREATE TABLE `haoka_black_list`
(
    `id`             bigint(20) NOT NULL PRIMARY KEY COMMENT 'ID',
    `operation`      int(11) COMMENT '运营商',
    `address_phone`  varchar(512) NOT NULL COMMENT '收货地址电话',
    `person_id_card` varchar(512) NOT NULL COMMENT '身份证',
    `dept_id`        bigint(20) COMMENT '部门ID',
    `creator`        varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    `create_time`    datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`        varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    `update_time`    datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`        bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`      bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号'
) COMMENT = '黑名单';
