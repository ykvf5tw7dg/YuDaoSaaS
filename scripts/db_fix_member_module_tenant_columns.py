import mysql.connector


TARGET_TABLES = [
    "member_user",
    "member_address",
    "member_tag",
    "member_level",
    "member_group",
    "member_config",
    "member_point_record",
    "member_experience_record",
    "member_level_record",
    "member_sign_in_config",
    "member_sign_in_record",
]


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

    for table in TARGET_TABLES:
        cursor.execute(
            f"""
            SELECT COUNT(*)
            FROM information_schema.columns
            WHERE table_schema = DATABASE()
              AND table_name = '{table}'
              AND column_name = 'tenant_id'
            """
        )
        exists = cursor.fetchone()[0] > 0
        if exists:
            print(f"{table}: tenant_id 已存在")
            continue

        cursor.execute(
            f"""
            ALTER TABLE {table}
            ADD COLUMN tenant_id bigint NOT NULL DEFAULT 1 COMMENT '租户编号'
            """
        )
        print(f"{table}: 已新增 tenant_id")

    print("修复完成")
    cursor.close()
    conn.close()


if __name__ == "__main__":
    main()
