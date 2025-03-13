package cn.iocoder.yudao.module.haoka.controller.admin.address.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Schema(description = "管理后台 - 省 Response VO")
@Data

public class AddressVo {

    @Getter
    @AllArgsConstructor
    public enum Level {
        National(0),
        Province(1),
        City(2),
        Area(3),
        Street(4),
        Village(5);
        private final Integer level;
    }

    @Schema(description = "编码")
    private String code;

    @Schema(description = "名字")
    private String name;

    @Schema(description = "级别:省，市，县区，镇街道乡，乡村")
    private Level level;

    @Schema(description = "子地区")
    private List<AddressVo> addressList;

    private String streetCode;

    private String provinceCode;

    private String cityCode;

    private String areaCode;
}
