package cn.iocoder.yudao.module.infra.controller.admin.file.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

/**
 * @author turbo
 * @version 1.0
 * @date 2025/8/18 9:58
 */
@Data
@AllArgsConstructor
public class UploadProgress {
    /**
     * 文件业务标识，系统生成
     */
    private String fileKey;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 文件大小
     */
    private Integer fileSize;
    /**
     * 已上传的分片编号
     */
    private Set<Integer> uploadedParts;
    /**
     * 是否所有分片已上传完成
     */
    private boolean completable;
}
