package com.jyc.module.recruit.ocr.client;

import com.aliyun.ocr_api20210707.Client;
import com.aliyun.ocr_api20210707.models.RecognizeBasicRequest;
import com.aliyun.ocr_api20210707.models.RecognizeBasicResponse;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;
import com.jyc.module.recruit.ocr.enums.OcrChannelEnum;
import com.jyc.module.recruit.ocr.property.OcrProperties;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;

/**
 * 阿里云OCR客户端
 * 使用阿里云视觉智能开放平台 OCR API (ocr_api20210707 SDK)
 * API: RecognizeBasic - 通用文字识别
 *
 * 使用SDK的body参数直接传递图片二进制数据，无需OSS上传
 */
@Slf4j
public class AliyunOcrClient extends AbstractOcrClient {

    private final Client client;

    public AliyunOcrClient(OcrProperties.AliyunConfig config) throws Exception {
        // 创建阿里云OCR客户端
        Config clientConfig = new Config()
                .setAccessKeyId(config.getAccessKeyId())
                .setAccessKeySecret(config.getAccessKeySecret())
                .setEndpoint("ocr-api.cn-hangzhou.aliyuncs.com");
        this.client = new Client(clientConfig);
        log.info("阿里云OCR客户端初始化成功");
    }

    @Override
    public OcrResultDTO extractText(byte[] imageBytes) {
        try {
            log.info("阿里云OCR识别开始，图片大小: {} bytes", imageBytes.length);

            // 使用body参数直接传递图片二进制数据
            RecognizeBasicRequest request = new RecognizeBasicRequest()
                    .setBody(new ByteArrayInputStream(imageBytes));

            RuntimeOptions runtime = new RuntimeOptions();

            // 调用API
            RecognizeBasicResponse response = client.recognizeBasicWithOptions(request, runtime);

            // 解析结果
            if (response.getBody() == null) {
                log.warn("阿里云OCR返回空结果");
                return OcrResultDTO.success("");
            }

            // 提取文本内容 - getData() 返回JSON字符串
            String data = response.getBody().getData();
            if (data == null || data.isEmpty()) {
                log.warn("阿里云OCR返回的Data为空");
                return OcrResultDTO.success("");
            }

            // 从JSON中提取content字段
            String content = extractContentFromJson(data);

            log.info("阿里云OCR识别完成，提取文本长度: {}", content.length());
            return OcrResultDTO.success(content);

        } catch (com.aliyun.tea.TeaException e) {
            log.error("阿里云OCR API错误: {}", e.getMessage());
            if (e.getData() != null && e.getData().get("Recommend") != null) {
                log.error("诊断地址: {}", e.getData().get("Recommend"));
            }
            return OcrResultDTO.fail("阿里云OCR API错误: " + e.getMessage());
        } catch (Exception e) {
            log.error("阿里云OCR识别异常: {}", e.getMessage(), e);
            return OcrResultDTO.fail("阿里云OCR识别异常: " + e.getMessage());
        }
    }

    /**
     * 从JSON响应中提取content字段
     */
    private String extractContentFromJson(String jsonData) {
        try {
            // 使用简单的JSON解析提取content字段
            int contentStart = jsonData.indexOf("\"content\":\"");
            if (contentStart == -1) {
                return jsonData; // 如果没有content字段，返回原始数据
            }
            contentStart += "\"content\":\"".length();
            int contentEnd = jsonData.indexOf("\"", contentStart);
            if (contentEnd == -1) {
                return jsonData;
            }
            return jsonData.substring(contentStart, contentEnd);
        } catch (Exception e) {
            log.warn("解析OCR JSON响应失败，返回原始数据: {}", e.getMessage());
            return jsonData;
        }
    }

    @Override
    public String getProviderCode() {
        return OcrChannelEnum.ALIYUN.getCode();
    }
}