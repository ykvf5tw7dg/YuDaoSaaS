package com.jyc.module.labor.controller.admin.dto.response;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

import com.jyc.module.labor.dal.dataobject.ClientCompanyDO;

@Schema(description = "管理后台 - 用工单位 Response VO")
@Data
public class ClientCompanyResponse {
    @Schema(description = "用工单位编号")
    private Long id;

    @Schema(description = "用工单位名称")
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

    @Schema(description = "员工数量")
    private Integer employeeCount;

    @Schema(description = "创建时间")
    private String createTime;
    public static List<ClientCompanyResponse> convertList(List<ClientCompanyDO> list) {
        return BeanUtils.toBean(list, ClientCompanyResponse.class);
    }
}
