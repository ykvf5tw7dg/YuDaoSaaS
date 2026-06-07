#!/usr/bin/env python3
"""Start yudao-server with .env overrides"""
import os, sys, subprocess

os.chdir(os.path.dirname(os.path.abspath(__file__)))

# Load .env
env = dict(os.environ)
with open('.env') as f:
    for line in f:
        line = line.strip()
        if not line or line.startswith('#'):
            continue
        if '=' in line:
            k, v = line.split('=', 1)
            env[k.strip()] = v.strip()

# Override DB to localhost
env['DB_MASTER_URL'] = 'jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true'
env['DB_SLAVE_URL'] = 'jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true'

cmd = ['mvn', 'spring-boot:run', '-pl', 'yudao-server',
       '-Dspring-boot.run.profiles=dev',
       '-Dspring-boot.run.arguments=--server.port=48080']

subprocess.run(cmd, env=env)
