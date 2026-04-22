package com.jyc.module.recruit.ocr.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OCR识别结果DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OcrResultDTO {

    /**
     * 提取的文字内容
     */
    private String text;

    /**
     * PDF页数（仅PDF识别时有值）
     */
    private Integer pageCount;

    /**
     * 是否成功
     */
    private Boolean success;

    /**
     * 错误信息
     */
    private String errorMessage;

    /**
     * 创建成功结果
     */
    public static OcrResultDTO success(String text) {
        return OcrResultDTO.builder()
                .text(text)
                .success(true)
                .build();
    }

    /**
     * 创建成功结果（带页数）
     */
    public static OcrResultDTO success(String text, int pageCount) {
        return OcrResultDTO.builder()
                .text(text)
                .pageCount(pageCount)
                .success(true)
                .build();
    }

    /**
     * 创建失败结果
     */
    public static OcrResultDTO fail(String errorMessage) {
        return OcrResultDTO.builder()
                .success(false)
                .errorMessage(errorMessage)
                .build();
    }
}