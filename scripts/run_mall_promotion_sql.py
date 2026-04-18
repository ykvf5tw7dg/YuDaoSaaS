"""在本地 MySQL 执行 sql/mysql/mall_promotion.sql（营销中心 promotion_* 表）。"""
import os
import pathlib

import mysql.connector

ROOT = pathlib.Path(__file__).resolve().parents[1]
SQL_PATH = ROOT / "sql" / "mysql" / "mall_promotion.sql"


def main() -> None:
    sql = SQL_PATH.read_text(encoding="utf-8")
    conn = mysql.connector.connect(
        host=os.environ.get("MYSQL_HOST", "127.0.0.1"),
        port=int(os.environ.get("MYSQL_PORT", "13306")),
        user=os.environ.get("MYSQL_USER", "defry"),
        password=os.environ.get("MYSQL_PASSWORD", ""),
        database=os.environ.get("MYSQL_DATABASE", "ruoyi-vue-pro"),
        autocommit=True,
        use_pure=True,
    )
    try:
        for _ in conn.cmd_query_iter(sql):
            pass
    finally:
        conn.close()
    print(f"OK: executed {SQL_PATH.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
