import pathlib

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


def get_existing_tables(cursor):
    cursor.execute(
        """
        SELECT table_name
        FROM information_schema.tables
        WHERE table_schema = DATABASE()
        """
    )
    return {row[0] for row in cursor.fetchall()}


def main():
    root = pathlib.Path(__file__).resolve().parents[1]
    sql_path = root / "scripts" / "create_member_module_tables_mysql.sql"
    sql = sql_path.read_text(encoding="utf-8")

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
    before = get_existing_tables(cursor)
    missing_before = [t for t in TARGET_TABLES if t not in before]
    print("缺失表(执行前):", ", ".join(missing_before) if missing_before else "无")

    for _ in conn.cmd_query_iter(sql):
        pass

    after = get_existing_tables(cursor)
    missing_after = [t for t in TARGET_TABLES if t not in after]
    created = [t for t in TARGET_TABLES if t in after and t not in before]

    print("新建表:", ", ".join(created) if created else "无")
    print("缺失表(执行后):", ", ".join(missing_after) if missing_after else "无")

    cursor.close()
    conn.close()


if __name__ == "__main__":
    main()
