package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.hrm.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工档案 Excel 导入 VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ExcelIgnoreUnannotated
public class HrmEmployeeImportExcelVO {

    @ExcelProperty("员工姓名")
    @Schema(description = "员工姓名")
    private String name;

    @ExcelProperty("工号")
    @Schema(description = "工号")
    private String jobNumber;

    @ExcelProperty("手机号")
    @Schema(description = "手机号")
    private String mobile;

    @ExcelProperty("部门编号")
    @Schema(description = "部门编号")
    private Long deptId;

    @ExcelProperty("职位名称")
    @Schema(description = "职位名称")
    private String postName;

    @ExcelProperty("岗位职级")
    @Schema(description = "岗位职级")
    private String postLevel;

    @ExcelProperty(value = "入职状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_EMPLOYEE_ENTRY_STATUS)
    @Schema(description = "入职状态")
    private Integer entryStatus;

    @ExcelProperty(value = "员工状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_EMPLOYEE_STATUS)
    @Schema(description = "员工状态")
    private Integer status;

    @ExcelProperty(value = "聘用形式", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_EMPLOYEE_TYPE)
    @Schema(description = "聘用形式")
    private Integer type;

    @ExcelProperty("入职日期")
    @Schema(description = "入职日期")
    private LocalDate entryDate;

    @ExcelProperty("试用期（月）")
    @Schema(description = "试用期（月）")
    private Integer probation;

    @ExcelProperty("转正日期")
    @Schema(description = "转正日期")
    private LocalDate regularDate;

    @ExcelProperty("离职时间")
    @Schema(description = "离职时间")
    private LocalDateTime leaveDate;

    @ExcelProperty("工作城市")
    @Schema(description = "工作城市")
    private String workCity;

    @ExcelProperty("工作地点")
    @Schema(description = "工作地点")
    private String workAddress;

    @ExcelProperty("工作详细地址")
    @Schema(description = "工作详细地址")
    private String workDetailAddress;

    @ExcelProperty("绑定用户编号")
    @Schema(description = "绑定用户编号")
    private Long userId;

    @ExcelProperty("备注")
    @Schema(description = "备注")
    private String remark;

}
