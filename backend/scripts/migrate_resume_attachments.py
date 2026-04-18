#!/usr/bin/env python3
"""
简历附件迁移工具
将本地历史附件批量迁移到阿里云OSS

使用前请安装依赖：
pip install oss2 pymysql

配置说明：
- 数据库配置：修改 DB_CONFIG
- OSS配置：修改 OSS_CONFIG
- 本地附件路径：修改 LOCAL_ATTACHMENT_PATH
"""

import os
import sys
import time
from pathlib import Path

import oss2
import pymysql
from pymysql.cursors import DictCursor

# ==================== 配置区域 ====================

# 数据库配置
DB_CONFIG = {
    'host': '192.168.31.213',
    'port': 3306,
    'user': 'root',
    'password': '1qaz@WSX',
    'database': 'RUOYI-VUE-PRO',
    'charset': 'utf8mb4'
}

# OSS配置
OSS_CONFIG = {
    'endpoint': 'oss-cn-hangzhou.aliyuncs.com',  # 根据实际region修改
    'bucket_name': 'your-bucket-name',           # 你的bucket名称
    'access_key_id': 'your-access-key-id',       # 阿里云AccessKey ID
    'access_key_secret': 'your-access-key-secret'  # 阿里云AccessKey Secret
}

# 本地附件存储路径
LOCAL_ATTACHMENT_PATH = os.path.expanduser('~') + '/uploads/resumes'

# OSS上传路径前缀
OSS_PATH_PREFIX = 'resumes/'

# ==================== 迁移逻辑 ====================

class ResumeAttachmentMigrator:
    def __init__(self):
        # 初始化OSS客户端
        auth = oss2.Auth(OSS_CONFIG['access_key_id'], OSS_CONFIG['access_key_secret'])
        self.bucket = oss2.Bucket(auth, OSS_CONFIG['endpoint'], OSS_CONFIG['bucket_name'])

        # 连接数据库
        self.db = pymysql.connect(**DB_CONFIG, cursorclass=DictCursor)

        self.stats = {
            'total': 0,
            'local_path': 0,
            'migrated': 0,
            'already_oss': 0,
            'file_not_found': 0,
            'failed': 0
        }

    def close(self):
        if self.db:
            self.db.close()

    def get_resumes_with_attachment(self):
        """查询所有有附件的简历"""
        with self.db.cursor() as cursor:
            sql = """
                SELECT id, name, resume_attachment, applied_position
                FROM recruit_resume
                WHERE resume_attachment IS NOT NULL
                  AND resume_attachment != ''
                  AND deleted = 0
                ORDER BY id
            """
            cursor.execute(sql)
            return cursor.fetchall()

    def is_local_path(self, path):
        """判断是否为本地路径（非OSS URL）"""
        if not path:
            return False
        return not path.startswith('http://') and not path.startswith('https://')

    def get_local_file_path(self, relative_path):
        """获取本地文件完整路径"""
        # 处理可能的路径前缀
        if relative_path.startswith('resumes/'):
            relative_path = relative_path[8:]  # 移除 resumes/ 前缀
        return os.path.join(LOCAL_ATTACHMENT_PATH, relative_path)

    def upload_to_oss(self, local_path, original_relative_path):
        """上传文件到OSS，返回完整URL"""
        # 生成OSS路径
        timestamp = time.strftime('%Y%m%d_%H%M%S')
        ext = os.path.splitext(local_path)[1] or '.pdf'
        oss_path = f"{OSS_PATH_PREFIX}{timestamp}_{int(time.time()*1000)}{ext}"

        # 上传文件
        with open(local_path, 'rb') as f:
            self.bucket.put_object(oss_path, f)

        # 返回完整URL
        return f"https://{OSS_CONFIG['bucket_name']}.{OSS_CONFIG['endpoint']}/{oss_path}"

    def update_attachment_url(self, resume_id, new_url):
        """更新数据库中的附件URL"""
        with self.db.cursor() as cursor:
            sql = """
                UPDATE recruit_resume
                SET resume_attachment = %s, update_time = NOW()
                WHERE id = %s
            """
            cursor.execute(sql, (new_url, resume_id))
        self.db.commit()

    def migrate(self):
        """执行迁移"""
        print("=" * 60)
        print("简历附件迁移工具")
        print("=" * 60)
        print(f"本地路径: {LOCAL_ATTACHMENT_PATH}")
        print(f"OSS Bucket: {OSS_CONFIG['bucket_name']}")
        print("=" * 60)

        # 1. 查询简历
        resumes = self.get_resumes_with_attachment()
        self.stats['total'] = len(resumes)
        print(f"\n共找到 {self.stats['total']} 条简历记录")

        # 2. 遍历处理
        for resume in resumes:
            resume_id = resume['id']
            name = resume['name'] or '未知'
            attachment = resume['resume_attachment']

            print(f"\n[{resume_id}] {name}")
            print(f"  附件路径: {attachment}")

            if not self.is_local_path(attachment):
                print(f"  状态: 已是OSS URL，跳过")
                self.stats['already_oss'] += 1
                continue

            self.stats['local_path'] += 1

            # 读取本地文件
            local_file = self.get_local_file_path(attachment)

            if not os.path.exists(local_file):
                print(f"  状态: 文件不存在 - {local_file}")
                self.stats['file_not_found'] += 1
                continue

            # 上传到OSS
            try:
                new_url = self.upload_to_oss(local_file, attachment)
                print(f"  新URL: {new_url}")

                # 更新数据库
                self.update_attachment_url(resume_id, new_url)
                print(f"  状态: 迁移成功 ✓")
                self.stats['migrated'] += 1

            except Exception as e:
                print(f"  状态: 迁移失败 - {str(e)}")
                self.stats['failed'] += 1

        # 3. 打印统计
        print("\n" + "=" * 60)
        print("迁移完成统计")
        print("=" * 60)
        print(f"总记录数:       {self.stats['total']}")
        print(f"本地路径记录:   {self.stats['local_path']}")
        print(f"迁移成功:       {self.stats['migrated']}")
        print(f"已是OSS URL:    {self.stats['already_oss']}")
        print(f"文件不存在:     {self.stats['file_not_found']}")
        print(f"迁移失败:       {self.stats['failed']}")
        print("=" * 60)

        return self.stats


def main():
    """主函数"""
    # 检查配置
    if OSS_CONFIG['bucket_name'] == 'your-bucket-name':
        print("错误：请先配置OSS_CONFIG中的bucket_name")
        sys.exit(1)
    if OSS_CONFIG['access_key_id'] == 'your-access-key-id':
        print("错误：请先配置OSS_CONFIG中的access_key_id")
        sys.exit(1)

    # 检查本地路径
    if not os.path.exists(LOCAL_ATTACHMENT_PATH):
        print(f"警告：本地附件路径不存在 - {LOCAL_ATTACHMENT_PATH}")
        print("请确认路径是否正确，或创建该目录")

    # 执行迁移
    migrator = ResumeAttachmentMigrator()
    try:
        migrator.migrate()
    finally:
        migrator.close()


if __name__ == '__main__':
    main()