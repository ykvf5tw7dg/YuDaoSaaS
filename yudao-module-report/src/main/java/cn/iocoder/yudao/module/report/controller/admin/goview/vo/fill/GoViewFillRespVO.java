package cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 数据填报 Response VO")
@Data
public class GoViewFillRespVO {
    private Long id;
    private Long workspaceId;
    private Long categoryId;
    private String name;
    private String options;
    private Integer status;
    private Integer sort;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
