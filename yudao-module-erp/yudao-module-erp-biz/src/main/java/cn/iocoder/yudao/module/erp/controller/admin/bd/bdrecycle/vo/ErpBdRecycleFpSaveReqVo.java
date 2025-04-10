package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - ERP 回收单分配 Request VO")
@Data
public class ErpBdRecycleFpSaveReqVo {
    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14231")
    @NotNull(message = "回收单id不能为空")
    private Long id;
    @Schema(description = "回收单编号")
    @NotNull(message = "回收单号不能为空")
    private String no;
    @Schema(description = "回收者", example = "25019")
    @NotNull(message = "回收人不能为空")
    private Long recycleUserId;

}
