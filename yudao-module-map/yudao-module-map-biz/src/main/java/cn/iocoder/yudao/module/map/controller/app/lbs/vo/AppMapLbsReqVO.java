package cn.iocoder.yudao.module.map.controller.app.lbs.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import lombok.Data;

@Data
public class AppMapLbsReqVO extends PageParam {

    @Schema(description = "关键字", example = "机械")
    private String keywords;

    @Schema(description = "搜索区划", example = "北京市")
    private String region;

    @Schema(description = "是否精准模式（1精准，0分词模糊）", example = "0")
    private int isFocus;
}
