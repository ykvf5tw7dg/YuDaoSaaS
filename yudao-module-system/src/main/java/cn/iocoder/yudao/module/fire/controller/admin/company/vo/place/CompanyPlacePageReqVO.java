package cn.iocoder.yudao.module.fire.controller.admin.company.vo.place;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 场所分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyPlacePageReqVO extends PageParam {

    @Schema(description = "所属企业编号", example = "1")
    private Long companyId;

    @Schema(description = "场所名称", example = "总部")
    private String name;

    @Schema(description = "场所编码", example = "OP000100001")
    private String tenantCode;

    @Schema(description = "运营商tenantCode前缀，用于运营商身份过滤", example = "OP")
    private String tenantCodePrefix;

    @Schema(description = "区域名称", example = "广东省-东莞市")
    private String areaName;

    @Schema(description = "状态：0=停用 1=正常", example = "1")
    private Integer status;

}

