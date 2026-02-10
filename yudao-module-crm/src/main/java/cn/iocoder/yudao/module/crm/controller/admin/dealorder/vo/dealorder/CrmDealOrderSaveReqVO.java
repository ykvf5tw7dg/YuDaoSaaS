package cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder;

import cn.iocoder.yudao.module.crm.framework.operatelog.core.CrmBusinessParseFunction;
import cn.iocoder.yudao.module.crm.framework.operatelog.core.CrmContactParseFunction;
import cn.iocoder.yudao.module.crm.framework.operatelog.core.CrmCustomerParseFunction;
import cn.iocoder.yudao.module.crm.framework.operatelog.core.SysAdminUserParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - CRM 成交订单创建/更新 Request VO")
@Data
public class CrmDealOrderSaveReqVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10430")
    private Long id;

    @Schema(description = "订单名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "年度续费订单")
    @DiffLogField(name = "订单名称")
    @NotNull(message = "订单名称不能为空")
    private String name;

    @Schema(description = "订单编号", example = "DD202401010001")
    @DiffLogField(name = "订单编号")
    private String no;

    @Schema(description = "客户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18336")
    @DiffLogField(name = "客户", function = CrmCustomerParseFunction.NAME)
    @NotNull(message = "客户编号不能为空")
    private Long customerId;

    @Schema(description = "商机编号", example = "10864")
    @DiffLogField(name = "商机", function = CrmBusinessParseFunction.NAME)
    private Long businessId;

    @Schema(description = "联系人编号", example = "10864")
    @DiffLogField(name = "联系人", function = CrmContactParseFunction.NAME)
    private Long contactId;

    @Schema(description = "负责人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17144")
    @DiffLogField(name = "负责人", function = SysAdminUserParseFunction.NAME)
    @NotNull(message = "负责人不能为空")
    private Long ownerUserId;

    @Schema(description = "成交时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "成交时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @NotNull(message = "成交时间不能为空")
    private LocalDateTime orderTime;

    @Schema(description = "产品总金额", example = "19510")
    @DiffLogField(name = "产品总金额")
    private BigDecimal totalProductPrice;

    @Schema(description = "整单折扣", example = "90.00")
    @DiffLogField(name = "整单折扣")
    private BigDecimal discountPercent;

    @Schema(description = "成交金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "5617")
    @DiffLogField(name = "成交金额")
    @NotNull(message = "成交金额不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "本次成交包含续费与增购")
    @DiffLogField(name = "备注")
    private String remark;

}
