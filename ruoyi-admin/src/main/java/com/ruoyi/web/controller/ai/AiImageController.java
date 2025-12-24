package com.ruoyi.web.controller.ai;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.web.controller.ai.domain.ImageGenerationRequest;
import com.ruoyi.web.controller.ai.domain.ImageGenerationResponse;
import com.ruoyi.web.controller.ai.service.AiImageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * AI图片生成接口
 * 
 * @author ruoyi
 */
@Api(tags = "AI图片生成接口")
@RestController
@RequestMapping("/ai/image")
public class AiImageController extends BaseController
{
    @Autowired
    private AiImageService aiImageService;

    /**
     * AI图片生成接口
     * 
     * @param request 图片生成请求
     * @return 生成的图片URL或Base64数据
     */
    @ApiOperation("AI图片生成")
    @PostMapping("/generate")
    public AjaxResult generateImage(@Validated @RequestBody ImageGenerationRequest request)
    {
        try
        {
            logger.info("收到AI图片生成请求: {}", request);
            ImageGenerationResponse response = aiImageService.generateImage(request);
            logger.info("AI图片生成响应: {}", response);
            return success(response);
        }
        catch (Exception e)
        {
            logger.error("AI图片生成失败", e);
            return error("AI图片生成失败: " + e.getMessage());
        }
    }

    /**
     * 简单图片生成接口（只需要传描述）
     * 
     * @param prompt 图片描述
     * @return 生成的图片URL
     */
    @ApiOperation("简单图片生成")
    @GetMapping("/simple")
    public AjaxResult simpleGenerate(@RequestParam String prompt)
    {
        try
        {
            ImageGenerationRequest request = new ImageGenerationRequest();
            request.setPrompt(prompt);
            
            ImageGenerationResponse response = aiImageService.generateImage(request);
            return success(response);
        }
        catch (Exception e)
        {
            logger.error("AI图片生成失败", e);
            return error("AI图片生成失败: " + e.getMessage());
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
        return success("AI图片生成服务运行正常");
    }
}

