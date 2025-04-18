package cn.iocoder.yudao.module.map.controller.admin.pois.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 高德POI基础信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PoisRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "6687")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "搜索记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1273")
    @ExcelProperty("搜索记录ID")
    private Long keySearchId;

    @Schema(description = "POI名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("POI名称")
    private String name;

    @Schema(description = "经纬度", requiredMode = Schema.RequiredMode.REQUIRED, example = "116.413232,39.899947")
    @ExcelProperty("经纬度")
    private String location;

    @Schema(description = "所属类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "汽车服务;汽车养护/装饰;汽车养护|汽车服务;洗车场;洗车场|汽车维修;汽车维修;汽车维修")
    @ExcelProperty("所属类型")
    private String type;

    @Schema(description = "分类编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "010400|010500|030000")
    @ExcelProperty("分类编码")
    private String typecode;

    @Schema(description = "省份", requiredMode = Schema.RequiredMode.REQUIRED, example = "北京市")
    @ExcelProperty("省份")
    private String pname;

    @Schema(description = "城市", requiredMode = Schema.RequiredMode.REQUIRED, example = "北京市")
    @ExcelProperty("城市")
    private String cityName;

    @Schema(description = "区县", requiredMode = Schema.RequiredMode.REQUIRED, example = "东城区")
    @ExcelProperty("区县")
    private String adname;

    @Schema(description = "详细地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "宝鼎中心C座B2层(崇文门地铁站D西南口步行480米)")
    @ExcelProperty("详细地址")
    private String address;

    @Schema(description = "省份编码", example = "110000")
    @ExcelProperty("省份编码")
    private String pcode;

    @Schema(description = "区域编码", example = "110101")
    @ExcelProperty("区域编码")
    private String adcode;

    @Schema(description = "城市编码", example = "010")
    @ExcelProperty("城市编码")
    private String citycode;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "poi唯一标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "B0GUKCE3AI")
    @ExcelProperty("poi唯一标识")
    private String poiId;

}