package cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisPhotosDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisDO;

@Schema(description = "管理后台 - 高德关键字搜索记录新增/修改 Request VO")
@Data
public class KeywordSearchSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "21756")
    private Long id;

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "状态（1成功，0失败）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "状态（1成功，0失败）不能为空")
    private String status;

    @Schema(description = "状态描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "状态描述不能为空")
    private String info;

    @Schema(description = "错误码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "错误码不能为空")
    private String infocode;

    @Schema(description = "返回POI数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "6432")
    @NotNull(message = "返回POI数量不能为空")
    private Integer count;

    @Schema(description = "搜索关键字", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "搜索关键字不能为空")
    private String keywords;

    @Schema(description = "地点类型")
    private String types;

    @Schema(description = "搜索区域")
    private String region;

    @Schema(description = "城市限制（0否，1是）")
    private Boolean cityLimit;

    @Schema(description = "每页大小")
    private Integer pageSize;

    @Schema(description = "页码")
    private Integer pageNum;

    @Schema(description = "商业信息")
    private PoisBusinessDO poisBusiness;

    @Schema(description = "室内信息")
    private PoisIndoorDO poisIndoor;

    @Schema(description = "导航信息")
    private PoisNaviDO poisNavi;

    @Schema(description = "图片信息")
    private PoisPhotosDO poisPhotos;

    @Schema(description = "基础信息")
    private PoisDO pois;

}