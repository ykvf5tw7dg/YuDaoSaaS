"""执行 sql/mysql/bpm_biz.sql，补齐 BPM 业务扩展表。"""
import os
import pathlib

import mysql.connector

ROOT = pathlib.Path(__file__).resolve().parents[1]
SQL_FILE = ROOT / "sql/mysql/bpm_biz.sql"


def main() -> None:
    sql = SQL_FILE.read_text(encoding="utf-8")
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
        print(f"OK: {SQL_FILE.relative_to(ROOT)}")
    finally:
        conn.close()


if __name__ == "__main__":
    main()
