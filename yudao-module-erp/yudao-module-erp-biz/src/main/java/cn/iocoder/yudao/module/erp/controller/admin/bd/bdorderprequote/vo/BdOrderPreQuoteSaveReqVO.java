package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;

@Schema(description = "管理后台 - erp商务预报价新增/修改 Request VO")
@Data
public class  BdOrderPreQuoteSaveReqVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28801")
    private String orderId;

    @Schema(description = "供应商id", example = "5584")
    private Long supplierId;

    @Schema(description = "工单状态", example = "16257")
    private Long orderStatusId;

    @Schema(description = "分配时间")
    private LocalDateTime fpTime;

    @Schema(description = "接单时间")
    private LocalDateTime pickOrderTime;

    @Schema(description = "开始报价时间")
    private LocalDateTime startPriceTime;

    @Schema(description = "最晚报价时间")
    private LocalDateTime needEndTime;

    @Schema(description = "结束报价时间")
    private LocalDateTime endPriceTime;

    @Schema(description = "关单时间")
    private LocalDateTime closeOrderTime;

    @Schema(description = "取消工单原因", example = "你猜")
    private String cancelRemark;

    @Schema(description = "报价者备注", example = "你猜")
    private String priceUserRemark;

    @Schema(description = "派单者id", example = "13052")
    private Long dispUserId;

    @Schema(description = "接单者id", example = "19929")
    private Long pickUserId;

    @Schema(description = "报价者id", example = "15098")
    private Long priceUserId;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "加急")
    private Boolean expedited;

    @Schema(description = "中标状态")
    private Boolean ifWin;

    @Schema(description = "Erp单据文件列表")
    private List<OrderFileDO> orderFiles;

}