package cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 主机点位故障日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class HitchlogRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "设备ID", example = "2047220892460367873")
    @ExcelProperty("设备ID")
    private Long deviceId;

    @Schema(description = "设备名称", example = "农民公寓青鸟")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备SN", example = "888C5F194CA7")
    @ExcelProperty("设备SN")
    private String deviceSn;

    @Schema(description = "设备型号名称", example = "北大青鸟")
    @ExcelProperty("设备型号")
    private String deviceTypeName;

    @Schema(description = "企业名称", example = "东莞泰恒-中堂槎窖农民公寓")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "场所ID", example = "2026859613132959745")
    @ExcelProperty("场所ID")
    private Long placeId;

    @Schema(description = "场所名称", example = "默认场所")
    @ExcelProperty("场所名称")
    private String placeName;

    @Schema(description = "主机编号", example = "1")
    @ExcelProperty("主机编号")
    private Integer deviceAddr;

    @Schema(description = "回路编号", example = "1")
    @ExcelProperty("回路编号")
    private Integer loopAddr;

    @Schema(description = "探点地址", example = "146")
    @ExcelProperty("探点地址")
    private Integer pointAddr;

    @Schema(description = "控制编号", example = "1")
    @ExcelProperty("控制编号")
    private Integer ctrlNo;

    @Schema(description = "二次码", example = "")
    @ExcelProperty("二次码")
    private String deviceCode;

    @Schema(description = "故障内容", example = "3号楼2单元警铃")
    @ExcelProperty("故障内容")
    private String hitchContent;

    @Schema(description = "故障状态（0未处理 1已处理 9主机复位）", example = "1")
    @ExcelProperty(value = "故障状态", converter = DictConvert.class)
    @DictFormat("fire_hitch_status")
    private Integer hitchStatus;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime handTime;

    @Schema(description = "纬度", example = "23.074011")
    @ExcelProperty("纬度")
    private String latitude;

    @Schema(description = "经度", example = "113.697447")
    @ExcelProperty("经度")
    private String longitude;

    @Schema(description = "故障地址", example = "广东省-东莞市-中堂镇万江谷涌沿河路儿童公园旁")
    @ExcelProperty("故障地址")
    private String address;

    @Schema(description = "创建时间（故障上报时间）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("故障上报时间")
    private LocalDateTime createTime;

}
