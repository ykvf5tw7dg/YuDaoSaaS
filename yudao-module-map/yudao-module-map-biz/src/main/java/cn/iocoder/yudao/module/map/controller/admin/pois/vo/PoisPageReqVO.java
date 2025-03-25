package cn.iocoder.yudao.module.map.controller.admin.pois.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 高德POI基础信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PoisPageReqVO extends PageParam {

    @Schema(description = "搜索记录ID", example = "1273")
    private Long keySearchId;

    @Schema(description = "POI名称", example = "王五")
    private String name;

    @Schema(description = "经纬度", example = "116.413232,39.899947")
    private String location;

    @Schema(description = "所属类型", example = "汽车服务;汽车养护/装饰;汽车养护|汽车服务;洗车场;洗车场|汽车维修;汽车维修;汽车维修")
    private String type;

    @Schema(description = "分类编码", example = "010400|010500|030000")
    private String typecode;

    @Schema(description = "省份", example = "北京市")
    private String pname;

    @Schema(description = "城市", example = "北京市")
    private String cityName;

    @Schema(description = "区县", example = "东城区")
    private String adname;

    @Schema(description = "详细地址", example = "宝鼎中心C座B2层(崇文门地铁站D西南口步行480米)")
    private String address;

    @Schema(description = "省份编码", example = "110000")
    private String pcode;

    @Schema(description = "区域编码", example = "110101")
    private String adcode;

    @Schema(description = "城市编码", example = "010")
    private String citycode;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "poi唯一标识", example = "B0GUKCE3AI")
    private String poiId;

}