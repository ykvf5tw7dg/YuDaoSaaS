package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工档案分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeePageReqVO extends PageParam {

    @Schema(description = "员工编号列表，用于导出选中", example = "1,2")
    private List<Long> ids;

    @Schema(description = "员工姓名或工号，模糊匹配", example = "张三")
    private String search;

    @Schema(description = "员工姓名，模糊匹配", example = "张")
    private String name;

    @Schema(description = "工号，模糊匹配", example = "HRM")
    private String jobNumber;

    @Schema(description = "手机号，模糊匹配", example = "156")
    private String mobile;

    @Schema(description = "部门编号", example = "100")
    private Long deptId;

    @Schema(description = "性别", example = "1")
    private Integer sex;

    @Schema(description = "入职日期范围")
    private LocalDate[] entryDate;

    @Schema(description = "职位名称，模糊匹配", example = "Java")
    private String postName;

    @Schema(description = "转正日期范围")
    private LocalDate[] regularDate;

    @Schema(description = "工作地点，模糊匹配", example = "西湖区")
    private String workAddress;

    @Schema(description = "招聘渠道编号", example = "10")
    private Long channelId;

    @Schema(description = "聘用形式", example = "1")
    @InEnum(value = HrmEmployeeTypeEnum.class, message = "聘用形式必须是 {value}")
    private Integer type;

    @Schema(description = "入职状态", example = "1")
    @InEnum(value = HrmEmployeeEntryStatusEnum.class, message = "入职状态必须是 {value}")
    private Integer entryStatus;

    @Schema(description = "员工状态", example = "1")
    @InEnum(value = HrmEmployeeStatusEnum.class, message = "员工状态必须是 {value}")
    private Integer status;

    @Schema(description = "员工状态分类：1-8 员工状态，11 在职，12 全职，13 待入职，14 待离职，15 已离职", example = "12")
    @InEnum(value = HrmEmployeeStatusTabEnum.class, message = "员工状态分类必须是 {value}")
    private Integer statusCategory;

}
