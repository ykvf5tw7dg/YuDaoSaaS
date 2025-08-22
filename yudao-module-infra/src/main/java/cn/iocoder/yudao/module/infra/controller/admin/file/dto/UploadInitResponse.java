package cn.iocoder.yudao.module.infra.controller.admin.file.dto;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author turbo
 * @version 1.0
 * @date 2025/8/16 13:48
 */
@Data
@AllArgsConstructor
public class UploadInitResponse {
    /**
     * 文件是否已经上传完 秒传应用
     */
    private boolean instantComplete;
    /**
     * 文件地址
     */
    private FileRespVO fileData;
    /**
     * 文件分片上传时的id
     */
    private String uploadId;

}