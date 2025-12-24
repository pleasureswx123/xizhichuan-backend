package com.ruoyi.web.controller.ai;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.web.controller.ai.domain.ChatRequest;
import com.ruoyi.web.controller.ai.domain.ChatResponse;
import com.ruoyi.web.controller.ai.service.AiChatService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * AI聊天接口
 * 
 * @author ruoyi
 */
@Api(tags = "AI聊天接口")
@RestController
@RequestMapping("/ai/chat")
public class AiChatController extends BaseController
{
    @Autowired
    private AiChatService aiChatService;

    /**
     * AI聊天接口
     * 
     * @param request 聊天请求
     * @return AI回复
     */
    @ApiOperation("AI聊天")
    @PostMapping("/send")
    public AjaxResult chat(@Validated @RequestBody ChatRequest request)
    {
        try
        {
            logger.info("收到AI聊天请求: {}", request);
            ChatResponse response = aiChatService.chat(request);
            logger.info("AI聊天响应: {}", response);
            return success(response);
        }
        catch (Exception e)
        {
            logger.error("AI聊天失败", e);
            return error("AI聊天失败: " + e.getMessage());
        }
    }

    /**
     * 简单聊天接口（只需要传消息内容）
     * 
     * @param message 消息内容
     * @return AI回复
     */
    @ApiOperation("简单聊天")
    @GetMapping("/simple")
    public AjaxResult simpleChat(@RequestParam String message)
    {
        try
        {
            ChatRequest request = new ChatRequest();
            request.setMessage(message);
            
            ChatResponse response = aiChatService.chat(request);
            return success(response);
        }
        catch (Exception e)
        {
            logger.error("AI聊天失败", e);
            return error("AI聊天失败: " + e.getMessage());
        }
    }

    /**
     * 健康检查接口
     * 
     * @return 服务状态
     */
    @ApiOperation("健康检查")
    @GetMapping("/health")
    public AjaxResult health()
    {
        return success("AI聊天服务运行正常");
    }
}

