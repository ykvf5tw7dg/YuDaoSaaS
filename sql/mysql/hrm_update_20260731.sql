-- HRM 2026-07-31 升级脚本
-- 时间字段按业务语义统一最终名称；纯日期、月份语义保留已有业务名称。
-- 以下迁移均可重复执行，并完整保留原列数据。

SET NAMES utf8mb4;

-- HRM 工作台：HR、团队和个人工作台使用独立菜单入口，业务能力对齐悟空并复用芋道菜单授权。
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7070, 'HR 工作台', 'hrm:home:hr-query', 2, 5, 6800, 'home', 'ep:data-analysis', 'hrm/home/hr/index', 'HrmHrHome', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7071, 'HR 工作台查询', 'hrm:home:hr-query', 3, 1, 7070, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7072, '团队工作台', 'hrm:home:team-query', 2, 6, 6800, 'team-home', 'ep:user-filled', 'hrm/home/team/index', 'HrmTeamHome', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7073, '团队工作台查询', 'hrm:home:team-query', 3, 1, 7072, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `permission` = VALUES(`permission`),
                        `type` = VALUES(`type`), `sort` = VALUES(`sort`),
                        `parent_id` = VALUES(`parent_id`), `path` = VALUES(`path`),
                        `icon` = VALUES(`icon`), `component` = VALUES(`component`),
                        `component_name` = VALUES(`component_name`), `status` = VALUES(`status`),
                        `visible` = VALUES(`visible`), `keep_alive` = VALUES(`keep_alive`),
                        `always_show` = VALUES(`always_show`), `deleted` = b'0';

INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT `role_menu`.`role_id`, 7072, 'admin', NOW(), 'admin', NOW(), b'0', `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` = 7073 AND `role_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = 7072
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');

DELETE `workbench_menu`
FROM `system_role_menu` `workbench_menu`
INNER JOIN `system_role_menu` `team_query`
        ON `team_query`.`role_id` = `workbench_menu`.`role_id`
       AND `team_query`.`menu_id` = 7073
       AND `team_query`.`tenant_id` = `workbench_menu`.`tenant_id`
       AND `team_query`.`deleted` = b'0'
LEFT JOIN `system_role_menu` `home_query`
       ON `home_query`.`role_id` = `workbench_menu`.`role_id`
      AND `home_query`.`menu_id` = 7071
      AND `home_query`.`tenant_id` = `workbench_menu`.`tenant_id`
      AND `home_query`.`deleted` = b'0'
WHERE `workbench_menu`.`menu_id` = 7070
  AND `workbench_menu`.`deleted` = b'0'
  AND `home_query`.`role_id` IS NULL;

UPDATE `system_menu`
SET `name` = '个人工作台', `path` = 'home', `component_name` = 'HrmPortalHome'
WHERE `id` = 7100;
UPDATE `system_menu` SET `name` = '个人工作台查询' WHERE `id` = 7101;
UPDATE `system_menu` SET `sort` = 70 WHERE `id` = 7090;

-- 员工建档通知：创建档案后通知员工，并支持管理员催办填写档案。
INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062131, '员工端开通通知', 'hrm_employee_opened', 'HRM',
 '您的 HRM 员工端已开通，可前往员工工作台查看和维护个人档案。', 2,
 '[]', 0, '创建员工档案后通知已绑定后台账号的员工',
 'admin', NOW(), 'admin', NOW(), b'0'),
(1062132, '填写员工档案通知', 'hrm_employee_archive_fill', 'HRM',
 '请及时完善员工【{employeeName}】的个人档案信息。', 2,
 '["employeeName"]', 0, '管理员邀请已绑定后台账号的员工填写档案',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

-- 绩效流程动作历史：每次提交、评分、驳回、申诉和审核均追加快照，不再只展示阶段最终态。
CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_action_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `stage_id` bigint DEFAULT NULL COMMENT '员工绩效考核阶段编号',
  `employee_id` bigint DEFAULT NULL COMMENT '操作员工编号',
  `type` tinyint NOT NULL COMMENT '动作类型',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '动作标题',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '动作内容',
  `file_urls` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件地址列表',
  `status` tinyint DEFAULT NULL COMMENT '动作完成后的阶段状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_action_record_assessment_id` (`assessment_id`, `create_time`) USING BTREE,
  KEY `idx_hrm_performance_assessment_action_record_stage_id` (`stage_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核动作记录表';

DROP PROCEDURE IF EXISTS `hrm_20260731_rename_column_if_exists`;
DROP PROCEDURE IF EXISTS `hrm_20260731_add_column_if_absent`;
DROP PROCEDURE IF EXISTS `hrm_20260731_add_index_if_absent`;
DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_performance_action_type`;
DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_employee_birthday`;
DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_employee_field_config`;

DELIMITER $$

CREATE PROCEDURE `hrm_20260731_add_column_if_absent`(
    IN p_table_name varchar(64) CHARACTER SET utf8mb4,
    IN p_column_name varchar(64) CHARACTER SET utf8mb4,
    IN p_column_definition varchar(512) CHARACTER SET utf8mb4
)
BEGIN
    DECLARE v_column_count int DEFAULT 0;

    SELECT COUNT(*) INTO v_column_count
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = p_table_name
      AND column_name = p_column_name;

    IF v_column_count = 0 THEN
        SET @hrm_add_column_sql = CONCAT(
            'ALTER TABLE `', REPLACE(p_table_name, '`', '``'),
            '` ADD COLUMN `', REPLACE(p_column_name, '`', '``'), '` ', p_column_definition
        );
        PREPARE hrm_add_column_stmt FROM @hrm_add_column_sql;
        EXECUTE hrm_add_column_stmt;
        DEALLOCATE PREPARE hrm_add_column_stmt;
    END IF;
END$$

CREATE PROCEDURE `hrm_20260731_add_index_if_absent`(
    IN p_table_name varchar(64) CHARACTER SET utf8mb4,
    IN p_index_name varchar(128) CHARACTER SET utf8mb4,
    IN p_index_columns varchar(512) CHARACTER SET utf8mb4
)
BEGIN
    DECLARE v_index_count int DEFAULT 0;

    SELECT COUNT(*) INTO v_index_count
    FROM information_schema.statistics
    WHERE table_schema = DATABASE()
      AND table_name = p_table_name
      AND index_name = p_index_name;

    IF v_index_count = 0 THEN
        SET @hrm_add_index_sql = CONCAT(
            'ALTER TABLE `', REPLACE(p_table_name, '`', '``'),
            '` ADD INDEX `', REPLACE(p_index_name, '`', '``'), '` (', p_index_columns, ')'
        );
        PREPARE hrm_add_index_stmt FROM @hrm_add_index_sql;
        EXECUTE hrm_add_index_stmt;
        DEALLOCATE PREPARE hrm_add_index_stmt;
    END IF;
END$$

CREATE PROCEDURE `hrm_20260731_migrate_performance_action_type`()
action_type_migration: BEGIN
    DECLARE v_data_type varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_unknown_count bigint DEFAULT 0;

    SELECT MAX(data_type) INTO v_data_type
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_performance_assessment_action_record'
      AND column_name = 'type';
    IF v_data_type IS NULL OR v_data_type IN ('tinyint', 'smallint', 'mediumint', 'int', 'bigint') THEN
        LEAVE action_type_migration;
    END IF;

    UPDATE `hrm_performance_assessment_action_record`
    SET `type` = CASE `type`
        WHEN 'FILL_QUOTA' THEN '1'
        WHEN 'CONFIRM_TARGET' THEN '2'
        WHEN 'REJECT_TARGET' THEN '3'
        WHEN 'SCORE' THEN '4'
        WHEN 'REJECT_SCORE' THEN '5'
        WHEN 'CONFIRM_RESULT' THEN '6'
        WHEN 'SUBMIT_APPEAL' THEN '7'
        WHEN 'PASS_RESULT_AUDIT' THEN '8'
        WHEN 'REJECT_RESULT_AUDIT' THEN '9'
        WHEN 'PASS_APPEAL' THEN '10'
        WHEN 'REJECT_APPEAL' THEN '11'
        WHEN 'APPEAL_TIMEOUT_PASS' THEN '12'
        WHEN 'APPEAL_TIMEOUT_REJECT' THEN '13'
        WHEN 'TERMINATE' THEN '14'
        -- 旧版已经产生但不再新增的内部动作保留为兼容编号，历史标题和内容不丢失。
        WHEN 'JOIN_PLAN' THEN '90'
        WHEN 'START_RESULT_AUDIT' THEN '91'
        WHEN 'SKIP_RESULT_AUDIT' THEN '92'
        WHEN 'ARCHIVE' THEN '93'
        WHEN 'HANDLE_RESULT_AUDIT' THEN '94'
        WHEN 'HANDLE_APPEAL' THEN '95'
        WHEN 'APPEAL_TIMEOUT' THEN '96'
        ELSE `type`
    END;

    SELECT COUNT(*) INTO v_unknown_count
    FROM `hrm_performance_assessment_action_record`
    WHERE `type` IS NULL OR `type` NOT REGEXP '^[0-9]+$';
    IF v_unknown_count > 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = '绩效动作类型存在未知字符串，已停止迁移以避免数据丢失';
    END IF;

    ALTER TABLE `hrm_performance_assessment_action_record`
        MODIFY COLUMN `type` tinyint NOT NULL COMMENT '动作类型';
END$$

CREATE PROCEDURE `hrm_20260731_rename_column_if_exists`(
    IN p_table_name varchar(64) CHARACTER SET utf8mb4,
    IN p_old_column_name varchar(64) CHARACTER SET utf8mb4,
    IN p_new_column_name varchar(64) CHARACTER SET utf8mb4,
    IN p_column_definition varchar(512) CHARACTER SET utf8mb4
)
BEGIN
    DECLARE v_old_column_count int DEFAULT 0;
    DECLARE v_new_column_count int DEFAULT 0;
    DECLARE v_conflict_count bigint DEFAULT 0;
    DECLARE v_error_message varchar(128) CHARACTER SET utf8mb4;

    SELECT COUNT(*) INTO v_old_column_count
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = p_table_name
      AND column_name = p_old_column_name;

    SELECT COUNT(*) INTO v_new_column_count
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = p_table_name
      AND column_name = p_new_column_name;

    IF v_old_column_count = 1 AND v_new_column_count = 0 THEN
        SET @hrm_rename_column_sql = CONCAT(
            'ALTER TABLE `', REPLACE(p_table_name, '`', '``'),
            '` CHANGE COLUMN `', REPLACE(p_old_column_name, '`', '``'),
            '` `', REPLACE(p_new_column_name, '`', '``'), '` ', p_column_definition
        );
        PREPARE hrm_rename_column_stmt FROM @hrm_rename_column_sql;
        EXECUTE hrm_rename_column_stmt;
        DEALLOCATE PREPARE hrm_rename_column_stmt;
    ELSEIF v_old_column_count = 1 AND v_new_column_count = 1 THEN
        -- 兼容脚本中断或旧版升级脚本已经生成中间列的场景；冲突时不删除任何来源数据。
        SET @hrm_rename_column_conflict_count = 0;
        SET @hrm_rename_column_sql = CONCAT(
            'SELECT COUNT(*) INTO @hrm_rename_column_conflict_count FROM `',
            REPLACE(p_table_name, '`', '``'), '` WHERE `',
            REPLACE(p_old_column_name, '`', '``'), '` IS NOT NULL AND `',
            REPLACE(p_new_column_name, '`', '``'), '` IS NOT NULL AND `',
            REPLACE(p_old_column_name, '`', '``'), '` <> `',
            REPLACE(p_new_column_name, '`', '``'), '`'
        );
        PREPARE hrm_rename_column_stmt FROM @hrm_rename_column_sql;
        EXECUTE hrm_rename_column_stmt;
        DEALLOCATE PREPARE hrm_rename_column_stmt;
        SET v_conflict_count = @hrm_rename_column_conflict_count;
        IF v_conflict_count > 0 THEN
            SET v_error_message = CONCAT('字段迁移冲突：', p_table_name, '.', p_old_column_name,
                                         ' -> ', p_new_column_name, '，共 ', v_conflict_count, ' 条');
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = v_error_message;
        END IF;

        SET @hrm_rename_column_sql = CONCAT(
            'UPDATE `', REPLACE(p_table_name, '`', '``'), '` SET `',
            REPLACE(p_new_column_name, '`', '``'), '` = COALESCE(`',
            REPLACE(p_new_column_name, '`', '``'), '`, `',
            REPLACE(p_old_column_name, '`', '``'), '`)'
        );
        PREPARE hrm_rename_column_stmt FROM @hrm_rename_column_sql;
        EXECUTE hrm_rename_column_stmt;
        DEALLOCATE PREPARE hrm_rename_column_stmt;

        SET @hrm_rename_column_sql = CONCAT(
            'ALTER TABLE `', REPLACE(p_table_name, '`', '``'), '` DROP COLUMN `',
            REPLACE(p_old_column_name, '`', '``'), '`'
        );
        PREPARE hrm_rename_column_stmt FROM @hrm_rename_column_sql;
        EXECUTE hrm_rename_column_stmt;
        DEALLOCATE PREPARE hrm_rename_column_stmt;
    END IF;
END$$

CREATE PROCEDURE `hrm_20260731_migrate_employee_birthday`()
birthday_migration: BEGIN
    DECLARE v_employee_table_count int DEFAULT 0;
    DECLARE v_date_of_birth_count int DEFAULT 0;
    DECLARE v_date_of_birth_time_count int DEFAULT 0;
    DECLARE v_birthday_count int DEFAULT 0;
    DECLARE v_birthday_type_count int DEFAULT 0;
    DECLARE v_date_of_birth_data_type varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_date_of_birth_time_data_type varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_birthday_data_type varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_primary_source_name varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_secondary_source_name varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_source_expression varchar(255) CHARACTER SET utf8mb4;
    DECLARE v_error_message varchar(128) CHARACTER SET utf8mb4;
    DECLARE v_unresolved_count bigint DEFAULT 0;

    SELECT COUNT(*) INTO v_employee_table_count
    FROM information_schema.tables
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee';
    IF v_employee_table_count = 0 THEN
        LEAVE birthday_migration;
    END IF;

    SELECT COUNT(*), MAX(data_type) INTO v_date_of_birth_count, v_date_of_birth_data_type
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee'
      AND column_name = 'date_of_birth';
    SELECT COUNT(*), MAX(data_type) INTO v_date_of_birth_time_count, v_date_of_birth_time_data_type
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee'
      AND column_name = 'date_of_birth_time';
    SELECT COUNT(*), MAX(data_type) INTO v_birthday_count, v_birthday_data_type
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee'
      AND column_name = 'birthday';
    SELECT COUNT(*) INTO v_birthday_type_count
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee'
      AND column_name = 'birthday_type';

    IF (v_date_of_birth_count = 1
            AND v_date_of_birth_data_type NOT IN ('date', 'datetime', 'timestamp'))
            OR (v_date_of_birth_time_count = 1
            AND v_date_of_birth_time_data_type NOT IN ('date', 'datetime', 'timestamp')) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = '员工出生日期迁移失败：date_of_birth/date_of_birth_time 不是日期时间类型';
    END IF;

    IF v_date_of_birth_count = 1 THEN
        SET v_primary_source_name = 'date_of_birth';
        IF v_date_of_birth_time_count = 1 THEN
            SET v_secondary_source_name = 'date_of_birth_time';
            SET v_source_expression = 'COALESCE(`date_of_birth`, `date_of_birth_time`)';
        ELSE
            SET v_source_expression = '`date_of_birth`';
        END IF;
    ELSEIF v_date_of_birth_time_count = 1 THEN
        SET v_primary_source_name = 'date_of_birth_time';
        SET v_source_expression = '`date_of_birth_time`';
    END IF;

    IF v_primary_source_name IS NOT NULL AND v_birthday_count = 1
            AND v_birthday_data_type NOT IN ('date', 'datetime', 'timestamp') THEN
        SET @hrm_20260731_unresolved_birthday_count = 0;
        SET @hrm_20260731_sql = CONCAT(
            'SELECT COUNT(*) INTO @hrm_20260731_unresolved_birthday_count FROM `hrm_employee` ',
            'WHERE ', v_source_expression, ' IS NULL AND `birthday` IS NOT NULL'
        );
        PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
        EXECUTE hrm_20260731_stmt;
        DEALLOCATE PREPARE hrm_20260731_stmt;
        SET v_unresolved_count = @hrm_20260731_unresolved_birthday_count;
        IF v_unresolved_count > 0 THEN
            SET v_error_message = CONCAT('员工出生日期迁移失败：', v_unresolved_count,
                                         ' 条记录只有旧 birthday(MMdd)，请先补齐 date_of_birth');
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = v_error_message;
        END IF;
    ELSEIF v_primary_source_name IS NULL AND v_birthday_count = 1
            AND v_birthday_data_type NOT IN ('date', 'datetime', 'timestamp') THEN
        SET @hrm_20260731_unresolved_birthday_count = 0;
        SET @hrm_20260731_sql =
            'SELECT COUNT(*) INTO @hrm_20260731_unresolved_birthday_count FROM `hrm_employee` '
            'WHERE `birthday` IS NOT NULL';
        PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
        EXECUTE hrm_20260731_stmt;
        DEALLOCATE PREPARE hrm_20260731_stmt;
        SET v_unresolved_count = @hrm_20260731_unresolved_birthday_count;
        IF v_unresolved_count > 0 THEN
            SET v_error_message = CONCAT('员工出生日期迁移失败：缺少 date_of_birth，旧 birthday(MMdd) 非空记录 ',
                                         v_unresolved_count, ' 条');
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = v_error_message;
        END IF;
    END IF;

    IF v_primary_source_name IS NOT NULL THEN
        IF v_birthday_count = 1 AND v_birthday_data_type IN ('date', 'datetime', 'timestamp') THEN
            SET @hrm_20260731_sql = CONCAT(
                'UPDATE `hrm_employee` SET `birthday` = COALESCE(',
                v_source_expression, ', `birthday`)'
            );
            PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
            EXECUTE hrm_20260731_stmt;
            DEALLOCATE PREPARE hrm_20260731_stmt;

            -- 先删除低优先级来源，避免脚本中断后再次执行时覆盖已迁移的 date_of_birth。
            IF v_secondary_source_name IS NOT NULL THEN
                SET @hrm_20260731_sql = CONCAT(
                    'ALTER TABLE `hrm_employee` DROP COLUMN `', v_secondary_source_name, '`'
                );
                PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
                EXECUTE hrm_20260731_stmt;
                DEALLOCATE PREPARE hrm_20260731_stmt;
            END IF;
            SET @hrm_20260731_sql = CONCAT(
                'ALTER TABLE `hrm_employee` DROP COLUMN `', v_primary_source_name, '`'
            );
            PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
            EXECUTE hrm_20260731_stmt;
            DEALLOCATE PREPARE hrm_20260731_stmt;
        ELSE
            -- 旧 birthday 为 MMdd 字符串且没有独立业务价值；确认没有孤立值后才删除同名列。
            IF v_secondary_source_name IS NOT NULL THEN
                SET @hrm_20260731_sql = CONCAT(
                    'UPDATE `hrm_employee` SET `', v_primary_source_name, '` = COALESCE(`',
                    v_primary_source_name, '`, `', v_secondary_source_name, '`)'
                );
                PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
                EXECUTE hrm_20260731_stmt;
                DEALLOCATE PREPARE hrm_20260731_stmt;
                SET @hrm_20260731_sql = CONCAT(
                    'ALTER TABLE `hrm_employee` DROP COLUMN `', v_secondary_source_name, '`'
                );
                PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
                EXECUTE hrm_20260731_stmt;
                DEALLOCATE PREPARE hrm_20260731_stmt;
            END IF;
            IF v_birthday_count = 1 THEN
                ALTER TABLE `hrm_employee` DROP COLUMN `birthday`;
            END IF;
            SET @hrm_20260731_sql = CONCAT(
                'ALTER TABLE `hrm_employee` CHANGE COLUMN `', v_primary_source_name,
                '` `birthday` datetime DEFAULT NULL COMMENT ''出生日期'''
            );
            PREPARE hrm_20260731_stmt FROM @hrm_20260731_sql;
            EXECUTE hrm_20260731_stmt;
            DEALLOCATE PREPARE hrm_20260731_stmt;
        END IF;
    ELSEIF v_birthday_count = 0 THEN
        ALTER TABLE `hrm_employee`
            ADD COLUMN `birthday` datetime DEFAULT NULL COMMENT '出生日期';
    END IF;

    IF v_birthday_type_count = 1 THEN
        ALTER TABLE `hrm_employee` DROP COLUMN `birthday_type`;
    END IF;
    ALTER TABLE `hrm_employee`
        MODIFY COLUMN `birthday` datetime DEFAULT NULL COMMENT '出生日期';
    -- 出生日期只表达自然日，统一清除历史来源中的时分秒。
    UPDATE `hrm_employee`
    SET `birthday` = DATE(`birthday`)
    WHERE `birthday` IS NOT NULL;
END$$

CREATE PROCEDURE `hrm_20260731_migrate_employee_field_config`()
BEGIN
    DECLARE v_done bit DEFAULT b'0';
    DECLARE v_id bigint;
    DECLARE v_tenant_id bigint;
    DECLARE v_config_type tinyint;
    DECLARE v_deleted bit;
    DECLARE v_value varchar(255) CHARACTER SET utf8mb4;
    DECLARE v_json_type varchar(16) CHARACTER SET utf8mb4;
    DECLARE v_old_name varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_new_name varchar(64) CHARACTER SET utf8mb4;
    DECLARE v_new_value text CHARACTER SET utf8mb4;
    DECLARE v_source_priority tinyint DEFAULT 0;
    DECLARE v_too_long_count int DEFAULT 0;
    DECLARE v_birthday_schema_ready bit DEFAULT b'0';
    DECLARE v_birthday_config_count int DEFAULT 0;
    DECLARE config_cursor CURSOR FOR
        SELECT `id`, `tenant_id`, `type`, `deleted`, `value`
        FROM `hrm_config`
        WHERE `type` IN (2, 3, 4);
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET v_done = b'1';

    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_config_field`;
    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_birthday_config_group`;
    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_time_config_group`;
    CREATE TEMPORARY TABLE `hrm_20260731_config_field` (
        `id` bigint NOT NULL,
        `tenant_id` bigint NOT NULL,
        `config_type` tinyint NOT NULL,
        `deleted` bit(1) NOT NULL,
        `old_name` varchar(64) CHARACTER SET utf8mb4 NOT NULL,
        `target_name` varchar(64) CHARACTER SET utf8mb4 DEFAULT NULL,
        `source_priority` tinyint NOT NULL,
        `new_value` text CHARACTER SET utf8mb4 NULL,
        PRIMARY KEY (`id`)
    );

    OPEN config_cursor;
    config_loop: LOOP
        FETCH config_cursor INTO v_id, v_tenant_id, v_config_type, v_deleted, v_value;
        IF v_done = b'1' THEN
            LEAVE config_loop;
        END IF;

        SET v_json_type = NULL;
        SET v_old_name = NULL;
        SET v_new_name = NULL;
        SET v_new_value = NULL;
        SET v_source_priority = 0;

        IF JSON_VALID(v_value) = 1 THEN
            SET v_json_type = JSON_TYPE(v_value);
            IF v_json_type = 'OBJECT' THEN
                SET v_old_name = JSON_UNQUOTE(JSON_EXTRACT(v_value, '$.name'));
            ELSEIF v_json_type = 'STRING' THEN
                SET v_old_name = JSON_UNQUOTE(v_value);
            END IF;
        ELSE
            -- 兼容历史上直接把字段名保存为普通字符串的记录；只处理完整精确匹配。
            SET v_old_name = v_value;
        END IF;

        SET v_new_name = CASE v_old_name
            WHEN 'dateOfBirth' THEN 'birthday'
            WHEN 'dateOfBirthTime' THEN 'birthday'
            WHEN 'entryDate' THEN 'entryTime'
            WHEN 'entryDateTime' THEN 'entryTime'
            WHEN 'entryTime' THEN 'entryTime'
            WHEN 'regularDate' THEN 'regularTime'
            WHEN 'regularDateTime' THEN 'regularTime'
            WHEN 'regularTime' THEN 'regularTime'
            WHEN 'leaveDate' THEN 'leaveTime'
            WHEN 'leaveDateTime' THEN 'leaveTime'
            WHEN 'leaveTime' THEN 'leaveTime'
            WHEN 'companyAgeStartDate' THEN 'companyAgeStartTime'
            WHEN 'companyAgeStartDateTime' THEN 'companyAgeStartTime'
            WHEN 'companyAgeStartTime' THEN 'companyAgeStartTime'
            ELSE NULL
        END;
        SET v_source_priority = CASE
            WHEN v_old_name IN ('entryTime', 'regularTime', 'leaveTime', 'companyAgeStartTime') THEN 3
            WHEN v_old_name IN (
                'entryDateTime', 'regularDateTime', 'leaveDateTime', 'companyAgeStartDateTime'
            ) THEN 2
            WHEN v_old_name IN ('entryDate', 'regularDate', 'leaveDate', 'companyAgeStartDate') THEN 1
            ELSE 0
        END;

        IF v_new_name IS NOT NULL THEN
            IF v_json_type = 'OBJECT' THEN
                -- JSON_SET 仅更新根对象的 name，其他未知字段和值均会保留。
                SET v_new_value = JSON_SET(v_value, '$.name', v_new_name);
            ELSEIF v_json_type = 'STRING' THEN
                SET v_new_value = JSON_QUOTE(v_new_name);
            ELSE
                SET v_new_value = v_new_name;
            END IF;

            IF CHAR_LENGTH(v_new_value) > 255 THEN
                SET v_new_value = NULL;
                SET v_too_long_count = v_too_long_count + 1;
            END IF;
        END IF;

        IF v_new_name IS NOT NULL OR v_old_name IN ('birthday', 'birthdayType') THEN
            INSERT INTO `hrm_20260731_config_field`
                (`id`, `tenant_id`, `config_type`, `deleted`, `old_name`, `target_name`,
                 `source_priority`, `new_value`)
            VALUES
                (v_id, v_tenant_id, v_config_type, v_deleted, v_old_name, v_new_name,
                 v_source_priority, v_new_value);
        END IF;
    END LOOP;
    CLOSE config_cursor;

    SELECT IF(COUNT(*) = 1, b'1', b'0') INTO v_birthday_schema_ready
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'hrm_employee'
      AND column_name = 'birthday'
      AND data_type IN ('date', 'datetime', 'timestamp')
      AND NOT EXISTS (
        SELECT 1
        FROM information_schema.columns source_column
        WHERE source_column.table_schema = DATABASE()
          AND source_column.table_name = 'hrm_employee'
          AND source_column.column_name IN ('date_of_birth', 'date_of_birth_time', 'birthday_type')
      );
    SELECT COUNT(*) INTO v_birthday_config_count
    FROM `hrm_20260731_config_field`
    WHERE `old_name` IN ('dateOfBirth', 'dateOfBirthTime', 'birthday', 'birthdayType');

    CREATE TEMPORARY TABLE `hrm_20260731_birthday_config_group` (
        `tenant_id` bigint NOT NULL,
        `config_type` tinyint NOT NULL,
        `deleted` bit(1) NOT NULL,
        `keep_source_id` bigint DEFAULT NULL,
        `source_count` int NOT NULL,
        `has_birthday_type` bit(1) NOT NULL,
        PRIMARY KEY (`tenant_id`, `config_type`, `deleted`)
    );
    INSERT INTO `hrm_20260731_birthday_config_group`
        (`tenant_id`, `config_type`, `deleted`, `keep_source_id`, `source_count`, `has_birthday_type`)
    SELECT `tenant_id`, `config_type`, `deleted`,
           COALESCE(
               MIN(CASE WHEN `old_name` = 'dateOfBirth' AND `new_value` IS NOT NULL THEN `id` END),
               MIN(CASE WHEN `old_name` = 'dateOfBirthTime' AND `new_value` IS NOT NULL THEN `id` END)
           ),
           SUM(CASE WHEN `old_name` IN ('dateOfBirth', 'dateOfBirthTime') THEN 1 ELSE 0 END),
           MAX(CASE WHEN `old_name` = 'birthdayType' THEN b'1' ELSE b'0' END)
    FROM `hrm_20260731_config_field`
    WHERE `old_name` IN ('dateOfBirth', 'dateOfBirthTime', 'birthday', 'birthdayType')
    GROUP BY `tenant_id`, `config_type`, `deleted`;

    CREATE TEMPORARY TABLE `hrm_20260731_time_config_group` (
        `tenant_id` bigint NOT NULL,
        `config_type` tinyint NOT NULL,
        `deleted` bit(1) NOT NULL,
        `target_name` varchar(64) CHARACTER SET utf8mb4 NOT NULL,
        `keep_id` bigint NOT NULL,
        PRIMARY KEY (`tenant_id`, `config_type`, `deleted`, `target_name`)
    );
    INSERT INTO `hrm_20260731_time_config_group`
        (`tenant_id`, `config_type`, `deleted`, `target_name`, `keep_id`)
    SELECT `tenant_id`, `config_type`, `deleted`, `target_name`,
           COALESCE(
               MIN(CASE WHEN `source_priority` = 3 THEN `id` END),
               MIN(CASE WHEN `source_priority` = 2 THEN `id` END),
               MIN(CASE WHEN `source_priority` = 1 THEN `id` END)
           )
    FROM `hrm_20260731_config_field`
    WHERE `target_name` IN ('entryTime', 'regularTime', 'leaveTime', 'companyAgeStartTime')
    GROUP BY `tenant_id`, `config_type`, `deleted`, `target_name`;

    START TRANSACTION;
    -- 最终名称配置优先于中间名称和原始名称；同组只保留一条，避免映射后重复覆盖。
    DELETE config
    FROM `hrm_config` config
    INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
    INNER JOIN `hrm_20260731_time_config_group` config_group
            ON config_group.`tenant_id` = field_config.`tenant_id`
           AND config_group.`config_type` = field_config.`config_type`
           AND config_group.`deleted` = field_config.`deleted`
           AND config_group.`target_name` = field_config.`target_name`
    WHERE field_config.`target_name` IN ('entryTime', 'regularTime', 'leaveTime', 'companyAgeStartTime')
      AND field_config.`id` <> config_group.`keep_id`;

    UPDATE `hrm_config` config
    INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
    INNER JOIN `hrm_20260731_time_config_group` config_group ON config_group.`keep_id` = field_config.`id`
    SET config.`value` = field_config.`new_value`
    WHERE field_config.`target_name` IN ('entryTime', 'regularTime', 'leaveTime', 'companyAgeStartTime')
      AND field_config.`new_value` IS NOT NULL;

    IF v_birthday_schema_ready = b'1' THEN
        -- 有 dateOfBirth 时以其配置为准；已有 birthday 是旧 MMdd 提醒字段，先清理再映射。
        DELETE config
        FROM `hrm_config` config
        INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
        INNER JOIN `hrm_20260731_birthday_config_group` config_group
                ON config_group.`tenant_id` = field_config.`tenant_id`
               AND config_group.`config_type` = field_config.`config_type`
               AND config_group.`deleted` = field_config.`deleted`
        WHERE field_config.`old_name` = 'birthday'
          AND (config_group.`keep_source_id` IS NOT NULL
               OR (config_group.`source_count` = 0 AND config_group.`has_birthday_type` = b'1'));

        DELETE config
        FROM `hrm_config` config
        INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
        WHERE field_config.`old_name` = 'birthdayType';

        -- dateOfBirth 优先于中间名称 dateOfBirthTime；同组只保留一条，避免映射后重复。
        DELETE config
        FROM `hrm_config` config
        INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
        INNER JOIN `hrm_20260731_birthday_config_group` config_group
                ON config_group.`tenant_id` = field_config.`tenant_id`
               AND config_group.`config_type` = field_config.`config_type`
               AND config_group.`deleted` = field_config.`deleted`
        WHERE field_config.`old_name` IN ('dateOfBirth', 'dateOfBirthTime')
          AND config_group.`keep_source_id` IS NOT NULL
          AND field_config.`id` <> config_group.`keep_source_id`;

        UPDATE `hrm_config` config
        INNER JOIN `hrm_20260731_config_field` field_config ON field_config.`id` = config.`id`
        INNER JOIN `hrm_20260731_birthday_config_group` config_group
                ON config_group.`keep_source_id` = field_config.`id`
        SET config.`value` = field_config.`new_value`
        WHERE field_config.`old_name` IN ('dateOfBirth', 'dateOfBirthTime')
          AND field_config.`new_value` IS NOT NULL;
    END IF;
    COMMIT;

    IF v_too_long_count > 0 THEN
        SELECT CONCAT('hrm_config.value 长度不足，跳过 ', v_too_long_count,
                      ' 条员工字段配置，请人工处理。') AS `migration_warning`;
    END IF;
    IF v_birthday_schema_ready = b'0' AND v_birthday_config_count > 0 THEN
        SELECT CONCAT('员工 birthday 表结构尚未完成，跳过 ', v_birthday_config_count,
                      ' 条出生字段配置迁移；原配置已保留。') AS `migration_warning`;
    END IF;

    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_birthday_config_group`;
    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_time_config_group`;
    DROP TEMPORARY TABLE IF EXISTS `hrm_20260731_config_field`;
END$$

DELIMITER ;

CALL `hrm_20260731_migrate_employee_birthday`();
CALL `hrm_20260731_add_column_if_absent`('hrm_performance_plan', 'terminate_time',
                                        'datetime DEFAULT NULL COMMENT ''终止时间'' AFTER `operation_type`');
CALL `hrm_20260731_add_column_if_absent`('hrm_employee_change_record', 'applied_time',
                                        'datetime DEFAULT NULL COMMENT ''实际生效时间'' AFTER `effect_time`');
CALL `hrm_20260731_add_index_if_absent`('hrm_employee_change_record',
                                       'idx_hrm_employee_change_applied_effect_time',
                                       '`applied_time`, `effect_time`');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'entry_date_time', 'entry_time',
    'datetime DEFAULT NULL COMMENT ''入职时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'entry_date', 'entry_time',
    'datetime DEFAULT NULL COMMENT ''入职时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'regular_date_time', 'regular_time',
    'datetime DEFAULT NULL COMMENT ''转正时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'regular_date', 'regular_time',
    'datetime DEFAULT NULL COMMENT ''转正时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'leave_date_time', 'leave_time',
    'datetime DEFAULT NULL COMMENT ''离职时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'leave_date', 'leave_time',
    'datetime DEFAULT NULL COMMENT ''离职时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'company_age_start_date_time', 'company_age_start_time',
    'datetime DEFAULT NULL COMMENT ''司龄开始时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_employee', 'company_age_start_date', 'company_age_start_time',
    'datetime DEFAULT NULL COMMENT ''司龄开始时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_month_record', 'start_date_time', 'start_time',
    'datetime DEFAULT NULL COMMENT ''周期开始时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_month_record', 'start_date', 'start_time',
    'datetime DEFAULT NULL COMMENT ''周期开始时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_month_record', 'end_date_time', 'end_time',
    'datetime DEFAULT NULL COMMENT ''周期结束时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_month_record', 'end_date', 'end_time',
    'datetime DEFAULT NULL COMMENT ''周期结束时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_insurance_employee_info', 'social_security_start_month_time',
    'social_security_start_month', 'datetime DEFAULT NULL COMMENT ''参保开始月''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_employee_info', 'effect_date', 'effect_time',
    'datetime DEFAULT NULL COMMENT ''生效时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_salary_change_record', 'effect_date', 'effect_time',
                                            'datetime DEFAULT NULL COMMENT ''生效时间''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_performance_assessment_action_record',
                                            'operator_employee_id', 'employee_id',
                                            'bigint DEFAULT NULL COMMENT ''操作员工编号''');
CALL `hrm_20260731_rename_column_if_exists`('hrm_performance_assessment_action_record',
                                            'action_type', 'type',
                                            'varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT ''动作类型''');
CALL `hrm_20260731_migrate_performance_action_type`();

CALL `hrm_20260731_migrate_employee_field_config`();

DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_employee_field_config`;
DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_employee_birthday`;
DROP PROCEDURE IF EXISTS `hrm_20260731_rename_column_if_exists`;
DROP PROCEDURE IF EXISTS `hrm_20260731_add_column_if_absent`;
DROP PROCEDURE IF EXISTS `hrm_20260731_add_index_if_absent`;
DROP PROCEDURE IF EXISTS `hrm_20260731_migrate_performance_action_type`;

-- 绩效计划终止后保留计划、员工考核和动作历史，并展示独立“已终止”状态。
UPDATE `system_dict_type`
SET `remark` = '1 草稿，2 未开始，3 进行中，4 已归档，5 已终止', `update_time` = NOW()
WHERE `type` = 'hrm_performance_plan_status';

INSERT INTO `system_dict_data`
    (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`,
     `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES
    (1062504, 5, '已终止', '5', 'hrm_performance_plan_status', 0, 'danger', '', '',
     'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `sort` = VALUES(`sort`), `label` = VALUES(`label`),
                        `value` = VALUES(`value`), `dict_type` = VALUES(`dict_type`),
                        `status` = VALUES(`status`), `color_type` = VALUES(`color_type`),
                        `deleted` = b'0', `update_time` = NOW();

-- 生日统一按公历日期保存，不再维护生日历法字典。
DELETE FROM `system_dict_data`
WHERE `dict_type` = 'hrm_employee_birthday_type';
DELETE FROM `system_dict_type`
WHERE `type` = 'hrm_employee_birthday_type';

-- 工资条默认模板改为 tenant_id = 0 的平台级只读模板。
-- 不指定主键，避免与存量租户模板编号冲突；仅在平台默认模板不存在时插入，脚本可重复执行。
INSERT INTO `hrm_salary_slip_template`
    (`name`, `hide_empty`, `default_status`, `options`, `creator`, `create_time`,
     `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT '默认工资条模板', b'0', b'1',
       '[{"name":"基本工资","type":2,"code":10101,"remark":"","hidden":false,"sort":10101,"children":[]},{"name":"岗位工资","type":2,"code":10102,"remark":"","hidden":false,"sort":10102,"children":[]},{"name":"应发工资","type":2,"code":210101,"remark":"","hidden":false,"sort":210101,"children":[]},{"name":"个人所得税","type":2,"code":230101,"remark":"","hidden":false,"sort":230101,"children":[]},{"name":"实发工资","type":2,"code":240101,"remark":"","hidden":false,"sort":240101,"children":[]}]',
       'admin', NOW(), 'admin', NOW(), b'0', 0
WHERE NOT EXISTS (
    SELECT 1
    FROM `hrm_salary_slip_template`
    WHERE `tenant_id` = 0
      AND `default_status` = b'1'
      AND `deleted` = b'0'
);

-- 薪资权限标识按“模块:业务对象:操作”调整；菜单主键不变，已有角色授权无需重建。
UPDATE `system_menu`
SET `permission` = CASE
        WHEN `permission` LIKE 'hrm:salary-month-record:%'
            THEN REPLACE(`permission`, 'hrm:salary-month-record:', 'hrm:salary:month-record:')
        WHEN `permission` LIKE 'hrm:salary-employee-info:%'
            THEN REPLACE(`permission`, 'hrm:salary-employee-info:', 'hrm:salary:employee-info:')
        WHEN `permission` LIKE 'hrm:salary-change-record:%'
            THEN REPLACE(`permission`, 'hrm:salary-change-record:', 'hrm:salary:change-record:')
        WHEN `permission` LIKE 'hrm:salary-slip:%'
            THEN REPLACE(`permission`, 'hrm:salary-slip:', 'hrm:salary:slip:')
        WHEN `permission` LIKE 'hrm:salary-config:%'
            THEN REPLACE(`permission`, 'hrm:salary-config:', 'hrm:salary:config:')
        WHEN `permission` LIKE 'hrm:salary-group:%'
            THEN REPLACE(`permission`, 'hrm:salary-group:', 'hrm:salary:group:')
        WHEN `permission` LIKE 'hrm:salary-option:%'
            THEN REPLACE(`permission`, 'hrm:salary-option:', 'hrm:salary:option:')
        WHEN `permission` LIKE 'hrm:salary-tax-rule:%'
            THEN REPLACE(`permission`, 'hrm:salary-tax-rule:', 'hrm:salary:tax-rule:')
        WHEN `permission` LIKE 'hrm:salary-change-template:%'
            THEN REPLACE(`permission`, 'hrm:salary-change-template:', 'hrm:salary:change-template:')
        ELSE `permission`
    END,
    `update_time` = NOW()
WHERE `permission` LIKE 'hrm:salary-month-record:%'
   OR `permission` LIKE 'hrm:salary-employee-info:%'
   OR `permission` LIKE 'hrm:salary-change-record:%'
   OR `permission` LIKE 'hrm:salary-slip:%'
   OR `permission` LIKE 'hrm:salary-config:%'
   OR `permission` LIKE 'hrm:salary-group:%'
   OR `permission` LIKE 'hrm:salary-option:%'
   OR `permission` LIKE 'hrm:salary-tax-rule:%'
   OR `permission` LIKE 'hrm:salary-change-template:%';

-- 其余 HRM 权限只增加模块层级，不暴露 Java 业务子包。
UPDATE `system_menu`
SET `permission` = CASE
        WHEN `permission` LIKE 'hrm:employee-config:%'
            THEN REPLACE(`permission`, 'hrm:employee-config:', 'hrm:employee:config:')
        WHEN `permission` LIKE 'hrm:employee-personal-note:%'
            THEN REPLACE(`permission`, 'hrm:employee-personal-note:', 'hrm:employee:personal-note:')
        WHEN `permission` LIKE 'hrm:attendance-group:%'
            THEN REPLACE(`permission`, 'hrm:attendance-group:', 'hrm:attendance:group:')
        WHEN `permission` LIKE 'hrm:attendance-holiday:%'
            THEN REPLACE(`permission`, 'hrm:attendance-holiday:', 'hrm:attendance:holiday:')
        WHEN `permission` LIKE 'hrm:attendance-clock:%'
            THEN REPLACE(`permission`, 'hrm:attendance-clock:', 'hrm:attendance:clock:')
        WHEN `permission` LIKE 'hrm:attendance-leave:%'
            THEN REPLACE(`permission`, 'hrm:attendance-leave:', 'hrm:attendance:leave:')
        WHEN `permission` LIKE 'hrm:attendance-statistics:%'
            THEN REPLACE(`permission`, 'hrm:attendance-statistics:', 'hrm:attendance:statistics:')
        WHEN `permission` LIKE 'hrm:recruit-config:%'
            THEN REPLACE(`permission`, 'hrm:recruit-config:', 'hrm:recruit:config:')
        WHEN `permission` LIKE 'hrm:recruit-channel:%'
            THEN REPLACE(`permission`, 'hrm:recruit-channel:', 'hrm:recruit:channel:')
        WHEN `permission` LIKE 'hrm:recruit-post:%'
            THEN REPLACE(`permission`, 'hrm:recruit-post:', 'hrm:recruit:post:')
        WHEN `permission` LIKE 'hrm:recruit-candidate:%'
            THEN REPLACE(`permission`, 'hrm:recruit-candidate:', 'hrm:recruit:candidate:')
        WHEN `permission` LIKE 'hrm:recruit-interview:%'
            THEN REPLACE(`permission`, 'hrm:recruit-interview:', 'hrm:recruit:interview:')
        WHEN `permission` LIKE 'hrm:insurance-scheme:%'
            THEN REPLACE(`permission`, 'hrm:insurance-scheme:', 'hrm:insurance:scheme:')
        WHEN `permission` LIKE 'hrm:insurance-employee-info:%'
            THEN REPLACE(`permission`, 'hrm:insurance-employee-info:', 'hrm:insurance:employee-info:')
        WHEN `permission` LIKE 'hrm:insurance-month-record:%'
            THEN REPLACE(`permission`, 'hrm:insurance-month-record:', 'hrm:insurance:month-record:')
        WHEN `permission` LIKE 'hrm:performance-assessment-template:%'
            THEN REPLACE(`permission`, 'hrm:performance-assessment-template:',
                         'hrm:performance:assessment-template:')
        WHEN `permission` LIKE 'hrm:performance-result-template:%'
            THEN REPLACE(`permission`, 'hrm:performance-result-template:',
                         'hrm:performance:result-template:')
        WHEN `permission` LIKE 'hrm:performance-plan:%'
            THEN REPLACE(`permission`, 'hrm:performance-plan:', 'hrm:performance:plan:')
        WHEN `permission` LIKE 'hrm:performance-archive:%'
            THEN REPLACE(`permission`, 'hrm:performance-archive:', 'hrm:performance:archive:')
        WHEN `permission` = 'hrm:portal:employee-update'
            THEN 'hrm:portal:employee:update'
        WHEN `permission` = 'hrm:portal:attendance-clock'
            THEN 'hrm:portal:attendance:clock'
        WHEN `permission` = 'hrm:portal:attendance-leave'
            THEN 'hrm:portal:attendance:leave'
        WHEN `permission` = 'hrm:portal:performance-action'
            THEN 'hrm:portal:performance:action'
        ELSE `permission`
    END,
    `update_time` = NOW()
WHERE `permission` LIKE 'hrm:employee-config:%'
   OR `permission` LIKE 'hrm:employee-personal-note:%'
   OR `permission` LIKE 'hrm:attendance-group:%'
   OR `permission` LIKE 'hrm:attendance-holiday:%'
   OR `permission` LIKE 'hrm:attendance-clock:%'
   OR `permission` LIKE 'hrm:attendance-leave:%'
   OR `permission` LIKE 'hrm:attendance-statistics:%'
   OR `permission` LIKE 'hrm:recruit-config:%'
   OR `permission` LIKE 'hrm:recruit-channel:%'
   OR `permission` LIKE 'hrm:recruit-post:%'
   OR `permission` LIKE 'hrm:recruit-candidate:%'
   OR `permission` LIKE 'hrm:recruit-interview:%'
   OR `permission` LIKE 'hrm:insurance-scheme:%'
   OR `permission` LIKE 'hrm:insurance-employee-info:%'
   OR `permission` LIKE 'hrm:insurance-month-record:%'
   OR `permission` LIKE 'hrm:performance-assessment-template:%'
   OR `permission` LIKE 'hrm:performance-result-template:%'
   OR `permission` LIKE 'hrm:performance-plan:%'
   OR `permission` LIKE 'hrm:performance-archive:%'
   OR `permission` IN (
       'hrm:portal:employee-update',
       'hrm:portal:attendance-clock',
       'hrm:portal:attendance-leave',
       'hrm:portal:performance-action'
   );

-- 注册 HRM 定时任务；绩效申诉超期任务默认暂停，由管理员确认业务参数后启用。
INSERT INTO `infra_job` (`id`, `name`, `status`, `handler_name`, `handler_param`, `cron_expression`,
                         `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`,
                         `updater`, `update_time`, `deleted`)
VALUES (7110, 'HRM 员工异动生效', 1, 'hrmEmployeeChangeJob', '', '0 */5 * * * ?',
        3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0'),
       (7111, 'HRM 薪资调整生效', 1, 'hrmSalaryChangeJob', '', '0 10 0 * * ?',
        3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0'),
       (7112, 'HRM 绩效申诉超期处理', 2, 'hrmPerformanceAppealTimeoutJob', '', '0 */5 * * * ?',
        3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`),
                        `handler_name` = VALUES(`handler_name`),
                        `handler_param` = VALUES(`handler_param`),
                        `cron_expression` = VALUES(`cron_expression`),
                        `retry_count` = VALUES(`retry_count`),
                        `retry_interval` = VALUES(`retry_interval`),
                        `monitor_timeout` = VALUES(`monitor_timeout`),
                        `deleted` = b'0',
                        `update_time` = NOW();
