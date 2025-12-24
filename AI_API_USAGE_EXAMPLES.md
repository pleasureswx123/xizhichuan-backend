# AI 聊天 API 使用文档

## 概述

本文档介绍如何使用 AI 聊天 API 接口，包括后端接口说明和前端调用示例。

---

## 后端接口说明

### 1. 完整聊天接口

**接口地址**: `POST /ai/chat/send`

**请求参数**:
```json
{
  "message": "你好，请介绍一下自己",
  "systemPrompt": "你是一个专业的技术助手",
  "history": [
    {
      "role": "user",
      "content": "之前的问题"
    },
    {
      "role": "assistant",
      "content": "之前的回答"
    }
  ],
  "model": "doubao-1-5-pro-32k-250115",
  "stream": false
}
```

**参数说明**:
- `message` (必填): 用户消息内容
- `systemPrompt` (可选): 系统提示词，用于设定 AI 的角色和行为
- `history` (可选): 历史对话记录数组
- `model` (可选): 使用的模型名称，默认使用配置文件中的模型
- `stream` (可选): 是否流式返回，默认 false

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "content": "你好！我是人工智能助手...",
    "model": "doubao-1-5-pro-32k-250115",
    "totalTokens": null
  }
}
```

---

### 2. 简单聊天接口

**接口地址**: `GET /ai/chat/simple`

**请求参数**:
- `message` (必填): 消息内容

**示例**: `/ai/chat/simple?message=你好`

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "content": "你好！有什么我可以帮助你的吗？",
    "model": "doubao-1-5-pro-32k-250115"
  }
}
```

---

### 3. 健康检查接口

**接口地址**: `GET /ai/chat/health`

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": "AI聊天服务运行正常"
}
```

---

## 前端调用示例

### Vue 组件示例 1: 简单聊天

```vue
<template>
  <div class="ai-chat-simple">
    <el-input
      v-model="message"
      placeholder="请输入消息"
      @keyup.enter="sendMessage"
    />
    <el-button @click="sendMessage" type="primary">发送</el-button>
    
    <div v-if="response" class="response">
      <h4>AI 回复：</h4>
      <p>{{ response }}</p>
    </div>
  </div>
</template>

<script>
import { aiSimpleChat } from '@/api/ai/chat'

export default {
  name: 'AiChatSimple',
  data() {
    return {
      message: '',
      response: ''
    }
  },
  methods: {
    async sendMessage() {
      if (!this.message.trim()) {
        this.$message.warning('请输入消息')
        return
      }
      
      try {
        const res = await aiSimpleChat(this.message)
        this.response = res.data.content
        this.message = ''
      } catch (error) {
        this.$message.error('发送失败：' + error.message)
      }
    }
  }
}
</script>
```

---

### Vue 组件示例 2: 带历史记录的聊天

```vue
<template>
  <div class="ai-chat-advanced">
    <!-- 聊天历史 -->
    <div class="chat-history">
      <div
        v-for="(msg, index) in chatHistory"
        :key="index"
        :class="['message', msg.role]"
      >
        <div class="role">{{ msg.role === 'user' ? '我' : 'AI' }}:</div>
        <div class="content">{{ msg.content }}</div>
      </div>
    </div>

    <!-- 输入框 -->
    <div class="input-area">
      <el-input
        v-model="message"
        type="textarea"
        :rows="3"
        placeholder="请输入消息"
        @keyup.enter.native="sendMessage"
      />
      <el-button @click="sendMessage" type="primary" :loading="loading">
        发送
      </el-button>
      <el-button @click="clearHistory">清空历史</el-button>
    </div>
  </div>
</template>

<script>
import { aiChat } from '@/api/ai/chat'

