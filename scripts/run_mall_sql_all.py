"""依次执行商城四份 MySQL 脚本：商品、营销、交易、统计（不含 member/pay）。"""
import os
import pathlib

import mysql.connector

ROOT = pathlib.Path(__file__).resolve().parents[1]
FILES = [
    "sql/mysql/mall_product.sql",
    "sql/mysql/mall_promotion.sql",
    "sql/mysql/mall_trade.sql",
    "sql/mysql/mall_statistics.sql",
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
    try:
        for rel in FILES:
            path = ROOT / rel
            sql = path.read_text(encoding="utf-8")
            for _ in conn.cmd_query_iter(sql):
                pass
            print(f"OK: {rel}")
    finally:
        conn.close()


if __name__ == "__main__":
    main()
