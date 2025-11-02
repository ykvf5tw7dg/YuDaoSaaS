package cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 图片扩展 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ImageExpandRespVO {

    @Schema(description = "分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28771")
    @ExcelProperty("分类ID")
    private Long id;

    @Schema(description = "名称")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "输入图片列表")
    @ExcelProperty("输入图片列表")
    private List<String> inputs;

    @Schema(description = "提示词")
    @ExcelProperty("提示词")
    private String prompt;

    @Schema(description = "图片大小")
    @ExcelProperty("图片大小")
    private String size;

    @Schema(description = "输出图片列表")
    @ExcelProperty("输出图片列表")
    private List<String> outputs;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;   

    @Schema(description = "状态")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "错误信息")
    @ExcelProperty("错误信息")
    private String err;

    @Schema(description = "完成时间")
    @ExcelProperty("完成时间")
    private LocalDateTime finishTime;

}