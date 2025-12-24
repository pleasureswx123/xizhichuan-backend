# AI 图片生成 API 使用文档

## 概述

本文档介绍如何使用 AI 图片生成 API 接口，包括后端接口说明和前端调用示例。

---

## 后端接口说明

### 1. 完整图片生成接口

**接口地址**: `POST /ai/image/generate`

**请求参数**:
```json
{
  "prompt": "星际穿越，黑洞，黑洞里冲出一辆快支离破碎的复古列车",
  "model": "doubao-seedream-4-5-251128",
  "size": "2K",
  "watermark": true,
  "responseFormat": "url",
  "stream": false,
  "sequentialImageGeneration": "disabled"
}
```

**参数说明**:
- `prompt` (必填): 图片描述提示词，描述你想要生成的图片内容
- `model` (可选): 使用的模型名称，默认使用配置文件中的模型
- `size` (可选): 图片尺寸，支持：`1024x1024`, `2K`, `4K` 等，默认 `2K`
- `watermark` (可选): 是否添加水印，默认 `true`
- `responseFormat` (可选): 响应格式，`url` 或 `base64`，默认 `url`
- `stream` (可选): 是否流式返回，默认 `false`
- `sequentialImageGeneration` (可选): 顺序图片生成，`enabled` 或 `disabled`，默认 `disabled`

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "images": [
      "https://example.com/generated-image-1.jpg"
    ],
    "model": "doubao-seedream-4-5-251128",
    "size": "2K",
    "format": "url"
  }
}
```

---

### 2. 简单图片生成接口

**接口地址**: `GET /ai/image/simple`

**请求参数**:
- `prompt` (必填): 图片描述

**示例**: `/ai/image/simple?prompt=一只可爱的小猫`

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "images": [
      "https://example.com/generated-image.jpg"
    ],
    "model": "doubao-seedream-4-5-251128",
    "size": "2K",
    "format": "url"
  }
}
```

---

### 3. 健康检查接口

**接口地址**: `GET /ai/image/health`

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": "AI图片生成服务运行正常"
}
```

---

## 前端调用示例

### Vue 组件示例 1: 简单图片生成

```vue
<template>
  <div class="ai-image-simple">
    <el-input
      v-model="prompt"
      type="textarea"
      :rows="3"
      placeholder="请描述你想要生成的图片，例如：一只可爱的小猫在花园里玩耍"
    />
    <el-button @click="generateImage" type="primary" :loading="loading">
      生成图片
    </el-button>
    
    <div v-if="imageUrl" class="image-result">
      <h4>生成的图片：</h4>
      <img :src="imageUrl" alt="AI生成的图片" style="max-width: 100%;" />
      <el-button @click="downloadImage" size="small">下载图片</el-button>
    </div>
  </div>
</template>

<script>
import { aiSimpleGenerateImage } from '@/api/ai/image'

export default {
  name: 'AiImageSimple',
  data() {
    return {
      prompt: '',
      imageUrl: '',
      loading: false
    }
  },
  methods: {
    async generateImage() {
      if (!this.prompt.trim()) {
        this.$message.warning('请输入图片描述')
        return
      }
      
      this.loading = true
      try {
        const res = await aiSimpleGenerateImage(this.prompt)
        this.imageUrl = res.data.images[0]
        this.$message.success('图片生成成功')
      } catch (error) {
        this.$message.error('生成失败：' + error.message)
      } finally {
        this.loading = false
      }
    },
    
    downloadImage() {
      const link = document.createElement('a')
      link.href = this.imageUrl
      link.download = 'ai-generated-image.jpg'
      link.click()
    }
  }
}
</script>

<style scoped>
.image-result {
  margin-top: 20px;
}
</style>
```

---

### Vue 组件示例 2: 高级图片生成（带参数配置）

```vue
<template>
  <div class="ai-image-advanced">
    <!-- 图片描述 -->
    <el-form :model="form" label-width="120px">
      <el-form-item label="图片描述">
        <el-input
          v-model="form.prompt"
          type="textarea"
          :rows="4"
          placeholder="详细描述你想要生成的图片..."
        />
      </el-form-item>

      <el-form-item label="图片尺寸">
        <el-select v-model="form.size" placeholder="请选择">
          <el-option label="1024x1024" value="1024x1024"></el-option>
          <el-option label="2K" value="2K"></el-option>
          <el-option label="4K" value="4K"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="添加水印">
        <el-switch v-model="form.watermark"></el-switch>
      </el-form-item>

      <el-form-item label="响应格式">
        <el-radio-group v-model="form.responseFormat">
          <el-radio label="url">URL链接</el-radio>
          <el-radio label="base64">Base64数据</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="generateImage" :loading="loading">
          生成图片
        </el-button>
        <el-button @click="resetForm">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 生成结果 -->
    <div v-if="generatedImages.length > 0" class="image-gallery">
      <h4>生成的图片：</h4>
      <div class="images">
        <div v-for="(img, index) in generatedImages" :key="index" class="image-item">
          <img v-if="form.responseFormat === 'url'" :src="img" alt="AI生成的图片" />
          <img v-else :src="'data:image/png;base64,' + img" alt="AI生成的图片" />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { aiGenerateImage } from '@/api/ai/image'

