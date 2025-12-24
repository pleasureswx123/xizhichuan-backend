package com.ruoyi.web.controller.ai.domain;

/**
 * AI聊天响应对象
 * 
 * @author ruoyi
 */
public class ChatResponse
{
    /**
     * AI回复内容
     */
    private String content;

    /**
     * 使用的模型名称
     */
    private String model;

    /**
     * 消耗的token数（可选）
     */
    private Integer totalTokens;

    public ChatResponse()
    {
    }

    public ChatResponse(String content)
    {
        this.content = content;
    }

    public ChatResponse(String content, String model)
    {
        this.content = content;
        this.model = model;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getModel()
    {
        return model;
    }

    public void setModel(String model)
    {
        this.model = model;
    }

    public Integer getTotalTokens()
    {
        return totalTokens;
    }

    public void setTotalTokens(Integer totalTokens)
    {
        this.totalTokens = totalTokens;
    }

    @Override
    public String toString()
    {
        return "ChatResponse{" +
                "content='" + content + '\'' +
                ", model='" + model + '\'' +
                ", totalTokens=" + totalTokens +
                '}';
    }
}

