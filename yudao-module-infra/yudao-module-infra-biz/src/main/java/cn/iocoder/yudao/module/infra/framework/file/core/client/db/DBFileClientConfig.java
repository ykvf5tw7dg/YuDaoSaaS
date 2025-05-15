package cn.iocoder.yudao.module.infra.framework.file.core.client.db;

import cn.iocoder.yudao.module.infra.framework.file.core.client.FileClientConfig;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 基于 DB 存储的文件客户端的配置类
 *
 * @author 芋道源码
 */
@Data
public class DBFileClientConfig implements FileClientConfig {

    @NotNull(message = "是否使用相对路径不能为空")
    private Boolean useRelativePath = false;


    private String relativePathPrefix = "/file";

    /**
     * 自定义域名
     */
    // TODO 王祁 20250515 这里看如何做校验？当useRelativePath为true时，只校验relativePath，否则只校验domain，还是说在前端做
    // @NotEmpty(message = "domain 不能为空")
    // @URL(message = "domain 必须是 URL 格式")
    private String domain;

}
