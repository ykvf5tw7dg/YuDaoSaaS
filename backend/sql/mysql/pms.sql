SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for crm_business
-- ----------------------------
DROP TABLE IF EXISTS `pms_project`;
CREATE TABLE `pms_project`
(
    `id`             bigint                                                        NOT NULL AUTO_INCREMENT COMMENT '编号',
    `num`            char(18)                                                      NOT NULL COMMENT '项目编号',
    `name`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL COMMENT '项目名称',
    `type`           char(3)                                                       NOT NULL COMMENT '项目类型',
    `customer_id`    bigint                                                        NOT NULL COMMENT '客户编号',
    `customer`       varchar(64)                                                   NOT NULL COMMENT '客户名称',
    `status`         bit(1)                                                        NULL     DEFAULT b'0' COMMENT '项目状态',
    `est_begin_date` date                                                          NULL     DEFAULT NULL COMMENT '预计开始日期',
    `act_begin_date` date                                                          NULL     DEFAULT NULL COMMENT '实际开始日期',
    `est_end_date`   date                                                          NULL     DEFAULT NULL COMMENT '预计结项日期',
    `act_end_date`   date                                                          NULL     DEFAULT NULL COMMENT '实际结项日期',
    `leader_id`      bigint                                                        NULL     DEFAULT NULL COMMENT '项目负责人',
    `pm_id`          bigint                                                        NULL     DEFAULT NULL COMMENT 'PM的用户编号',
    `bd_id`          bigint                                                        NULL     DEFAULT NULL COMMENT 'BD的用户编号',
    `pd_id`          bigint                                                        NULL     DEFAULT NULL COMMENT 'PD的用户编号',
    `expert_id`      bigint                                                        NULL     DEFAULT NULL COMMENT '项目专家支持',
    `est_amount`     decimal(24, 2)                                                NULL     DEFAULT NULL COMMENT '预计收入',
    `est_fee`        decimal(24, 2)                                                NULL     DEFAULT NULL COMMENT '预计费用',
    `description`    varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL     DEFAULT NULL COMMENT '项目描述',
    `creator`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL DEFAULT '' COMMENT '创建人',
    `updater`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL     DEFAULT '' COMMENT '更新人',
    `create_time`    datetime                                                      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`    datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`        bit(1)                                                        NULL     DEFAULT b'0' COMMENT '逻辑删除',
    `tenant_id`      bigint                                                        NULL     DEFAULT 0 COMMENT '租户ID',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 15
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = 'PMS 项目基本信息表';
