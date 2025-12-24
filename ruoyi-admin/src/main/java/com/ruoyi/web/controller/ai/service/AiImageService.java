package com.ruoyi.web.controller.ai.service;

import com.ruoyi.web.controller.ai.domain.ImageGenerationRequest;
import com.ruoyi.web.controller.ai.domain.ImageGenerationResponse;
import com.volcengine.ark.runtime.model.images.generation.GenerateImagesRequest;
import com.volcengine.ark.runtime.model.images.generation.ImagesResponse;
import com.volcengine.ark.runtime.service.ArkService;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * AI图片生成服务
 * 
 * @author ruoyi
 */
@Service
public class AiImageService
{
    private static final Logger log = LoggerFactory.getLogger(AiImageService.class);

    @Value("${ai.ark.api-key:bb9a436e-5d55-4968-91c1-3b2eca8c9ef8}")
    private String apiKey;

    @Value("${ai.ark.base-url:https://ark.cn-beijing.volces.com/api/v3}")
    private String baseUrl;

    @Value("${ai.ark.image.model:doubao-seedream-4-5-251128}")
    private String defaultModel;

    @Value("${ai.ark.image.size:2K}")
    private String defaultSize;

    @Value("${ai.ark.image.watermark:true}")
    private Boolean defaultWatermark;

    private ArkService arkService;

    /**
     * 初始化ArkService
     */
    @PostConstruct
    public void init()
    {
        ConnectionPool connectionPool = new ConnectionPool(5, 1, TimeUnit.SECONDS);
        Dispatcher dispatcher = new Dispatcher();
        
        arkService = ArkService.builder()
                .dispatcher(dispatcher)
                .connectionPool(connectionPool)
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .build();
        
        log.info("ArkService for image generation initialized successfully with model: {}", defaultModel);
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
            log.info("ArkService for image generation shutdown successfully");
        }
    }

    /**
     * 生成图片
     * 
     * @param request 图片生成请求
     * @return 图片生成响应
     */
    public ImageGenerationResponse generateImage(ImageGenerationRequest request)
    {
        try
        {
            // 确定使用的参数
            String model = request.getModel() != null ? request.getModel() : defaultModel;
            String size = request.getSize() != null ? request.getSize() : defaultSize;
            Boolean watermark = request.getWatermark() != null ? request.getWatermark() : defaultWatermark;
            String responseFormat = request.getResponseFormat() != null ? request.getResponseFormat() : "url";
            Boolean stream = request.getStream() != null ? request.getStream() : false;
            String sequential = request.getSequentialImageGeneration() != null ? 
                    request.getSequentialImageGeneration() : "disabled";

            // 构建请求
            String format = "base64".equalsIgnoreCase(responseFormat) ? "b64_json" : "url";

            GenerateImagesRequest generateRequest = GenerateImagesRequest.builder()
                    .model(model)
                    .prompt(request.getPrompt())
                    .size(size)
                    .watermark(watermark)
                    .stream(stream)
                    .sequentialImageGeneration(sequential)
                    .responseFormat(format)
                    .build();

            // 调用API
            ImagesResponse imagesResponse = arkService.generateImages(generateRequest);

            // 提取图片URL或Base64数据
            List<String> images;
            if ("base64".equalsIgnoreCase(responseFormat))
            {
                images = imagesResponse.getData().stream()
                        .map(data -> data.getB64Json())
                        .collect(Collectors.toList());
            }
            else
            {
                images = imagesResponse.getData().stream()
                        .map(data -> data.getUrl())
                        .collect(Collectors.toList());
            }

            // 构建响应
            ImageGenerationResponse response = new ImageGenerationResponse();
            response.setImages(images);
            response.setModel(model);
            response.setSize(size);
            response.setFormat(responseFormat);

            return response;
        }
        catch (Exception e)
        {
            log.error("AI image generation error: ", e);
            throw new RuntimeException("AI图片生成服务调用失败: " + e.getMessage());
        }
    }
}

