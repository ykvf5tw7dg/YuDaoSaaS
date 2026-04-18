"""为已存在的 trade_* 表补充 tenant_id（多租户 SQL 拦截会追加 tenant_id 条件）。"""
import os

import mysql.connector

TABLES = [
    "trade_order",
    "trade_order_item",
    "trade_order_log",
    "trade_cart",
    "trade_config",
    "trade_delivery_express",
    "trade_delivery_express_template",
    "trade_delivery_express_template_charge",
    "trade_delivery_express_template_free",
    "trade_delivery_pick_up_store",
    "trade_after_sale",
    "trade_after_sale_log",
    "trade_brokerage_user",
    "trade_brokerage_record",
    "trade_brokerage_withdraw",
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
    sql_add = (
        "ALTER TABLE `%s` ADD COLUMN `tenant_id` bigint NOT NULL DEFAULT 1 "
        "COMMENT '租户编号' AFTER `deleted`"
    )
    for t in TABLES:
        try:
            cur.execute(sql_add % t)
            print(f"OK: {t} +tenant_id")
        except mysql.connector.Error as e:
            if e.errno == 1060:  # ER_DUP_FIELDNAME
                print(f"skip: {t} (tenant_id already exists)")
            else:
                raise
    cur.close()
    conn.close()


if __name__ == "__main__":
    main()
