package cn.iocoder.yudao.module.map.controller.admin.pois.vo;

import cn.iocoder.yudao.module.map.serializer.PoisIdSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;

@Schema(description = "管理后台 - 高德POI基础信息新增/修改 Request VO")
@Data
public class PoisSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "6687")
    private Long id;

    @Schema(description = "搜索记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1273")
    @NotNull(message = "搜索记录ID不能为空")
    private Long keySearchId;

    @Schema(description = "POI名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "POI名称不能为空")
    private String name;

    @Schema(description = "经纬度", requiredMode = Schema.RequiredMode.REQUIRED, example = "116.413232,39.899947")
    @NotEmpty(message = "经纬度不能为空")
    private String location;

    @Schema(description = "所属类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "汽车服务;汽车养护/装饰;汽车养护|汽车服务;洗车场;洗车场|汽车维修;汽车维修;汽车维修")
    @NotEmpty(message = "所属类型不能为空")
    private String type;

    @Schema(description = "分类编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "010400|010500|030000")
    @NotEmpty(message = "分类编码不能为空")
    private String typecode;

    @Schema(description = "省份", requiredMode = Schema.RequiredMode.REQUIRED, example = "北京市")
    @NotEmpty(message = "省份不能为空")
    private String pname;

    @Schema(description = "城市", requiredMode = Schema.RequiredMode.REQUIRED, example = "北京市")
    @NotEmpty(message = "城市不能为空")
    private String cityName;

    @Schema(description = "区县", requiredMode = Schema.RequiredMode.REQUIRED, example = "东城区")
    @NotEmpty(message = "区县不能为空")
    private String adname;

    @Schema(description = "详细地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "宝鼎中心C座B2层(崇文门地铁站D西南口步行480米)")
    @NotEmpty(message = "详细地址不能为空")
    private String address;

    @Schema(description = "省份编码", example = "110000")
    private String pcode;

    @Schema(description = "区域编码", example = "110101")
    private String adcode;

    @Schema(description = "城市编码", example = "010")
    private String citycode;

    @Schema(description = "poi唯一标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "B0GUKCE3AI")
    @NotEmpty(message = "poi唯一标识不能为空")
    private String poiId;

    @Schema(description = "高德POI室内信息")
    private PoisIndoorDO poisIndoor;

    @Schema(description = "高德POI商业信息")
    private PoisBusinessDO poisBusiness;

    @Schema(description = "高德POI导航信息")
    private PoisNaviDO poisNavi;

    @Schema(description = "高德POI图片信息")
    private PoisPhotosDO poisPhotos;

}