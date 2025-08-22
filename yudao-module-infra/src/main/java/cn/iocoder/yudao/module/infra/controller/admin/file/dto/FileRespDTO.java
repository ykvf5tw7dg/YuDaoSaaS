package cn.iocoder.yudao.module.infra.controller.admin.file.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 文件 DTO, 不返回 content 字段，太大
 *
 * @author 芋道源码
 */
@Data
public class FileRespDTO {

    /**
     * 文件编号
     */
    private Long id;

    /**
     * 配置编号
     */
    private Long configId;

    /**
     * 文件路径
     */
    private String path;

    /**
     * 文件名
     */
    private String name;

    /**
     * 文件 URL
     * <p>
     * 注意：该字段不返回 content 字段，太大，所以不在这里返回。
     */
    private String url;
    /**
     * 文件类型
     */
    private String type;

    /**
     * 文件大小
     */
    private Integer size;


    private String sizeStr;

    /**
     * 备注
     */
    private String remark;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    /**
     * 业务主键
     */
    private String fileKey;
}
