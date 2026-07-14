package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import cn.iocoder.yudao.framework.common.validation.Mobile;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

// TODO @AI：不搞 basevo；
@Data
public class HrmRecruitCandidateBaseVO {

    @Schema(description = "候选人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotBlank(message = "候选人姓名不能为空")
    private String name;

    @Schema(description = "手机", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @NotBlank(message = "手机不能为空")
    @Mobile
    private String mobile;

    @Schema(description = "性别，字典 system_user_sex", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "性别不能为空")
    private Integer sex;

    @Schema(description = "年龄", example = "28")
    private Integer age;

    @Schema(description = "邮箱", example = "candidate@example.com")
    private String email;

    @Schema(description = "应聘职位编号", example = "1024")
    private Long postId;

    @Schema(description = "面试轮次", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "面试轮次不能为空")
    private Integer stageNumber;

    @Schema(description = "工作年限", example = "5")
    private Integer workTime;

    @Schema(description = "学历", requiredMode = Schema.RequiredMode.REQUIRED, example = "5")
    @NotNull(message = "学历不能为空")
    private Integer education;

    @Schema(description = "毕业院校", example = "浙江大学")
    private String graduateSchool;

    @Schema(description = "最近工作单位", example = "某科技公司")
    private String latestWorkPlace;

    @Schema(description = "招聘渠道编号", example = "1")
    private Long channelId;

    @Schema(description = "备注", example = "沟通意向强")
    @Size(max = 255, message = "备注长度不能超过 255 个字符")
    private String remark;

    @Schema(description = "简历地址", example = "https://example.com/resume.pdf")
    private String resumeUrl;

}
