package cn.iocoder.yudao.module.erp.controller.admin.orderfile.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
@Schema(description = "用户上传工单文件 Request VO")
@Data
public class ErpOrderFileReqVO {
    @Schema(description = "文件附件", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "文件附件不能为空")
    private MultipartFile file;

    @NotNull(message = "工单不能为空")
    private String orderId;

}
