package cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 填报数据 Response VO")
@Data
public class GoViewFillDataRespVO {
    private Long id;
    private Long fillId;
    private String dataJson;
    private Long submitterId;
    private String submitterName;
    private Integer status;
    private Integer version;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
