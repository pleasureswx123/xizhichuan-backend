package com.ruoyi.web.controller.ai.service;

import com.ruoyi.web.controller.ai.domain.ChatRequest;
import com.ruoyi.web.controller.ai.domain.ChatResponse;
import com.ruoyi.web.controller.ai.domain.ChatHistoryMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * AI聊天服务
 * 
 * @author ruoyi
 */
@Service
public class AiChatService
{
    private static final Logger log = LoggerFactory.getLogger(AiChatService.class);

    @Value("${ai.ark.api-key:bb9a436e-5d55-4968-91c1-3b2eca8c9ef8}")
    private String apiKey;

    @Value("${ai.ark.base-url:https://ark.cn-beijing.volces.com/api/v3}")
    private String baseUrl;

    @Value("${ai.ark.model:doubao-1-5-pro-32k-250115}")
    private String defaultModel;

    @Value("${ai.ark.default-system-prompt-file:}")
    private String defaultSystemPromptFile;

    private ArkService arkService;

    private String defaultSystemPrompt;

    /**
     * 初始化ArkService
     */
    @PostConstruct
    public void init()
    {
        // 加载系统提示词
        loadSystemPrompt();

        ConnectionPool connectionPool = new ConnectionPool(5, 1, TimeUnit.SECONDS);
        Dispatcher dispatcher = new Dispatcher();

        arkService = ArkService.builder()
                .dispatcher(dispatcher)
                .connectionPool(connectionPool)
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .build();

        log.info("ArkService initialized successfully with model: {}", defaultModel);
        log.info("System prompt loaded: {} characters", defaultSystemPrompt != null ? defaultSystemPrompt.length() : 0);
    }

    /**
     * 从文件加载系统提示词
     */
    private void loadSystemPrompt()
    {
        if (StringUtils.hasText(defaultSystemPromptFile))
        {
            try
            {
                ClassPathResource resource = new ClassPathResource(defaultSystemPromptFile);
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)))
                {
                    defaultSystemPrompt = reader.lines().collect(Collectors.joining("\n"));
                    log.info("System prompt loaded from file: {}", defaultSystemPromptFile);
                }
            }
            catch (Exception e)
            {
                log.error("Failed to load system prompt from file: {}, using default", defaultSystemPromptFile, e);
                defaultSystemPrompt = "你是人工智能助手.";
            }
        }
        else
        {
            defaultSystemPrompt = "你是人工智能助手.";
            log.info("No system prompt file configured, using default prompt");
        }
    }

    /**
     * 销毁资源
     */
    @PreDestroy
    public void destroy()
    {
        if (arkService != null)
        {
            arkService.shutdownExecutor();
            log.info("ArkService shutdown successfully");
        }
    }

    /**
     * 发送聊天请求
     * 
     * @param request 聊天请求
     * @return 聊天响应
     */
    public ChatResponse chat(ChatRequest request)
    {
        try
        {
            // 构建消息列表
            List<ChatMessage> messages = buildMessages(request);

            // 确定使用的模型
            String model = request.getModel() != null ? request.getModel() : defaultModel;

            // 构建请求
            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model(model)
                    .messages(messages)
                    .build();

            // 调用API
            StringBuilder responseContent = new StringBuilder();
            arkService.createChatCompletion(chatCompletionRequest)
                    .getChoices()
                    .forEach(choice -> responseContent.append(choice.getMessage().getContent()));

            // 构建响应
            ChatResponse response = new ChatResponse();
            response.setContent(responseContent.toString());
            response.setModel(model);

            return response;
        }
        catch (Exception e)
        {
            log.error("AI chat error: ", e);
            throw new RuntimeException("AI聊天服务调用失败: " + e.getMessage());
        }
    }

    /**
     * 构建消息列表
     */
    private List<ChatMessage> buildMessages(ChatRequest request)
    {
        List<ChatMessage> messages = new ArrayList<>();

        // 添加系统提示词
        String systemPrompt = request.getSystemPrompt() != null ? 
                request.getSystemPrompt() : defaultSystemPrompt;
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.SYSTEM)
                .content(systemPrompt)
                .build());

        // 添加历史消息
        if (request.getHistory() != null && !request.getHistory().isEmpty())
        {
            for (ChatHistoryMessage historyMsg : request.getHistory())
            {
                ChatMessageRole role = "user".equals(historyMsg.getRole()) ? 
                        ChatMessageRole.USER : ChatMessageRole.ASSISTANT;
                messages.add(ChatMessage.builder()
                        .role(role)
                        .content(historyMsg.getContent())
                        .build());
            }
        }

        // 添加当前用户消息
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(request.getMessage())
                .build());

        return messages;
    }
}

