package cn.iocoder.yudao.module.fire.controller.admin.devicemodel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

@Schema(description = "管理后台 - 设备型号树形节点 Response VO")
@Data
public class DeviceModelTreeRespVO {

    @Schema(description = "编码", example = "01")
    private String code;

    @Schema(description = "父级编码", example = "0")
    private String parentCode;

    @Schema(description = "名称", example = "智能预警")
    private String name;

    @Schema(description = "是否末级节点")
    private Boolean finalLevel;

    @Schema(description = "排序号")
    private Integer orderNum;

    @Schema(description = "子节点列表")
    private List<DeviceModelTreeRespVO> children;

}
