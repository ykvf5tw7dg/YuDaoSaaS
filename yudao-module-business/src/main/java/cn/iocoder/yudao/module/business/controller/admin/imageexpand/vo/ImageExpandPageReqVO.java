package cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.time.LocalDateTime;


@Schema(description = "管理后台 - 图片扩展分页 Request VO")
@Data
public class ImageExpandPageReqVO extends PageParam {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "输入图片列表")
    private List<String> inputs;

    @Schema(description = "提示词")
    private String prompt;

    @Schema(description = "图片大小")
    private String size;

    @Schema(description = "输出图片列表")
    private List<String> outputs;

    @Schema(description = "创建时间")
    private LocalDateTime[] createTime;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "错误信息")
    private String err;

    @Schema(description = "完成时间")
    private LocalDateTime[] finishTime;

}