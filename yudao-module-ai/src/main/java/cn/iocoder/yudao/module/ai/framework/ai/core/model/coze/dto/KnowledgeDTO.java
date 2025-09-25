package cn.iocoder.yudao.module.ai.framework.ai.core.model.coze.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ywc
 * @date 2025 年 09 月 25 日 14:18
 */
@NoArgsConstructor
@Data
public class KnowledgeDTO {
    private Long documentId;
    private String documentName;
    private String documentUrl;
    private String output;
    private Long sliceId;
    private double score;
}
