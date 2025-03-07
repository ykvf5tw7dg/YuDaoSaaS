CREATE TABLE `haoka_address_mapper`
(
    `id`              bigint(20) NOT NULL COMMENT 'ID',
    `api_id`      bigint(20) DEFAULT NULL COMMENT '打卡类型',
    `common_address_code`   varchar(100) NOT NULL COMMENT '用户ID',
    `api_address_code`   varchar(11)           DEFAULT NULL COMMENT '店铺ID',
    `dept_id`         bigint(20) DEFAULT NULL COMMENT '部门ID',
    `creator`         varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    `create_time`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`         varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    `update_time`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`         bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `tenant_id`       bigint(20) NOT NULL DEFAULT '0' COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='打卡记录表';
