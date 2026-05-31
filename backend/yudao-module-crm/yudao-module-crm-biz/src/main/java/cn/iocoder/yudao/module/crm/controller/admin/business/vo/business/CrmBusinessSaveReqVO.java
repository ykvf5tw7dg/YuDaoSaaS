package cn.iocoder.yudao.module.crm.controller.admin.business.vo.business;

import cn.iocoder.yudao.module.crm.framework.operatelog.core.CrmCustomerParseFunction;
import cn.iocoder.yudao.module.crm.framework.operatelog.core.SysAdminUserParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - CRM 商机创建/更新 Request VO")
@Data
public class CrmBusinessSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32129")
    private Long id;

    @Schema(description = "商机名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @DiffLogField(name = "商机名称")
    @NotNull(message = "商机名称不能为空")
    private String name;

    @Schema(description = "客户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10299")
    @DiffLogField(name = "客户", function = CrmCustomerParseFunction.NAME)
    @NotNull(message = "客户不能为空")
    private Long customerId;

    @Schema(description = "下次联系时间")
    @DiffLogField(name = "下次联系时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime contactNextTime;

    @Schema(description = "负责人用户编号", example = "14334")
    @NotNull(message = "负责人不能为空")
    @DiffLogField(name = "负责人", function = SysAdminUserParseFunction.NAME)
    private Long ownerUserId;

    @Schema(description = "商机状态组编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25714")
    @DiffLogField(name = "商机状态组")
    @NotNull(message = "商机状态组不能为空")
    private Long statusTypeId;

    @Schema(description = "预计成交日期")
    @DiffLogField(name = "预计成交日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime dealTime;

    @Schema(description = "整单折扣", requiredMode = Schema.RequiredMode.REQUIRED, example = "55.00")
    @DiffLogField(name = "整单折扣")
    @NotNull(message = "整单折扣不能为空")
    private BigDecimal discountPercent;

    @Schema(description = "备注", example = "随便")
    @DiffLogField(name = "备注")
    private String remark;

    @Schema(description = "联系人编号", example = "110")
    private Long contactId; // 使用场景，在【联系人详情】添加商机时，如果需要关联两者，需要传递 contactId 字段

    @Schema(description = "产品列表")
    private List<BusinessProduct> products;

    @Schema(description = "产品列表")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BusinessProduct {

        @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20529")
        @NotNull(message = "产品编号不能为空")
        private Long productId;

        @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        @NotNull(message = "产品单价不能为空")
        private BigDecimal productPrice;

        @Schema(description = "商机价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        @NotNull(message = "商机价格不能为空")
        private BigDecimal businessPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "8911")
        @NotNull(message = "产品数量不能为空")
        private Integer count;

    }

    // ========== 多服务类型字段 ==========

    @Schema(description = "服务类型：1-招聘 2-HR驻场 3-协助运营 4-人力外包", example = "1")
    private Integer serviceType;

    // ========== 招聘服务字段 ==========

    @Schema(description = "岗位名称", example = "Java开发工程师")
    private String positionName;

    @Schema(description = "岗位类型", example = "1")
    private Integer positionType;

    @Schema(description = "薪资范围", example = "15k-25k")
    private String salaryRange;

    @Schema(description = "岗位要求", example = "3年以上Java开发经验")
    private String requirement;

    @Schema(description = "招聘人数", example = "5")
    private Integer hiringCount;

    @Schema(description = "紧急程度：1-低 2-中 3-高 4-紧急", example = "2")
    private Integer urgencyLevel;

    // ========== HR驻场服务字段 ==========

    @Schema(description = "驻场人数", example = "3")
    private Integer onsiteStaffCount;

    @Schema(description = "驻场岗位", example = "人事专员")
    private String onsitePosition;

    @Schema(description = "驻场要求", example = "熟悉人力资源管理系统")
    private String onsiteRequirement;

    // ========== 协助运营服务字段 ==========

    @Schema(description = "服务开始日期", example = "2024-01-01")
    private LocalDate serviceStartDate;

    @Schema(description = "服务结束日期", example = "2024-12-31")
    private LocalDate serviceEndDate;

    @Schema(description = "服务内容", example = "协助企业进行人力资源管理优化")
    private String serviceContent;

    @Schema(description = "交付物", example = "人力资源管理优化报告")
    private String deliverables;

    // ========== 人力外包服务字段 ==========

    @Schema(description = "外包人数", example = "10")
    private Integer outsourceCount;

    @Schema(description = "外包岗位类型", example = "技术外包")
    private String outsourcePositionType;

    // ========== 公共字段 ==========

    @Schema(description = "相关动态", example = "客户表示近期有扩招计划")
    private String news;

}
