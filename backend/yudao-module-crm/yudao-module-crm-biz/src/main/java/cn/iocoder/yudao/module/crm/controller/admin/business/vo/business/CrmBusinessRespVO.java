package cn.iocoder.yudao.module.crm.controller.admin.business.vo.business;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - CRM 商机 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CrmBusinessRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "32129")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "商机名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("商机名称")
    private String name;

    @Schema(description = "客户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10299")
    private Long customerId;
    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "跟进状态", requiredMode = Schema.RequiredMode.REQUIRED, example ="true")
    @ExcelProperty("跟进状态")
    private Boolean followUpStatus;

    @Schema(description = "最后跟进时间")
    @ExcelProperty("最后跟进时间")
    private LocalDateTime contactLastTime;

    @Schema(description = "下次联系时间")
    @ExcelProperty("下次联系时间")
    private LocalDateTime contactNextTime;

    @Schema(description = "负责人的用户编号", example = "25682")
    @ExcelProperty("负责人的用户编号")
    private Long ownerUserId;
    @Schema(description = "负责人名字", example = "25682")
    @ExcelProperty("负责人名字")
    private String ownerUserName;
    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String ownerUserDeptName;

    @Schema(description = "商机状态组编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25714")
    private Long statusTypeId;
    @Schema(description = "商机状组名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "进行中")
    @ExcelProperty("商机状态组")
    private String statusTypeName;

    @Schema(description = "商机状态编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "30320")
    private Long statusId;
    @Schema(description = "状态名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "跟进中")
    @ExcelProperty("商机状态")
    private String statusName;

    @Schema
    @ExcelProperty("结束状态")
    private Integer endStatus;

    @ExcelProperty("结束时的备注")
    private String endRemark;

    @Schema(description = "预计成交日期")
    @ExcelProperty("预计成交日期")
    private LocalDateTime dealTime;

    @Schema(description = "产品总金额", example = "12025")
    @ExcelProperty("产品总金额")
    private BigDecimal totalProductPrice;

    @Schema(description = "整单折扣")
    @ExcelProperty("整单折扣")
    private BigDecimal discountPercent;

    @Schema(description = "商机总金额", example = "12371")
    @ExcelProperty("商机总金额")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建人", example = "1024")
    @ExcelProperty("创建人")
    private String creator;
    @Schema(description = "创建人名字", example = "芋道源码")
    @ExcelProperty("创建人名字")
    private String creatorName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "产品列表")
    private List<Product> products;

    @Schema(description = "产品列表")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Product {

        @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "888")
        private Long id;

        @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20529")
        private Long productId;
        @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
        private String productName;
        @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "20529")
        private String productNo;
        @Schema(description = "产品单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
        private Integer productUnit;

        @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal productPrice;

        @Schema(description = "商机价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal businessPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "8911")
        private BigDecimal count;

        @Schema(description = "总计价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal totalPrice;

    }

    // ========== 多服务类型字段 ==========

    @Schema(description = "服务类型：1-招聘 2-HR驻场 3-协助运营 4-人力外包", example = "1")
    @ExcelProperty("服务类型")
    private Integer serviceType;

    // ========== 招聘服务字段 ==========

    @Schema(description = "岗位名称", example = "Java开发工程师")
    @ExcelProperty("岗位名称")
    private String positionName;

    @Schema(description = "岗位类型", example = "1")
    @ExcelProperty("岗位类型")
    private Integer positionType;

    @Schema(description = "薪资范围", example = "15k-25k")
    @ExcelProperty("薪资范围")
    private String salaryRange;

    @Schema(description = "岗位要求", example = "3年以上Java开发经验")
    @ExcelProperty("岗位要求")
    private String requirement;

    @Schema(description = "招聘人数", example = "5")
    @ExcelProperty("招聘人数")
    private Integer hiringCount;

    @Schema(description = "紧急程度：1-低 2-中 3-高 4-紧急", example = "2")
    @ExcelProperty("紧急程度")
    private Integer urgencyLevel;

    // ========== HR驻场服务字段 ==========

    @Schema(description = "驻场人数", example = "3")
    @ExcelProperty("驻场人数")
    private Integer onsiteStaffCount;

    @Schema(description = "驻场岗位", example = "人事专员")
    @ExcelProperty("驻场岗位")
    private String onsitePosition;

    @Schema(description = "驻场要求", example = "熟悉人力资源管理系统")
    @ExcelProperty("驻场要求")
    private String onsiteRequirement;

    // ========== 协助运营服务字段 ==========

    @Schema(description = "服务开始日期", example = "2024-01-01")
    @ExcelProperty("服务开始日期")
    private LocalDate serviceStartDate;

    @Schema(description = "服务结束日期", example = "2024-12-31")
    @ExcelProperty("服务结束日期")
    private LocalDate serviceEndDate;

    @Schema(description = "服务内容", example = "协助企业进行人力资源管理优化")
    @ExcelProperty("服务内容")
    private String serviceContent;

    @Schema(description = "交付物", example = "人力资源管理优化报告")
    @ExcelProperty("交付物")
    private String deliverables;

    // ========== 人力外包服务字段 ==========

    @Schema(description = "外包人数", example = "10")
    @ExcelProperty("外包人数")
    private Integer outsourceCount;

    @Schema(description = "外包岗位类型", example = "技术外包")
    @ExcelProperty("外包岗位类型")
    private String outsourcePositionType;

    // ========== 公共字段 ==========

    @Schema(description = "相关动态", example = "客户表示近期有扩招计划")
    @ExcelProperty("相关动态")
    private String news;

}
