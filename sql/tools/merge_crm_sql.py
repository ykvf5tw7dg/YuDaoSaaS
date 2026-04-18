# -*- coding: utf-8 -*-
"""
将 sql/mysql/crm.sql 中「CREATE TABLE」段与 gen_crm_schema_patch.py 生成的 CALL 合并为完整可执行脚本。
在仓库根目录执行: python sql/tools/merge_crm_sql.py
"""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
CRM_SQL = ROOT / "mysql" / "crm.sql"
PATCH_CALLS = ROOT / "mysql" / "crm_schema_patch_calls.sql"

PROC_BLOCK = r"""
-- ==================== 补齐已存在表中缺失的列与索引（与上方定义一致；新表已由 CREATE 建全则此处为 no-op） ====================
DELIMITER $$

DROP PROCEDURE IF EXISTS `crm_add_column_if_missing`$$
CREATE PROCEDURE `crm_add_column_if_missing`(IN p_table VARCHAR(64), IN p_column VARCHAR(64), IN p_coldef TEXT)
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table)
     AND NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table AND COLUMN_NAME = p_column) THEN
    SET @crm_alter_sql = CONCAT('ALTER TABLE `', p_table, '` ADD COLUMN `', p_column, '` ', p_coldef);
    PREPARE crm_ps FROM @crm_alter_sql;
    EXECUTE crm_ps;
    DEALLOCATE PREPARE crm_ps;
  END IF;
END$$

DROP PROCEDURE IF EXISTS `crm_add_index_if_missing`$$
CREATE PROCEDURE `crm_add_index_if_missing`(IN p_table VARCHAR(64), IN p_index VARCHAR(64), IN p_cols_sql TEXT)
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table)
     AND NOT EXISTS (SELECT 1 FROM information_schema.STATISTICS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = p_table AND INDEX_NAME = p_index) THEN
    SET @crm_idx_sql = CONCAT('ALTER TABLE `', p_table, '` ADD INDEX `', p_index, '` ', p_cols_sql);
    PREPARE crm_ps2 FROM @crm_idx_sql;
    EXECUTE crm_ps2;
    DEALLOCATE PREPARE crm_ps2;
  END IF;
END$$

DELIMITER ;
"""

FOOTER = """
DROP PROCEDURE IF EXISTS `crm_add_column_if_missing`;
DROP PROCEDURE IF EXISTS `crm_add_index_if_missing`;

SET FOREIGN_KEY_CHECKS = 1;
"""


def main():
    text = CRM_SQL.read_text(encoding="utf-8")
    marker = "-- ==================== 补齐已存在表中缺失的列与索引"
    if marker in text:
        text = text[: text.index(marker)].rstrip()
    else:
        text = text.rstrip()
        if text.endswith("SET FOREIGN_KEY_CHECKS = 1;"):
            text = text[: -len("SET FOREIGN_KEY_CHECKS = 1;")].rstrip()

    calls = PATCH_CALLS.read_text(encoding="utf-8")
    call_lines = []
    for line in calls.splitlines():
        if "gen_crm_schema_patch.py" in line and line.strip().startswith("--"):
            continue
        call_lines.append(line)
    calls_body = "\n".join(call_lines).strip() + "\n"

    out = (
        text
        + "\n\n"
        + PROC_BLOCK.strip()
        + "\n"
        + calls_body
        + "\n"
        + FOOTER.strip()
        + "\n"
    )
    CRM_SQL.write_text(out, encoding="utf-8")
    print("OK: merged into", CRM_SQL)


if __name__ == "__main__":
    main()
