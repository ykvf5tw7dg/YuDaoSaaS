package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - ERP 回收单重量修改 Request VO")
@Data
public class ErpBdRecycleWeightSaveReqVo {
    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14231")
    @NotNull(message = "回收单id不能为空")
    private Long id;
    @Schema(description = "回收单编号")
    @NotNull(message = "回收单号不能为空")
    private String no;

    @Schema(description = "Erp单据文件列表")
    private List<OrderFileDO> orderFiles;

    @Schema(description = "到达仓库时间")
    private LocalDateTime arriveWarehouseTime;
    @Schema(description = "总重量，单位：kg", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @NotNull(message = "总重量，单位：kg不能为空")
    private BigDecimal totalWeight;
}
