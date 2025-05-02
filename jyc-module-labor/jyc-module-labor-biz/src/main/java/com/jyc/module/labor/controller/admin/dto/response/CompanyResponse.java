package com.jyc.module.labor.controller.admin.dto.response;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

import com.jyc.module.labor.dal.dataobject.CompanyDO;

@Schema(description = "管理后台 - 单位 Response VO")
@Data
public class CompanyResponse {
    @Schema(description = "单位编号")
    private Long id;

    @Schema(description = "单位名称")
    private String name;

    @Schema(description = "负责人")
    private String leader;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "邮箱地址")
    private String email;

    @Schema(description = "单位地址")
    private String address;

    @Schema(description = "备注信息")
    private String remark;

    public static List<CompanyResponse> convertList(List<CompanyDO> list) {
        return BeanUtils.toBean(list, CompanyResponse.class);
    }
}
