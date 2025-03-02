package cn.iocoder.yudao.module.ai.service.websearch.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 搜索结果
 */
@Data
@Accessors(chain = true)
public class WebSearchRespVO {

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