export default {
  name: 'AiChatAdvanced',
  data() {
    return {
      message: '',
      chatHistory: [],
      loading: false,
      systemPrompt: '你是一个友好的AI助手，请用简洁明了的语言回答问题。'
    }
  },
  methods: {
    async sendMessage() {
      if (!this.message.trim()) {
        this.$message.warning('请输入消息')
        return
      }

      // 添加用户消息到历史
      this.chatHistory.push({
        role: 'user',
        content: this.message
      })

      const userMessage = this.message
      this.message = ''
      this.loading = true

      try {
        // 调用 API
        const res = await aiChat({
          message: userMessage,
          systemPrompt: this.systemPrompt,
          history: this.chatHistory.slice(0, -1) // 不包含刚添加的消息
        })

        // 添加 AI 回复到历史
        this.chatHistory.push({
          role: 'assistant',
          content: res.data.content
        })
      } catch (error) {
        this.$message.error('发送失败：' + error.message)
        // 移除失败的用户消息
        this.chatHistory.pop()
      } finally {
        this.loading = false
      }
    },

    clearHistory() {
      this.chatHistory = []
      this.$message.success('历史记录已清空')
    }
  }
}
</script>

<style scoped>
.chat-history {
  height: 400px;
  overflow-y: auto;
  border: 1px solid #ddd;
  padding: 10px;
  margin-bottom: 10px;
}

.message {
  margin-bottom: 15px;
  padding: 10px;
  border-radius: 5px;
}

.message.user {
  background-color: #e3f2fd;
  text-align: right;
}

.message.assistant {
  background-color: #f5f5f5;
}

.role {
  font-weight: bold;
  margin-bottom: 5px;
}

.input-area {
  display: flex;
  gap: 10px;
  align-items: flex-end;
}
</style>
```

---

### JavaScript 原生调用示例

```javascript
// 引入 axios 或使用项目中的 request 工具
import axios from 'axios'

// 简单调用
async function simpleChatExample() {
  try {
    const response = await axios.get('/ai/chat/simple', {
      params: { message: '你好' }
    })
    console.log('AI回复:', response.data.data.content)
  } catch (error) {
    console.error('调用失败:', error)
  }
}

// 完整调用
async function advancedChatExample() {
  try {
    const response = await axios.post('/ai/chat/send', {
      message: '请帮我写一个冒泡排序算法',
      systemPrompt: '你是一个专业的编程助手',
      history: [
        { role: 'user', content: '你擅长什么？' },
        { role: 'assistant', content: '我擅长编程、算法等技术问题。' }
      ]
    })
    console.log('AI回复:', response.data.data.content)
  } catch (error) {
    console.error('调用失败:', error)
  }
}
```

---

## 配置说明

在 `ruoyi-admin/src/main/resources/application.yml` 中配置 AI 相关参数：

```yaml
ai:
  ark:
    # 火山引擎API Key
    api-key: your-api-key-here
    # API基础URL
    base-url: https://ark.cn-beijing.volces.com/api/v3
    # 默认使用的模型
    model: doubao-1-5-pro-32k-250115
    # 默认系统提示词
    default-system-prompt: 你是人工智能助手.
```

---

## 注意事项

1. **API Key 安全**: 请妥善保管 API Key，不要提交到代码仓库
2. **错误处理**: 前端调用时请做好错误处理和用户提示
3. **历史记录**: 历史记录会影响 token 消耗，建议限制历史记录数量
4. **并发控制**: 建议在前端做好请求防抖，避免重复提交

---

## 测试接口

可以使用以下工具测试接口：

### Postman 测试

1. **简单聊天**:
   - Method: GET
   - URL: `http://localhost:8080/ai/chat/simple?message=你好`

2. **完整聊天**:
   - Method: POST
   - URL: `http://localhost:8080/ai/chat/send`
   - Body (JSON):
   ```json
   {
     "message": "你好，请介绍一下自己"
   }
   ```

### cURL 测试

```bash
# 简单聊天
curl "http://localhost:8080/ai/chat/simple?message=你好"

# 完整聊天
curl -X POST http://localhost:8080/ai/chat/send \
  -H "Content-Type: application/json" \
  -d '{"message":"你好，请介绍一下自己"}'
```

---

## 常见问题

**Q: 如何修改默认的系统提示词？**  
A: 在配置文件中修改 `ai.ark.default-system-prompt`，或在请求时传入 `systemPrompt` 参数。

**Q: 如何切换不同的模型？**  
A: 在请求时传入 `model` 参数，或修改配置文件中的 `ai.ark.model`。

**Q: 接口返回 500 错误怎么办？**  
A: 检查 API Key 是否正确，网络是否正常，查看后端日志获取详细错误信息。

