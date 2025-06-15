package cn.iocoder.yudao.module.infra.framework.file.core.client.ftp;

import cn.iocoder.yudao.module.infra.framework.file.core.client.FileClientConfig;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

/**
 * Ftp 文件客户端的配置类
 *
 * @author 芋道源码
 */
@Data
public class FtpFileClientConfig implements FileClientConfig {

    /**
     * 基础路径
     */
    @NotEmpty(message = "基础路径不能为空")
    private String basePath;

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

    /**
     * 主机地址
     */
    @NotEmpty(message = "host 不能为空")
    private String host;
    /**
     * 主机端口
     */
    @NotNull(message = "port 不能为空")
    private Integer port;
    /**
     * 用户名
     */
    @NotEmpty(message = "用户名不能为空")
    private String username;
    /**
     * 密码
     */
    @NotEmpty(message = "密码不能为空")
    private String password;
    /**
     * 连接模式
     *
     * 使用 {@link  cn.hutool.extra.ftp.FtpMode} 对应的字符串
     */
    @NotEmpty(message = "连接模式不能为空")
    private String mode;

}
