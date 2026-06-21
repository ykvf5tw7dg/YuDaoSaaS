package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 备份清理记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopBackupDeleteRecordPageReqVO extends PageParam {

    @Schema(description = "清理来源：10 用户主动删除，20 系统自动清理", example = "10")
    private Integer source;

}
