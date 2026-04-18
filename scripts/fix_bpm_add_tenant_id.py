"""为 BPM 业务表补充 tenant_id（多租户 TenantLine 会拼接该列）。"""
import os

import mysql.connector

TABLES = [
    "bpm_user_group",
    "bpm_category",
    "bpm_form",
    "bpm_process_definition_info",
    "bpm_process_expression",
    "bpm_process_listener",
    "bpm_process_instance_copy",
    "bpm_oa_leave",
]


def main() -> None:
    conn = mysql.connector.connect(
        host=os.environ.get("MYSQL_HOST", "127.0.0.1"),
        port=int(os.environ.get("MYSQL_PORT", "13306")),
        user=os.environ.get("MYSQL_USER", "defry"),
        password=os.environ.get("MYSQL_PASSWORD", ""),
        database=os.environ.get("MYSQL_DATABASE", "ruoyi-vue-pro"),
        autocommit=True,
        use_pure=True,
    )
    cur = conn.cursor()
    for table in TABLES:
        cur.execute(
            """
            SELECT COUNT(*) FROM information_schema.columns
            WHERE table_schema = DATABASE() AND table_name = %s AND column_name = 'tenant_id'
            """,
            (table,),
        )
        if cur.fetchone()[0] > 0:
            print(f"skip {table}: tenant_id 已存在")
            continue
        try:
            cur.execute(
                f"ALTER TABLE `{table}` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号'"
            )
            print(f"OK: {table}")
        except mysql.connector.Error as e:
            if e.errno == 1146:
                print(f"skip {table}: 表不存在")
            else:
                raise
    cur.close()
    conn.close()


if __name__ == "__main__":
    main()
