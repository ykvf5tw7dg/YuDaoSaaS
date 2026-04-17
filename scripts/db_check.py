import mysql.connector

conn = mysql.connector.connect(
    host="127.0.0.1",
    port=13306,
    user="defry",
    password="c678yui^&*YUIx",
    database="ruoyi-vue-pro",
    use_pure=True,
)
cur = conn.cursor()
cur.execute("SELECT DATABASE()")
print("database:", cur.fetchall())
cur.execute("SHOW TABLES LIKE 'member_user'")
print("member_user:", cur.fetchall())
cur.close()
conn.close()
