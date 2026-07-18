package cn.iocoder.yudao.module.report.dal.dataobject.goview.project;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 项目协作者。
 */
@TableName(value = "report_go_view_project_member", autoResultMap = true)
@KeySequence("report_go_view_project_member_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewProjectMemberDO extends BaseDO {

    @TableId
    private Long id;
    private Long projectId;
    private String userId;
    /** view-查看、edit-编辑 */
    private String permission;
}
