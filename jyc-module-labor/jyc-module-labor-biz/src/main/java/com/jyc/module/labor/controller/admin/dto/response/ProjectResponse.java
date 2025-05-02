package com.jyc.module.labor.controller.admin.dto.response;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.infra.enums.DictTypeConstants;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "管理后台 - 项目 Response VO")
@Data
@ToString(callSuper = true)
@ExcelIgnoreUnannotated
public class ProjectResponse {
    @Schema(description = "编号，主键自增", requiredMode = Schema.RequiredMode.REQUIRED, example = "10969")
    @ExcelProperty("编号")
    private Long id;

    /**
     * 项目编号
     */
    private String num;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "xxx项目")
    @ExcelProperty("项目名称")
    private String name;

    /**
     * 项目类型
     * 对应字典 {@link com.jyc.module.pms.enums.DictTypeConstants#PMS_PROJECT_TYPE}
     */
    @Schema(description = "项目类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @ExcelProperty(value = "项目类型", converter = DictConvert.class)
    @DictFormat(com.jyc.module.pms.enums.DictTypeConstants.PMS_PROJECT_TYPE)
    private String type;

    @Schema(description = "客户编号")
    @ExcelProperty("客户编号")
    private Long customerId;

    @Schema(description = "客户名称")
    @ExcelProperty("客户名称")
    private String customer;

    @Schema(description = "项目状态")
    @ExcelProperty("项目状态")
    private String status;

    @Schema(description = "项目预计启动日期")
    @ExcelProperty("项目预计启动日期")
    private Date estBeginDate;

    @Schema(description = "项目实际启动日期")
    @ExcelProperty("项目实际启动日期")
    private Date actBeginDate;

    @Schema(description = "项目预计结项日期")
    @ExcelProperty("项目预计结项日期")
    private Date estEndDate;

    @Schema(description = "项目实际结项日期")
    @ExcelProperty("项目实际结项日期")
    private Date actEndDate;

    @Schema(description = "预估项目收入")
    @ExcelProperty("预估项目收入")
    private BigDecimal estAmount;

    @Schema(description = "预估项目费用")
    @ExcelProperty("预估项目费用")
    private BigDecimal estFee;

    @Schema(description = "项目负责人")
    @ExcelProperty("项目负责人")
    private Long leaderId;

    @Schema(description = "项目负责人")
    @ExcelProperty("项目负责人")
    private String leaderName;
    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String leaderDeptName;

    @Schema(description = "PD")
    @ExcelProperty("PD")
    private Long pdId;

    @Schema(description = "PM")
    @ExcelProperty("PM")
    private Long pmId;

    @Schema(description = "BD")
    @ExcelProperty("BD")
    private Long bdId;

    @Schema(description = "专家支持")
    @ExcelProperty("专家支持")
    private Long expertId;

    @Schema(description = "项目简介")
    @ExcelProperty("项目简介")
    private String description;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;
    @Schema(description = "创建人名字")
    @ExcelProperty("创建人名字")
    private String creatorName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

}
