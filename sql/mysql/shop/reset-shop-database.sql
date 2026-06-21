-- Shop 本地测试重置脚本。
-- 作用：删除 Shop 菜单和所有 shop_ 表，让 reset-shop-database.ps1 随后重新执行 V1.0.0 初始化脚本。
-- 禁止在生产环境直接执行；只用于本地开发测试恢复到“无业务数据”的 Shop 初始结构。

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

SET @menu_exists = (
  SELECT COUNT(*)
  FROM information_schema.tables
  WHERE table_schema = DATABASE()
    AND table_name = 'system_menu'
);

SET @delete_shop_menu_sql = IF(@menu_exists = 0,
  'SELECT 1',
  'DELETE FROM `system_menu`
    WHERE `id` BETWEEN 800000 AND 800999
       OR `permission` LIKE ''shop:%''
       OR `component` LIKE ''shop/%''
       OR `path` = ''/shop'''
);
PREPARE stmt FROM @delete_shop_menu_sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET SESSION group_concat_max_len = 1000000;
SET @shop_tables = (
  SELECT GROUP_CONCAT(CONCAT('`', table_name, '`') ORDER BY table_name SEPARATOR ',')
  FROM information_schema.tables
  WHERE table_schema = DATABASE()
    AND table_name LIKE 'shop\_%'
);

SET @drop_shop_tables_sql = IF(@shop_tables IS NULL,
  'SELECT 1',
  CONCAT('DROP TABLE IF EXISTS ', @shop_tables)
);
PREPARE stmt FROM @drop_shop_tables_sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET FOREIGN_KEY_CHECKS = 1;
