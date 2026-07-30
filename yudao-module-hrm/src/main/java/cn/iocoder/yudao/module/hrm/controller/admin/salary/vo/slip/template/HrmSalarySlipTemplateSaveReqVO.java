package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.template;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 工资条模板新增/修改 Request VO")
@Data
public class HrmSalarySlipTemplateSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @NotBlank(message = "模板名称不能为空")
    @Schema(description = "模板名称")
    private String name;

    @Schema(description = "是否隐藏空值项")
    private Boolean hideEmpty;

    // TODO @AI：options；不要使用 List 结尾；
    @Valid
    @Schema(description = "选项列表")
    private List<HrmSalarySlipTemplateOptionVO> optionList;

}
