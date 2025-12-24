#!/bin/bash

echo "正在停止应用..."
# 查找并停止 Java 进程
PID=$(lsof -i :8080 | grep LISTEN | awk '{print $2}')

if [ -n "$PID" ]; then
    echo "找到进程 PID: $PID，正在停止..."
    kill -9 $PID
    sleep 2
    echo "应用已停止"
else
    echo "未找到运行中的应用"
fi

echo "正在启动应用..."
cd ruoyi-admin
mvn spring-boot:run

echo "应用已启动"

