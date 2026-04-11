#!/bin/bash
# 开启严格模式，遇到错误立即停止执行
set -e 

export TIMESTAMP=$(date +%Y%m%d%H%M%S)
JAR_NAME=yudao-server.jar
APP_DIR=/opt/joyang-oa
SERVICE_NAME=joyang-oa
DEPLOY_DIR=~/gitee_go/deploy

mkdir -p $APP_DIR

# ==========================================
# 0. 首次部署时，自动注册 Systemd 服务
# ==========================================
if [ ! -f /etc/systemd/system/$SERVICE_NAME.service ]; then
  echo "首次部署，创建 systemd 服务文件..."
  # 注意这里的 'EOF' 带单引号，防止 $MAINPID 被当前 shell 提前解析
  cat > /etc/systemd/system/$SERVICE_NAME.service << 'EOF'
[Unit]
Description=Joyang OA Backend Service
After=network.target

[Service]
Type=simple
User=root
Environment=JAVA_HOME=/usr/local/java/jdk-17.0.2
WorkingDirectory=/opt/joyang-oa
ExecStart=/usr/local/java/jdk-17.0.2/bin/java -Dspring.profiles.active=prod -jar /opt/joyang-oa/yudao-server.jar
ExecStop=/bin/kill -15 $MAINPID
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF
  systemctl daemon-reload
  systemctl enable $SERVICE_NAME
  echo "服务注册并设置开机自启完成!"
fi

# ==========================================
# 1. 备份旧文件
# ==========================================
REAL_JAR=$(readlink -f $APP_DIR/$JAR_NAME)
if [ -n "$REAL_JAR" ] && [ -f "$REAL_JAR" ]; then
  mv $REAL_JAR $REAL_JAR.bak
  echo "已备份真实包: $REAL_JAR"
else
  echo "无旧包需要备份"
fi

# ==========================================
# 2. 替换 Jar 包
# ==========================================
mv $DEPLOY_DIR/$JAR_NAME $APP_DIR/${JAR_NAME%.jar}_$TIMESTAMP.jar
ln -sf $APP_DIR/${JAR_NAME%.jar}_$TIMESTAMP.jar $APP_DIR/$JAR_NAME
echo "新包部署完成: ${JAR_NAME%.jar}_$TIMESTAMP.jar"

# ==========================================
# 3. 使用 Systemctl 重启服务
# ==========================================
echo "重启 $SERVICE_NAME 服务..."
systemctl restart $SERVICE_NAME

# ==========================================
# 4. 检查服务状态
# ==========================================
sleep 3
if systemctl is-active --quiet $SERVICE_NAME; then
  echo '✅ 腾讯云轻量服务器部署完成，系统服务启动成功!'
else
  echo '❌ 【严重】服务启动失败！请查看系统日志：journalctl -u joyang-oa -n 50 --no-pager'
  exit 1
fi