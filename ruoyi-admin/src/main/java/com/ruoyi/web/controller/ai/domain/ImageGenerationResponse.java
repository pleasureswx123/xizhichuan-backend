package com.ruoyi.web.controller.ai.domain;

import java.util.List;

/**
 * AI图片生成响应对象
 * 
 * @author ruoyi
 */
public class ImageGenerationResponse
{
    /**
     * 生成的图片URL列表或Base64数据列表
     */
    private List<String> images;

    /**
     * 使用的模型名称
     */
    private String model;

    /**
     * 图片尺寸
     */
    private String size;

    /**
     * 响应格式（url 或 base64）
     */
    private String format;

    public ImageGenerationResponse()
    {
    }

    public ImageGenerationResponse(List<String> images)
    {
        this.images = images;
    }

    public ImageGenerationResponse(List<String> images, String model)
    {
        this.images = images;
        this.model = model;
    }

    public List<String> getImages()
    {
        return images;
    }

    public void setImages(List<String> images)
    {
        this.images = images;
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

    public String getFormat()
    {
        return format;
    }

    public void setFormat(String format)
    {
        this.format = format;
    }

    @Override
    public String toString()
    {
        return "ImageGenerationResponse{" +
                "images=" + images +
                ", model='" + model + '\'' +
                ", size='" + size + '\'' +
                ", format='" + format + '\'' +
                '}';
    }
}

