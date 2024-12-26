-- 为 haoka_province 表添加字段
ALTER TABLE `haoka_province`
    ADD COLUMN `dept_id` bigint(20) COMMENT '部门ID',
    ADD COLUMN `creator`     varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    ADD COLUMN `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    ADD COLUMN `updater`     varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    ADD COLUMN `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON
UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    ADD COLUMN `deleted` bit (1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    ADD COLUMN `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号';

-- 为 haoka_city 表添加字段
ALTER TABLE `haoka_city`
    ADD COLUMN `dept_id` bigint(20) COMMENT '部门ID',
    ADD COLUMN `creator`     varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    ADD COLUMN `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    ADD COLUMN `updater`     varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    ADD COLUMN `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON
UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    ADD COLUMN `deleted` bit (1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    ADD COLUMN `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号';

-- 为 haoka_area 表添加字段
ALTER TABLE `haoka_area`
    ADD COLUMN `dept_id` bigint(20) COMMENT '部门ID',
    ADD COLUMN `creator`     varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    ADD COLUMN `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    ADD COLUMN `updater`     varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    ADD COLUMN `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON
UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    ADD COLUMN `deleted` bit (1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    ADD COLUMN `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号';

-- 为 haoka_street 表添加字段
ALTER TABLE `haoka_street`
    ADD COLUMN `dept_id` bigint(20) COMMENT '部门ID',
    ADD COLUMN `creator`     varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    ADD COLUMN `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    ADD COLUMN `updater`     varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    ADD COLUMN `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON
UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    ADD COLUMN `deleted` bit (1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    ADD COLUMN `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号';

-- 为 haoka_village 表添加字段
ALTER TABLE `haoka_village`
    ADD COLUMN `dept_id` bigint(20) COMMENT '部门ID',
    ADD COLUMN `creator`     varchar(64)  NOT NULL DEFAULT '' COMMENT '创建者',
    ADD COLUMN `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    ADD COLUMN `updater`     varchar(64)  NOT NULL DEFAULT '' COMMENT '更新者',
    ADD COLUMN `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON
UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    ADD COLUMN `deleted` bit (1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    ADD COLUMN `tenant_id` bigint(20) NOT NULL DEFAULT 0 COMMENT '租户编号';
