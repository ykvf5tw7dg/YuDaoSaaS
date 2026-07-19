//package cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo;
//
//import io.swagger.v3.oas.annotations.media.Schema;
//import lombok.Data;
//
//import java.time.LocalDateTime;
//
//@Schema(description = "管理后台 - 场所 Response VO")
//@Data
//public class CompanyPlaceRespVO {
//
//    @Schema(description = "场所编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    private Long id;
//
//    @Schema(description = "所属企业编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    private Long companyId;
//
//    @Schema(description = "企业名称", example = "某某科技公司")
//    private String companyName;
//
//    @Schema(description = "场所名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "总部大楼")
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
//    @Schema(description = "租户编码", example = "OP000100001")
//    private String tenantCode;
//
//    @Schema(description = "场所负责人", example = "张三")
//    private String userName;
//
//    @Schema(description = "创建时间")
//    private LocalDateTime createTime;
//
//}
