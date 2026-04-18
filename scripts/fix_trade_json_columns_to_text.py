"""将 trade_* 中曾为 JSON 的 TypeHandler 列改为 TEXT（与 mall_trade.sql 新定义一致）。"""
import os

import mysql.connector

ALTERS = [
    "ALTER TABLE `trade_order` MODIFY COLUMN `give_coupon_template_counts` text NULL COMMENT '赠送券模版 JSON'",
    "ALTER TABLE `trade_order` MODIFY COLUMN `give_coupon_ids` text NULL COMMENT '赠送券 id JSON'",
    "ALTER TABLE `trade_order_item` MODIFY COLUMN `properties` text NULL COMMENT '订单项属性 JSON'",
    "ALTER TABLE `trade_config` MODIFY COLUMN `after_sale_refund_reasons` text NULL",
    "ALTER TABLE `trade_config` MODIFY COLUMN `after_sale_return_reasons` text NULL",
    "ALTER TABLE `trade_config` MODIFY COLUMN `brokerage_poster_urls` text NULL",
    "ALTER TABLE `trade_config` MODIFY COLUMN `brokerage_withdraw_types` text NULL",
    "ALTER TABLE `trade_delivery_express_template_charge` MODIFY COLUMN `area_ids` text NULL",
    "ALTER TABLE `trade_delivery_express_template_free` MODIFY COLUMN `area_ids` text NULL",
    "ALTER TABLE `trade_delivery_pick_up_store` MODIFY COLUMN `verify_user_ids` text NULL",
    "ALTER TABLE `trade_after_sale` MODIFY COLUMN `apply_pic_urls` text NULL",
    "ALTER TABLE `trade_after_sale` MODIFY COLUMN `properties` text NULL",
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
    for sql in ALTERS:
        try:
            cur.execute(sql)
            print(f"OK: {sql[:72]}...")
        except mysql.connector.Error as e:
            if e.errno in (1146, 1054):
                print(f"skip: {e.msg[:60]}")
            else:
                raise
    cur.close()
    conn.close()


if __name__ == "__main__":
    main()
