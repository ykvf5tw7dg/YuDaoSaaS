package cn.iocoder.yudao.module.ai.service.websearch.vo;

import lombok.Data;

/**
 * AI 搜索结果
 */
@Data
public class AiWebSearchRespVO {

    /**
     * 标题
     */
    private String title;
    /**
     * URL
     */
    private String url;
    /**
     * 摘要
     */
    private String snippet;
    /**
     * 网站内容
     */
    private String content;

}