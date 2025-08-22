package cn.iocoder.yudao.module.infra.framework.file.core.client.minio;

import cn.iocoder.yudao.module.infra.framework.file.core.client.FileClientConfig;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

/**
 * S3 文件客户端的配置类
 *
 * @author 芋道源码
 */
@Data
public class MinioFileClientConfig implements FileClientConfig {

    /**
     * 节点地址
     */
    @NotEmpty(message = "MinIO endpoint 不能为空")
    @URL(message = "MinIO endpoint 必须是 URL 格式")
    private String endpoint;
    /**
     * 自定义域名
     */
    private String domain;
    /**
     * 存储桶
     */
    @NotEmpty(message = "MinIO bucket 不能为空")
    private String bucket;
    /**
     * 访问密钥
     */
    @NotEmpty(message = "MinIO accessKey 不能为空")
    private String accessKey;
    /**
     * 访问密钥
     */
    @NotEmpty(message = "MinIO accessSecret 不能为空")
    private String accessSecret;
    /**
     * 是否启用路径风格访问
     * <p>
     * MinIO 专用配置项
     */
    @NotNull(message = "MinIO pathStyleAccess 不能为空")
    private Boolean enablePathStyleAccess;

}
