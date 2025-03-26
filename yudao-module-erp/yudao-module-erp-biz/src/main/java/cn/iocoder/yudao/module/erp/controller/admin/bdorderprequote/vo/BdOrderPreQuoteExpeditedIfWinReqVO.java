package cn.iocoder.yudao.module.erp.controller.admin.bdorderprequote.vo;

import cn.iocoder.yudao.module.erp.dal.dataobject.bdorderprequote.OrderFileDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - erp商务预报价加急中标 Request VO")
@Data
public class BdOrderPreQuoteExpeditedIfWinReqVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28801")
    @NotBlank(message = "报价单号不能为空")
    private String orderId;

    @Schema(description = "加急")
    private Boolean expedited;

    @Schema(description = "中标状态")
    private Boolean ifWin;


}