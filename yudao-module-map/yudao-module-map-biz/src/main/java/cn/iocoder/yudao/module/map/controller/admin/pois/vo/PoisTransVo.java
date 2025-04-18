package cn.iocoder.yudao.module.map.controller.admin.pois.vo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 高德POI基础信息转换 VO")
@Data
public class PoisTransVo {

        private List<PoiTransSaveVO> pois;
}
