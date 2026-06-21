package cn.iocoder.yudao.module.shop.controller.admin.supplier.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - 供应商新增/修改 Request VO")
@Data
public class ShopSupplierSaveReqVO {

    @Schema(description = "供应商编号", example = "1024")
    private Long id;

    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三批发部")
    @NotBlank(message = "供应商名称不能为空")
    @Size(max = 100, message = "供应商名称不能超过 100 个字符")
    private String name;

    @Schema(description = "负责人姓名", example = "李四")
    @Size(max = 100, message = "负责人姓名不能超过 100 个字符")
    private String contactName;

    @Schema(description = "电话", example = "13800138000")
    @Size(max = 30, message = "电话不能超过 30 个字符")
    private String phone;

    @Schema(description = "地址", example = "批发市场 1 号")
    @Size(max = 255, message = "地址不能超过 255 个字符")
    private String address;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "状态不能为空")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

    @Schema(description = "备注", example = "主营饮料")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

}
