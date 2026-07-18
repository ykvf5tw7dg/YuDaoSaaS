package cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 工作空间表
 *
 * @author 芋道源码
 */
@TableName(value = "report_go_view_workspace", autoResultMap = true)
@KeySequence("report_go_view_workspace_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewWorkspaceDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 空间名称
     */
    private String name;
    /**
     * 空间描述
     */
    private String description;
    /**
     * 空间头像
     */
    private String avatarUrl;
    /**
     * 空间主题色
     */
    private String color;
    /**
     * 类型：1-个人空间 2-共享空间
     *
     * 枚举 {@link cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceTypeEnum}
     */
    private Integer type;
    /**
     * 拥有者
     */
    private String owner;
    /**
     * 排序
     */
    private Integer sort;
}
