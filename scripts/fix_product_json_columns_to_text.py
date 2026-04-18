"""将 product_* 中 TypeHandler 列从 JSON 改为 TEXT，避免写入空串时报错。"""
import os

import mysql.connector

ALTERS = [
    "ALTER TABLE `product_spu` MODIFY COLUMN `slider_pic_urls` text NULL COMMENT '轮播图 JSON 字符串'",
    "ALTER TABLE `product_spu` MODIFY COLUMN `delivery_types` text NULL COMMENT '配送方式 JSON 字符串'",
    "ALTER TABLE `product_sku` MODIFY COLUMN `properties` text NULL COMMENT 'SKU 属性 JSON 字符串'",
    "ALTER TABLE `product_comment` MODIFY COLUMN `sku_properties` text NULL COMMENT 'SKU 属性 JSON 字符串'",
    "ALTER TABLE `product_comment` MODIFY COLUMN `pic_urls` text NULL COMMENT '评论图片 JSON 字符串'",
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
            print(f"OK: {sql[:65]}...")
        except mysql.connector.Error as e:
            if e.errno == 1146:
                print(f"skip: {sql[:40]}")
            else:
                raise
    cur.close()
    conn.close()


if __name__ == "__main__":
    main()
