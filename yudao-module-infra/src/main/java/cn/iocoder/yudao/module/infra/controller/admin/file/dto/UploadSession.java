package cn.iocoder.yudao.module.infra.controller.admin.file.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author turbo
 * @version 1.0
 * @date 2025/8/16 13:50
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadSession implements Serializable {

    /**
     * 文件业务标识，系统生成
     */
    private String fileKey;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 文件路径
     */
    private String filePath;
    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 文件大小
     */
    private Integer fileSize;
    /**
     * 文件md5值
     */
    private String md5;
    /**
     * 文件扩展名
     */
    private String ext;
}
