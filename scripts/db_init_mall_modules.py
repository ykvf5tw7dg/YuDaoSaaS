import pathlib
import mysql.connector

SQL_FILES = [
    "yudao-module-member/src/test/resources/sql/create_tables.sql",
    "yudao-module-pay/src/test/resources/sql/create_tables.sql",
    "sql/mysql/mall_product.sql",  # MySQL；勿用 product 模块下含语法错误的 create_tables.sql
    "sql/mysql/mall_promotion.sql",  # MySQL；勿用 promotion 模块下 H2 语法的 create_tables.sql
    "sql/mysql/mall_trade.sql",  # MySQL；勿用 trade 模块下 H2 语法的 create_tables.sql
    "sql/mysql/mall_statistics.sql",  # 与 test 下脚本一致，tenant_id 默认 1
]

root = pathlib.Path(__file__).resolve().parents[1]
conn = mysql.connector.connect(
    host="127.0.0.1",
    port=13306,
    user="defry",
    password="c678yui^&*YUIx",
    database="ruoyi-vue-pro",
    autocommit=True,
    use_pure=True,
)

for rel in SQL_FILES:
    sql_path = root / rel
    sql = sql_path.read_text(encoding="utf-8")
    print(f"apply: {rel}")
    try:
        for _ in conn.cmd_query_iter(sql):
            pass
    except Exception as e:
        print(f"warn: {rel}: {e}")

conn.close()
print("done")
