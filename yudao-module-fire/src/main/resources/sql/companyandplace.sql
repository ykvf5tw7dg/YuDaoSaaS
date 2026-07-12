-- 租户企业表
CREATE TABLE IF NOT EXISTS `fire_company` (
                                              `id`                          bigint       NOT NULL AUTO_INCREMENT COMMENT '企业 ID，主键',
                                              `tenant_id`                   varchar(20)  NOT NULL COMMENT '租户编号',
    `name`                        varchar(100) NOT NULL COMMENT '企业 / 单位名称',
    `addr_code`                   varchar(20)  DEFAULT '' COMMENT '行政区划编码',
    `area_name`                   varchar(50)  DEFAULT '' COMMENT '所属区域名称',
    `latitude`                    varchar(20)  DEFAULT '' COMMENT '企业纬度',
    `longitude`                   varchar(20)  DEFAULT '' COMMENT '企业经度',
    `address`                     varchar(255) DEFAULT '' COMMENT '企业详细地址',
    `intro`                       varchar(500) DEFAULT '' COMMENT '企业简介',
    `expire_time`                 datetime     NULL COMMENT '服务整体到期时间',
    `account_count`               int          DEFAULT -1 COMMENT '账号数量上限，-1 为不限制',
    `device_count`                int          DEFAULT -1 COMMENT '设备数量上限，-1 为不限制',
    `service_onduty`              tinyint      DEFAULT 0 COMMENT '值守服务：0 = 关闭 1 = 开启',
    `service_onduty_expire_time`  datetime     NULL COMMENT '值守服务到期时间',
    `service_onduty_sms_notice`   tinyint      DEFAULT 0 COMMENT '值守短信通知：0 = 关闭 1 = 开启',
    `service_onduty_phone_notice` tinyint      DEFAULT 0 COMMENT '值守电话通知：0 = 关闭 1 = 开启',
    `service_maintenance`         tinyint      DEFAULT 0 COMMENT '维保服务：0 = 关闭 1 = 开启',
    `service_maintenance_expire_time` datetime NULL COMMENT '维保服务到期时间',
    `status`                      char(1)      DEFAULT '1' COMMENT '企业状态：0 = 停用 1 = 正常',
    `fire_rating`                 varchar(10)  DEFAULT '' COMMENT '消防等级',
    `company_property`            varchar(10)  DEFAULT '' COMMENT '企业性质编码',
    `user_id`                     bigint       NULL COMMENT '关联负责人用户 ID',
    `user_name`                   varchar(50)  DEFAULT '' COMMENT '负责人账号',
    `nick_name`                   varchar(50)  DEFAULT '' COMMENT '负责人昵称',
    `phone`                       varchar(20)  DEFAULT '' COMMENT '联系电话',
    `create_time`                 datetime     NULL COMMENT '创建时间',
    `deleted`                     bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `creator`                     varchar(64)  DEFAULT '' COMMENT '创建者',
    `updater`                     varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`                 datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_tenant_id` (`tenant_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业表';





-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
           '企业管理', '', 2, 0, 0,
           '/company', '', 'fire/company/index', 0, 'Company'
       );

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '企业查询', 'fire:company:query', 3, 1, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '企业创建', 'fire:company:create', 3, 2, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '企业更新', 'fire:company:update', 3, 3, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '企业删除', 'fire:company:delete', 3, 4, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '企业导出', 'fire:company:export', 3, 5, @parentId,
           '', '', '', 0
       );






CREATE TABLE fire_companyplace (
                                   id bigint NOT NULL AUTO_INCREMENT COMMENT '场所主键ID',
                                   company_id bigint NOT NULL COMMENT '所属企业ID',
                                   tenant_id varchar(20) NOT NULL COMMENT '租户编号',
                                   name varchar(100) NOT NULL COMMENT '场所名称',
                                   address varchar(255) DEFAULT '' COMMENT '场所详细地址',
                                   latitude varchar(20) DEFAULT '' COMMENT '纬度',
                                   longitude varchar(20) DEFAULT '' COMMENT '经度',
                                   remark varchar(500) DEFAULT '' COMMENT '备注',
                                   status tinyint(1) DEFAULT 1 COMMENT '0停用 1正常',
                                   create_time datetime DEFAULT NULL COMMENT '创建时间',
                                   deleted tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除 0未删 1已删',
                                   creator varchar(64) DEFAULT '' COMMENT '创建人账号',
                                   updater varchar(64) DEFAULT '' COMMENT '更新人账号',
                                   update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                   addr_code varchar(20) DEFAULT '' COMMENT '行政区划编码',
                                   area_name varchar(100) DEFAULT '' COMMENT '区域名称（如：广东省-东莞市-常平镇）',
                                   PRIMARY KEY (id),
                                   KEY idx_company_id (company_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场所表';


-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
           '场所管理', '', 2, 1, 0,
           '/companyplace', '', 'fire/companyplace/index', 0, 'Companyplace'
       );

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '场所查询', 'fire:companyplace:query', 3, 1, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '场所创建', 'fire:companyplace:create', 3, 2, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '场所更新', 'fire:companyplace:update', 3, 3, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '场所删除', 'fire:companyplace:delete', 3, 4, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           '场所导出', 'fire:companyplace:export', 3, 5, @parentId,
           '', '', '', 0
       );





