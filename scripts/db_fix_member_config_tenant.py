import mysql.connector


def main():
    conn = mysql.connector.connect(
        host="127.0.0.1",
        port=13306,
        user="defry",
        password="c678yui^&*YUIx",
        database="ruoyi-vue-pro",
        autocommit=True,
        use_pure=True,
    )
    cursor = conn.cursor()

    cursor.execute(
        """
        SELECT COUNT(*)
        FROM information_schema.columns
        WHERE table_schema = DATABASE()
          AND table_name = 'member_config'
          AND column_name = 'tenant_id'
        """
    )
    exists = cursor.fetchone()[0] > 0

    if not exists:
        cursor.execute(
            """
            ALTER TABLE member_config
            ADD COLUMN tenant_id bigint NOT NULL DEFAULT 1 COMMENT '租户编号'
            AFTER point_trade_give_point
            """
        )
        print("已新增 member_config.tenant_id")
    else:
        print("member_config.tenant_id 已存在")

    cursor.execute("UPDATE member_config SET tenant_id = 1 WHERE tenant_id IS NULL")
    print(f"已修复 tenant_id 为空记录数: {cursor.rowcount}")

    cursor.execute(
        """
        SELECT column_name
        FROM information_schema.columns
        WHERE table_schema = DATABASE()
          AND table_name = 'member_config'
          AND column_name = 'tenant_id'
        """
    )
    print("字段校验:", cursor.fetchall())

    cursor.close()
    conn.close()


if __name__ == "__main__":
    main()
