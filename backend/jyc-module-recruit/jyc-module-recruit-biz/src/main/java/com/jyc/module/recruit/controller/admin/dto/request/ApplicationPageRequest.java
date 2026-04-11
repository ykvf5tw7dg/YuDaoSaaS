package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "招聘申请分页查询请求")
public class ApplicationPageRequest extends PageParam {

    @Schema(description = "公司名称", example = "科技有限公司")
    private String companyName;

    @Schema(description = "申请岗位", example = "Java开发工程师")
    private String positionName;

    @Schema(description = "求职者姓名", example = "张三")
    private String applicantName;

    @Schema(description = "申请状态：PENDING-待处理，REVIEWING-审核中，ACCEPTED-已通过，REJECTED-已拒绝，INTERVIEW-面试中，CANCELLED-已取消", example = "PENDING")
    private String status;

    @Schema(description = "申请日期开始", example = "2024-01-01 00:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTimeStart;

    @Schema(description = "申请日期结束", example = "2024-12-31 23:59:59")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTimeEnd;
}