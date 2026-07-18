package cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 项目协作者 Response VO")
@Data
public class GoViewProjectMemberRespVO {

    private Long id;
    private Long projectId;
    private String userId;
    /** owner-所有者、view-查看、edit-编辑 */
    private String permission;
    private Boolean owner;
    private LocalDateTime createTime;
}
