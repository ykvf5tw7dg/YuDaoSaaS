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


    private String orderId;

    /**
     * 文件单据类型
     *
     * 枚举 {@link TODO erp_file_order_type 对应的类}
     */

    private Long fileTypeId;

}
