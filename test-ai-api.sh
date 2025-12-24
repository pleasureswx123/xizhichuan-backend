#!/bin/bash

echo "======================================"
echo "测试 AI 聊天 API 接口"
echo "======================================"
echo ""

# 获取 token（使用你提供的 token）
TOKEN="eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsImxvZ2luX3VzZXJfa2V5IjoiMmExOGFmZDktNTZjMy00ZTYwLWE3MDgtNmU2ZmRhNTkxZWE5In0.iECzxGMy4f8dNBxbtz_K7ZunvuJl6RgOQg_fEr9z1wPVObddgdpD4xRniVmjzcH1DllxOMnRMwHMBSjyLDScIg"

echo "1. 测试健康检查接口..."
echo "GET /ai/chat/health"
curl -s -X GET "http://localhost:8080/ai/chat/health" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Accept: application/json" | jq '.' || echo "健康检查失败"

echo ""
echo "======================================"
echo ""

echo "2. 测试简单聊天接口..."
echo "GET /ai/chat/simple?message=你好"
curl -s -X GET "http://localhost:8080/ai/chat/simple?message=你好" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Accept: application/json" | jq '.' || echo "简单聊天失败"

echo ""
echo "======================================"
echo ""

echo "3. 测试完整聊天接口..."
echo "POST /ai/chat/send"
curl -s -X POST "http://localhost:8080/ai/chat/send" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "message": "你好，请介绍一下自己"
  }' | jq '.' || echo "完整聊天失败"

echo ""
echo "======================================"
echo "测试完成"
echo "======================================"

