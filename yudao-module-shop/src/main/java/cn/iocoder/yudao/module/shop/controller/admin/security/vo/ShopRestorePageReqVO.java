package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 恢复分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopRestorePageReqVO extends PageParam {

    @Schema(description = "备份记录编号", example = "1")
    private Long backupRecordId;

    @Schema(description = "恢复状态：10 处理中，20 成功，30 失败", example = "20")
    private Integer status;

}
