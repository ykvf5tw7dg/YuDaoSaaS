#!/bin/bash
# Start yudao-server with local MySQL
export DB_MASTER_USERNAME='root'
export DB_MASTER_PASSWORD='1qaz@WSX'
export DB_MASTER_URL='jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true'
export DB_SLAVE_URL='jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true'

# Source other non-DB vars from .env
python3 -c "
import os
with open('.env') as f:
    for line in f:
        line = line.strip()
        if not line or line.startswith('#') or line.startswith('DB_'):
            continue
        if '=' in line:
            k, v = line.split('=', 1)
            os.environ[k.strip()] = v.strip()
"
exec mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=dev -D"spring-boot.run.arguments=--server.port=48080"
