package com.ruoyi.web.controller.ai.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * AI聊天请求对象
 * 
 * @author ruoyi
 */
public class ChatRequest
{
    /**
     * 用户消息内容
     */
    @NotBlank(message = "消息内容不能为空")
    private String message;

    /**
     * 系统提示词（可选）
     */
    private String systemPrompt;

    /**
     * 历史对话记录（可选）
     */
    private List<ChatHistoryMessage> history;

    /**
     * 模型名称（可选，默认使用配置的模型）
     */
    private String model;

    /**
     * 是否流式返回（可选，默认false）
     */
    private Boolean stream;

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public String getSystemPrompt()
    {
        return systemPrompt;
    }

    public void setSystemPrompt(String systemPrompt)
    {
        this.systemPrompt = systemPrompt;
    }

    public List<ChatHistoryMessage> getHistory()
    {
        return history;
    }

    public void setHistory(List<ChatHistoryMessage> history)
    {
        this.history = history;
    }

    public String getModel()
    {
        return model;
    }

    public void setModel(String model)
    {
        this.model = model;
    }

    public Boolean getStream()
    {
        return stream;
    }

    public void setStream(Boolean stream)
    {
        this.stream = stream;
    }

    @Override
    public String toString()
    {
        return "ChatRequest{" +
                "message='" + message + '\'' +
                ", systemPrompt='" + systemPrompt + '\'' +
                ", history=" + history +
                ", model='" + model + '\'' +
                ", stream=" + stream +
                '}';
    }
}

