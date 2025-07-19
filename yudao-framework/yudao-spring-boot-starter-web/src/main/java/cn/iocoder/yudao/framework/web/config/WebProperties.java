package cn.iocoder.yudao.framework.web.config;

import cn.iocoder.yudao.framework.web.core.version.ApiVersionPathType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@ConfigurationProperties(prefix = "yudao.web")
@Validated
@Data
public class WebProperties {

    @NotNull(message = "APP API 不能为空")
    private Api appApi = new Api("/app-api", "**.controller.app.**");
    @NotNull(message = "Admin API 不能为空")
    private Api adminApi = new Api("/admin-api", "**.controller.admin.**");

    @NotNull(message = "Admin UI 不能为空")
    private Ui adminUi;

    @NotNull(message = "apiVersion 不能为空")
    private ApiVersion  apiVersion = new ApiVersion(false, new ApiVersion.GlobalApiVersion(false, ApiVersionPathType.STATIC, cn.iocoder.yudao.framework.web.core.version.ApiVersion.DEFAULT_API_VERSION));


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Valid
    public static class Api {

        /**
         * API 前缀，实现所有 Controller 提供的 RESTFul API 的统一前缀
         *
         *
         * 意义：通过该前缀，避免 Swagger、Actuator 意外通过 Nginx 暴露出来给外部，带来安全性问题
         *      这样，Nginx 只需要配置转发到 /api/* 的所有接口即可。
         *
         * @see YudaoWebAutoConfiguration#configurePathMatch(PathMatchConfigurer)
         */
        @NotEmpty(message = "API 前缀不能为空")
        private String prefix;

        /**
         * Controller 所在包的 Ant 路径规则
         *
         * 主要目的是，给该 Controller 设置指定的 {@link #prefix}
         */
        @NotEmpty(message = "Controller 所在包不能为空")
        private String controller;

    }

    @Data
    @Valid
    public static class Ui {

        /**
         * 访问地址
         */
        private String url;

    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Valid
    public static class ApiVersion {
        /**
         * 是否开启版本号
         */
        private boolean enable;
        /**
         * 全局配置添加ApiVersion, 无需注解，自动添加版本号，默认为v1
         */
        private GlobalApiVersion global;

        @Data
        @AllArgsConstructor
        @NoArgsConstructor
        @Valid
        public static class GlobalApiVersion {
            /**
             * 是否开始全局版本控制
             */
            private boolean enable;
            /**
             * 默认版本控制路径类型 PATH_VARIABLE 路径参数 STATIC 静态字符串
             */
            private ApiVersionPathType defaultApiVersionPathType;
            /**
             * 默认版本号 1
             */
            private String defaultApiVersion;
        }
    }

}
