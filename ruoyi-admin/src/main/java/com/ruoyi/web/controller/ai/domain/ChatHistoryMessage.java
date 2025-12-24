package com.ruoyi.web.controller.ai.domain;

/**
 * 聊天历史消息
 * 
 * @author ruoyi
 */
public class ChatHistoryMessage
{
    /**
     * 角色：user（用户）或 assistant（助手）
     */
    private String role;

    /**
     * 消息内容
     */
    private String content;

    public ChatHistoryMessage()
    {
    }

    public ChatHistoryMessage(String role, String content)
    {
        this.role = role;
        this.content = content;
    }

    public String getRole()
    {
        return role;
    }

    public void setRole(String role)
    {
        this.role = role;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    @Override
    public String toString()
    {
        return "ChatHistoryMessage{" +
                "role='" + role + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}

