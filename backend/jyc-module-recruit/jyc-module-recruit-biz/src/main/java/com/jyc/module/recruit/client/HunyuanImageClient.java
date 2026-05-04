package com.jyc.module.recruit.client;

import com.jyc.module.recruit.config.ImageGenerationProperties;
import com.jyc.module.recruit.service.OssService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 腾讯混元图片生成客户端
 * 当前版本：暂不支持（SDK版本不兼容）
 * TODO: 后续可使用 WebClient + 腾讯云签名算法实现
 */
@Slf4j
@Component
public class HunyuanImageClient {

    @Resource
    private ImageGenerationProperties imageGenerationProperties;

    @Resource
    private OssService ossService;

    /**
     * 生成图片
     *
     * @param prompt 提示词
     * @return 图片OSS URL
     */
    public String generateImage(String prompt) {
        return generateImage(prompt, null, null);
    }

    /**
     * 生成图片（带自定义参数）
     *
     * @param prompt    提示词
     * @param resolution 图片分辨率（可选）
     * @param style     绘画风格（可选）
     * @return 图片OSS URL
     */
    public String generateImage(String prompt, String resolution, String style) {
        log.warn("腾讯混元图片生成暂未实现 - 当前SDK版本不兼容，建议使用阿里万象(provider=wan)");
        
        // 暂不支持，返回提示信息
        throw new RuntimeException("腾讯混元图片生成暂未实现，请使用阿里万象(provider=wan)或等待后续版本支持");

        // TODO: 后续实现方案
        // 1. 使用 WebClient 调用腾讯云 API
        // 2. 实现腾讯云签名算法（TC3-HMAC-SHA256）
        // 3. 提交 SubmitHunyuanImageJob 任务
        // 4. 轮询 QueryHunyuanImageJob 查询结果
    }
}