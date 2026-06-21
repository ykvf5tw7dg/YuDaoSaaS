package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 备份分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopBackupPageReqVO extends PageParam {

    @Schema(description = "备份文件名称，模糊匹配", example = "shop-backup")
    private String fileName;

    @Schema(description = "备份状态：10 处理中，20 成功，30 失败", example = "20")
    private Integer status;

    @Schema(description = "备份月份，格式 yyyy-MM", example = "2026-06")
    private String month;

}
