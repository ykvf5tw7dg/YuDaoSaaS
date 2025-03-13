package cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo;

import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 订单接口记录新增/修改 Request VO")
@Data
public class SuperiorApiLogSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27386")
    private Long id = SnowflakeId.generate();

    @Schema(description = "上游接口ID", example = "3797")
    private Long haokaSuperiorApiId;

    @Schema(description = "订单ID", example = "32388")
    private Long haokaOrderId;

    @Schema(description = "产品ID", example = "17935")
    private Long haokaProductId;

    @Schema(description = "请求时间")
    private LocalDateTime time = LocalDateTime.now();

    @Schema(description = "接口类型:提单1/查单2/回调3", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "接口类型:提单1/查单2/回调3不能为空")
    private Integer apiType;

    @Schema(description = "URl", example = "https://www.iocoder.cn")
    private String url = "";

    @Schema(description = "参数")
    private String param = "";

    @Schema(description = "响应")
    private String response = "";

    @Schema(description = "成功")
    private Boolean success;

    @Schema(description = "备注")
    private String innerNote = "";

    @Schema(description = "错误")
    private String errorInfo = "";

    @Schema(description = "部门ID", example = "25249")
    private Long deptId;

    public void setParam(String param) {

        this.param = this.param +"\n "+ param;
    }

    public void setResponse(String response) {
        this.response = this.response +"\n "+ response;
    }

    public void setInnerNote(String innerNote) {
        this.innerNote = this.innerNote + innerNote;
    }

    public void setErrorInfo(String errorInfo) {
        this.errorInfo = this.errorInfo + errorInfo;
    }
}
