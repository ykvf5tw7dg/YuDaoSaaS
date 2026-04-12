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
# 自动检测 Java 路径
# ==========================================
detect_java_path() {
  # 方法1: 检查 JAVA_HOME 环境变量
  if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
    echo "$JAVA_HOME"
    return 0
  fi

  # 方法2: 通过 which 命令查找 java 可执行文件路径
  if command -v java &> /dev/null; then
    JAVA_BIN=$(readlink -f $(which java))
    if [ -n "$JAVA_BIN" ]; then
      # 从 bin/java 路径提取 JAVA_HOME (去掉 /bin/java 部分)
      echo "${JAVA_BIN%/bin/java}"
      return 0
    fi
  fi

  # 方法3: 检查常见安装路径
  COMMON_PATHS=(
    "/usr/local/java/jdk-17.0.2"
    "/usr/local/java/jdk-17"
    "/usr/local/java/jdk-11"
    "/usr/lib/jvm/java-17-openjdk"
    "/usr/lib/jvm/java-11-openjdk"
    "/usr/lib/jvm/default-java"
    "/usr/java/jdk-17"
    "/usr/java/jdk-11"
    "/opt/java/jdk-17"
    "/opt/java/jdk-11"
    "/usr/local/jdk-17.0.2"
    "/usr/local/jdk-17"
  )

  for path in "${COMMON_PATHS[@]}"; do
    if [ -d "$path" ] && [ -x "$path/bin/java" ]; then
      echo "$path"
      return 0
    fi
  done

  echo "错误: 无法找到 Java 安装路径，请手动设置 JAVA_HOME 环境变量"
  exit 1
}

JAVA_HOME_DETECTED=$(detect_java_path)
echo "检测到 Java 路径: $JAVA_HOME_DETECTED"

# ==========================================
# 0. 首次部署时，自动注册 Systemd 服务
# ==========================================
if [ ! -f /etc/systemd/system/$SERVICE_NAME.service ]; then
  echo "首次部署，创建 systemd 服务文件..."
  # 动态生成服务文件，使用检测到的 Java 路径
  cat > /etc/systemd/system/$SERVICE_NAME.service << EOF
[Unit]
Description=Joyang OA Backend Service
After=network.target

[Service]
Type=simple
User=root
Environment=JAVA_HOME=$JAVA_HOME_DETECTED
WorkingDirectory=/opt/joyang-oa
ExecStart=$JAVA_HOME_DETECTED/bin/java -Dspring.profiles.active=prod -jar /opt/joyang-oa/yudao-server.jar
ExecStop=/bin/kill -15 \$MAINPID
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