//package cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo;
//
//import io.swagger.v3.oas.annotations.media.Schema;
//import jakarta.validation.constraints.NotEmpty;
//import jakarta.validation.constraints.NotNull;
//import lombok.Data;
//
//
//@Schema(description = "管理后台 - 场所创建/修改 Request VO")
//@Data
//public class CompanyPlaceSaveReqVO {
//
//    @Schema(description = "场所编号（修改时传）", example = "1")
//    private Long id;
//
//    @Schema(description = "所属企业编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "所属企业不能为空")
//    private Long companyId;
//
//    @Schema(description = "场所名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "总部大楼")
//    @NotEmpty(message = "场所名称不能为空")
//    private String name;
//
//    @Schema(description = "场所详细地址", example = "东莞市南城街道某某路1号")
//    private String address;
//
//    @Schema(description = "纬度", example = "23.020964")
//    private String latitude;
//
//    @Schema(description = "经度", example = "113.751765")
//    private String longitude;
//
//    @Schema(description = "备注", example = "备注信息")
//    private String remark;
//
//    @Schema(description = "状态：0=停用 1=正常", example = "1")
//    private Integer status;
//
//    @Schema(description = "行政区划编码", example = "441900")
//    private String addrCode;
//
//    @Schema(description = "区域名称", example = "广东省-东莞市")
//    private String areaName;
//
//    @Schema(description = "场所负责人", example = "张三")
//    private String userName;
//
//}
