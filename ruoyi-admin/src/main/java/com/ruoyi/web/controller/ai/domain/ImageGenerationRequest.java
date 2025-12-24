package com.ruoyi.web.controller.ai.domain;

import javax.validation.constraints.NotBlank;

/**
 * AI图片生成请求对象
 * 
 * @author ruoyi
 */
public class ImageGenerationRequest
{
    /**
     * 图片描述提示词（必填）
     */
    @NotBlank(message = "图片描述不能为空")
    private String prompt;

    /**
     * 模型名称（可选，默认使用配置的模型）
     */
    private String model;

    /**
     * 图片尺寸（可选，如：1024x1024, 2K, 4K等）
     */
    private String size;

    /**
     * 是否添加水印（可选，默认true）
     */
    private Boolean watermark;

    /**
     * 响应格式（可选：url 或 base64，默认url）
     */
    private String responseFormat;

    /**
     * 是否流式返回（可选，默认false）
     */
    private Boolean stream;

    /**
     * 顺序图片生成（可选：enabled 或 disabled，默认disabled）
     */
    private String sequentialImageGeneration;

    public String getPrompt()
    {
        return prompt;
    }

    public void setPrompt(String prompt)
    {
        this.prompt = prompt;
    }

    public String getModel()
    {
        return model;
    }

    public void setModel(String model)
    {
        this.model = model;
    }

    public String getSize()
    {
        return size;
    }

    public void setSize(String size)
    {
        this.size = size;
    }

    public Boolean getWatermark()
    {
        return watermark;
    }

    public void setWatermark(Boolean watermark)
    {
        this.watermark = watermark;
    }

    public String getResponseFormat()
    {
        return responseFormat;
    }

    public void setResponseFormat(String responseFormat)
    {
        this.responseFormat = responseFormat;
    }

    public Boolean getStream()
    {
        return stream;
    }

    public void setStream(Boolean stream)
    {
        this.stream = stream;
    }

    public String getSequentialImageGeneration()
    {
        return sequentialImageGeneration;
    }

    public void setSequentialImageGeneration(String sequentialImageGeneration)
    {
        this.sequentialImageGeneration = sequentialImageGeneration;
    }

    @Override
    public String toString()
    {
        return "ImageGenerationRequest{" +
                "prompt='" + prompt + '\'' +
                ", model='" + model + '\'' +
                ", size='" + size + '\'' +
                ", watermark=" + watermark +
                ", responseFormat='" + responseFormat + '\'' +
                ", stream=" + stream +
                ", sequentialImageGeneration='" + sequentialImageGeneration + '\'' +
                '}';
    }
}

