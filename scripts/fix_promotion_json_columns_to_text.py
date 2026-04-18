"""
将 promotion_* 表中由 TypeHandler 写入、可能为空串的列从 MySQL JSON 改为 TEXT，避免：
Invalid JSON text: "The document is empty."
"""
import os

import mysql.connector

ALTERS = [
    "ALTER TABLE `promotion_coupon_template` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串'",
    "ALTER TABLE `promotion_coupon` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串'",
    "ALTER TABLE `promotion_reward_activity` MODIFY COLUMN `product_scope_values` text NULL COMMENT '商品范围 JSON 字符串'",
    "ALTER TABLE `promotion_reward_activity` MODIFY COLUMN `rules` mediumtext NULL COMMENT '满减送规则 JSON 字符串'",
    "ALTER TABLE `promotion_seckill_activity` MODIFY COLUMN `config_ids` text NULL COMMENT '秒杀时段 id JSON 字符串'",
    "ALTER TABLE `promotion_seckill_config` MODIFY COLUMN `slider_pic_urls` text NULL COMMENT '轮播图 JSON 字符串'",
    "ALTER TABLE `promotion_seckill_product` MODIFY COLUMN `config_ids` text NULL COMMENT '秒杀时段 id JSON 字符串'",
    "ALTER TABLE `promotion_diy_template` MODIFY COLUMN `preview_pic_urls` text NULL COMMENT '预览图 JSON 字符串'",
    "ALTER TABLE `promotion_diy_page` MODIFY COLUMN `preview_pic_urls` text NULL COMMENT '预览图 JSON 字符串'",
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
            print(f"OK: {sql[:70]}...")
        except mysql.connector.Error as e:
            if e.errno == 1146:
                print(f"skip (no table): {sql[:50]}")
            else:
                raise
    cur.close()
    conn.close()


if __name__ == "__main__":
    main()
