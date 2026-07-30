package cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Deprecated
@Schema(description = "管理后台 - 主机点位故障日志新增/修改 Request VO")
@Data
public class HitchlogSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "设备ID", example = "2047220892460367873")
    private Long deviceId;

    @Schema(description = "设备名称", example = "农民公寓青鸟")
    private String deviceName;

    @Schema(description = "设备SN", example = "888C5F194CA7")
    private String deviceSn;

    @Schema(description = "设备型号名称", example = "北大青鸟")
    private String deviceTypeName;

    @Schema(description = "企业名称", example = "东莞泰恒-中堂槎窖农民公寓")
    private String companyName;

    @Schema(description = "场所ID", example = "2026859613132959745")
    private Long placeId;

    @Schema(description = "场所名称", example = "默认场所")
    private String placeName;

    @Schema(description = "主机编号", example = "1")
    private Integer deviceAddr;

    @Schema(description = "回路编号", example = "1")
    private Integer loopAddr;

    @Schema(description = "探点地址", example = "146")
    private Integer pointAddr;

    @Schema(description = "控制编号", example = "1")
    private Integer ctrlNo;

    @Schema(description = "二次码", example = "")
    private String deviceCode;

    @Schema(description = "故障内容", example = "3号楼2单元警铃")
    private String hitchContent;

    @Schema(description = "故障状态（0未处理 1已处理 9主机复位）", example = "1")
    private Integer hitchStatus;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "处理时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime handTime;

    @Schema(description = "纬度", example = "23.074011")
    private String latitude;

    @Schema(description = "经度", example = "113.697447")
    private String longitude;

    @Schema(description = "故障地址", example = "广东省-东莞市-中堂镇万江谷涌沿河路儿童公园旁")
    private String address;

}