export default {
  name: 'AiImageAdvanced',
  data() {
    return {
      form: {
        prompt: '',
        size: '2K',
        watermark: true,
        responseFormat: 'url'
      },
      generatedImages: [],
      loading: false
    }
  },
  methods: {
    async generateImage() {
      if (!this.form.prompt.trim()) {
        this.$message.warning('请输入图片描述')
        return
      }

      this.loading = true
      try {
        const res = await aiGenerateImage(this.form)
        this.generatedImages = res.data.images
        this.$message.success('图片生成成功')
      } catch (error) {
        this.$message.error('生成失败：' + error.message)
      } finally {
        this.loading = false
      }
    },

    resetForm() {
      this.form = {
        prompt: '',
        size: '2K',
        watermark: true,
        responseFormat: 'url'
      }
      this.generatedImages = []
    }
  }
}
</script>

<style scoped>
.image-gallery {
  margin-top: 30px;
}

.images {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.image-item img {
  width: 100%;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}
</style>
```

---

### JavaScript 原生调用示例

```javascript
// 引入 axios 或使用项目中的 request 工具
import axios from 'axios'

// 简单调用
async function simpleImageGeneration() {
  try {
    const response = await axios.get('/ai/image/simple', {
      params: { prompt: '一只可爱的小猫在花园里玩耍' }
    })
    console.log('生成的图片URL:', response.data.data.images[0])
  } catch (error) {
    console.error('调用失败:', error)
  }
}

// 完整调用
async function advancedImageGeneration() {
  try {
    const response = await axios.post('/ai/image/generate', {
      prompt: '星际穿越，黑洞，黑洞里冲出一辆快支离破碎的复古列车，抢视觉冲击力，电影大片',
      size: '4K',
      watermark: false,
      responseFormat: 'url'
    })
    console.log('生成的图片:', response.data.data.images)
  } catch (error) {
    console.error('调用失败:', error)
  }
}
```

---

## 配置说明

在 `ruoyi-admin/src/main/resources/application.yml` 中配置 AI 图片生成相关参数：

```yaml
ai:
  ark:
    # 火山引擎API Key
    api-key: your-api-key-here
    # API基础URL
    base-url: https://ark.cn-beijing.volces.com/api/v3
    # 图片生成配置
    image:
      # 默认使用的图片生成模型
      model: doubao-seedream-4-5-251128
      # 默认图片尺寸
      size: 2K
      # 默认是否添加水印
      watermark: true
```

---

## 注意事项

1. **API Key 安全**: 请妥善保管 API Key，不要提交到代码仓库
2. **图片尺寸**: 不同尺寸的图片生成时间和消耗的资源不同，4K 图片生成时间较长
3. **提示词质量**: 提示词越详细、具体，生成的图片质量越好
4. **响应格式**: 
   - `url` 格式返回图片链接，适合直接展示
   - `base64` 格式返回图片数据，适合需要进一步处理的场景
5. **并发控制**: 图片生成比较耗时，建议在前端做好请求防抖和加载提示

---

## 测试接口

### Postman 测试

1. **简单图片生成**:
   - Method: GET
   - URL: `http://localhost:8080/ai/image/simple?prompt=一只可爱的小猫`

2. **完整图片生成**:
   - Method: POST
   - URL: `http://localhost:8080/ai/image/generate`
   - Body (JSON):
   ```json
   {
     "prompt": "一只可爱的小猫在花园里玩耍，阳光明媚，色彩鲜艳"
   }
   ```

### cURL 测试

```bash
# 简单图片生成
curl "http://localhost:8080/ai/image/simple?prompt=一只可爱的小猫"

# 完整图片生成
curl -X POST http://localhost:8080/ai/image/generate \
  -H "Content-Type: application/json" \
  -d '{
    "prompt": "一只可爱的小猫在花园里玩耍，阳光明媚，色彩鲜艳",
    "size": "2K",
    "watermark": true
  }'
```

---

## 常见问题

**Q: 如何提高生成图片的质量？**  
A: 提供更详细、具体的描述，包括风格、色彩、光线、构图等细节。

**Q: 生成一张图片需要多长时间？**  
A: 通常 2K 图片需要 10-30 秒，4K 图片可能需要更长时间。

**Q: 可以同时生成多张图片吗？**  
A: 当前接口每次生成一张图片，如需多张可以多次调用。

**Q: 生成的图片有版权吗？**  
A: 请参考火山引擎的服务条款和版权说明。

