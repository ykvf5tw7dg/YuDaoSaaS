/*
  为已存在的 pay_* 表补齐 tenant_id（可重复执行）。
  适用：此前执行过不含 tenant_id 的旧版 pay.sql 的库。
  需 mysql 客户端支持 DELIMITER（命令行 mysql 或 Navicat 等）。
*/

SET NAMES utf8mb4;

DROP PROCEDURE IF EXISTS pay_add_tenant_id_if_missing;
DELIMITER $$
CREATE PROCEDURE pay_add_tenant_id_if_missing(IN tbl VARCHAR(64))
BEGIN
  DECLARE col_cnt INT DEFAULT 0;
  SELECT COUNT(*) INTO col_cnt
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = tbl
    AND COLUMN_NAME = 'tenant_id';
  IF col_cnt = 0 THEN
    SET @ddl = CONCAT(
      'ALTER TABLE `', tbl,
      '` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT ''租户编号'' AFTER `deleted`'
    );
    PREPARE stmt FROM @ddl;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
  END IF;
END$$
DELIMITER ;

CALL pay_add_tenant_id_if_missing('pay_app');
CALL pay_add_tenant_id_if_missing('pay_order');
CALL pay_add_tenant_id_if_missing('pay_order_extension');
CALL pay_add_tenant_id_if_missing('pay_refund');
CALL pay_add_tenant_id_if_missing('pay_notify_log');
CALL pay_add_tenant_id_if_missing('pay_transfer');
CALL pay_add_tenant_id_if_missing('pay_wallet');
CALL pay_add_tenant_id_if_missing('pay_wallet_transaction');
CALL pay_add_tenant_id_if_missing('pay_wallet_recharge');
CALL pay_add_tenant_id_if_missing('pay_wallet_recharge_package');
CALL pay_add_tenant_id_if_missing('pay_demo_order');
CALL pay_add_tenant_id_if_missing('pay_demo_withdraw');

DROP PROCEDURE IF EXISTS pay_add_tenant_id_if_missing;

-- 历史数据 tenant_id=0 时，与登录租户 1 不一致会导致查不到
UPDATE pay_channel SET tenant_id = 1 WHERE tenant_id = 0;
UPDATE pay_notify_task SET tenant_id = 1 WHERE tenant_id = 0;
