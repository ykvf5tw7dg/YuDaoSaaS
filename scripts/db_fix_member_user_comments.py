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
        ALTER TABLE member_user
        MODIFY COLUMN id bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
        MODIFY COLUMN mobile varchar(11) DEFAULT NULL COMMENT '手机',
        MODIFY COLUMN password varchar(100) NOT NULL DEFAULT '' COMMENT '加密后的密码',
        MODIFY COLUMN status tinyint NOT NULL DEFAULT 0 COMMENT '帐号状态',
        MODIFY COLUMN register_ip varchar(32) NOT NULL COMMENT '注册 IP',
        MODIFY COLUMN register_terminal tinyint DEFAULT NULL COMMENT '注册终端',
        MODIFY COLUMN login_ip varchar(50) DEFAULT '' COMMENT '最后登录IP',
        MODIFY COLUMN login_date datetime DEFAULT NULL COMMENT '最后登录时间',
        MODIFY COLUMN nickname varchar(30) NOT NULL DEFAULT '' COMMENT '用户昵称',
        MODIFY COLUMN avatar varchar(512) NOT NULL DEFAULT '' COMMENT '用户头像',
        MODIFY COLUMN name varchar(32) DEFAULT NULL COMMENT '真实名字',
        MODIFY COLUMN sex tinyint DEFAULT 0 COMMENT '性别',
        MODIFY COLUMN birthday datetime DEFAULT NULL COMMENT '出生日期',
        MODIFY COLUMN area_id int DEFAULT NULL COMMENT '所在地',
        MODIFY COLUMN mark varchar(255) DEFAULT NULL COMMENT '用户备注',
        MODIFY COLUMN point int NOT NULL DEFAULT 0 COMMENT '积分',
        MODIFY COLUMN tag_ids varchar(255) DEFAULT NULL COMMENT '会员标签编号列表，以逗号分隔',
        MODIFY COLUMN level_id bigint DEFAULT NULL COMMENT '会员级别编号',
        MODIFY COLUMN experience int NOT NULL DEFAULT 0 COMMENT '会员经验',
        MODIFY COLUMN group_id bigint DEFAULT NULL COMMENT '用户分组编号',
        MODIFY COLUMN creator varchar(64) DEFAULT '' COMMENT '创建者',
        MODIFY COLUMN create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
        MODIFY COLUMN updater varchar(64) DEFAULT '' COMMENT '更新者',
        MODIFY COLUMN update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
        MODIFY COLUMN deleted bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
        MODIFY COLUMN tenant_id bigint NOT NULL DEFAULT 1 COMMENT '租户编号',
        COMMENT = '会员表'
        """
    )

    cursor.execute(
        """
        SELECT table_comment
        FROM information_schema.tables
        WHERE table_schema = DATABASE()
          AND table_name = 'member_user'
        """
    )
    print("table_comment:", cursor.fetchone()[0])

    cursor.execute(
        """
        SELECT COUNT(*)
        FROM information_schema.columns
        WHERE table_schema = DATABASE()
          AND table_name = 'member_user'
          AND (column_comment IS NULL OR column_comment = '')
        """
    )
    print("empty_column_comment_count:", cursor.fetchone()[0])

    cursor.close()
    conn.close()


if __name__ == "__main__":
    main()
