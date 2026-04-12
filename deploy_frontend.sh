#!/bin/bash

# 前端部署脚本
# 用于从 Gitee Go 制品部署前端代码到服务器
# 用法: sh deploy_frontend.sh <源目录>
# 源目录是 tar.gz 解压后的目录，包含前端文件和本脚本

set -e

# 配置
SOURCE_DIR="${1:-/root/gitee_go/deploy/frontend_dist}"
DEPLOY_DIR="/opt/www/oa"
BACKUP_DIR="/opt/www/oa_backup"
TIMESTAMP=$(date +%Y%m%d_%H%M%S)

echo "========================================"
echo "前端部署脚本"
echo "时间: $(date)"
echo "源目录: $SOURCE_DIR"
echo "========================================"

# 检查源目录是否存在
if [ ! -d "$SOURCE_DIR" ]; then
    echo "错误: 源目录不存在: $SOURCE_DIR"
    exit 1
fi

# 检查源目录是否有文件（排除 deploy_frontend.sh）
FILE_COUNT=$(find "$SOURCE_DIR" -type f ! -name "deploy_frontend.sh" | wc -l)
if [ "$FILE_COUNT" -eq 0 ]; then
    echo "错误: 源目录中没有前端文件"
    exit 1
fi

# 创建部署目录（如果不存在）
if [ ! -d "$DEPLOY_DIR" ]; then
    echo "创建部署目录: $DEPLOY_DIR"
    mkdir -p "$DEPLOY_DIR"
fi

# 创建备份目录（如果不存在）
if [ ! -d "$BACKUP_DIR" ]; then
    echo "创建备份目录: $BACKUP_DIR"
    mkdir -p "$BACKUP_DIR"
fi

# 备份当前版本（如果存在文件）
if [ "$(ls -A $DEPLOY_DIR 2>/dev/null)" ]; then
    echo "备份当前版本到: $BACKUP_DIR/backup_$TIMESTAMP"
    mkdir -p "$BACKUP_DIR/backup_$TIMESTAMP"
    cp -r "$DEPLOY_DIR"/* "$BACKUP_DIR/backup_$TIMESTAMP/" 2>/dev/null || true
fi

# 清空部署目录
echo "清空部署目录: $DEPLOY_DIR"
rm -rf "$DEPLOY_DIR"/*

# 复制前端文件到部署目录（排除部署脚本本身）
echo "复制前端文件到: $DEPLOY_DIR"
find "$SOURCE_DIR" -type f ! -name "deploy_frontend.sh" -exec cp --parents {} "$DEPLOY_DIR/" \; 2>/dev/null || \
    rsync -av --exclude='deploy_frontend.sh' "$SOURCE_DIR/" "$DEPLOY_DIR/"

# 检查部署结果
if [ "$(ls -A $DEPLOY_DIR 2>/dev/null)" ]; then
    echo "部署成功!"
    echo "文件列表:"
    ls -la "$DEPLOY_DIR"
else
    echo "错误: 部署目录为空"
    # 恢复备份
    if [ -d "$BACKUP_DIR/backup_$TIMESTAMP" ]; then
        echo "恢复备份..."
        cp -r "$BACKUP_DIR/backup_$TIMESTAMP"/* "$DEPLOY_DIR/" 2>/dev/null || true
    fi
    exit 1
fi

# 清理旧备份（保留最近5个）
echo "清理旧备份..."
cd "$BACKUP_DIR"
ls -t | tail -n +6 | xargs rm -rf 2>/dev/null || true

echo "========================================"
echo "部署完成!"
echo "部署目录: $DEPLOY_DIR"
echo "========================================"