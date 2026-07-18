package cn.iocoder.yudao.module.report.dal.dataobject.goview.folder;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 文件夹表
 *
 * @author 芋道源码
 */
@TableName(value = "report_go_view_folder", autoResultMap = true)
@KeySequence("report_go_view_folder_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFolderDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 工作空间编号
     */
    private Long workspaceId;
    /**
     * 父文件夹编号（0 表示根目录）
     */
    private Long parentId;
    /**
     * 文件夹名称
     */
    private String name;
    /**
     * 文件夹封面/图标
     */
    private String iconUrl;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 文件夹内直属项目与直属子文件夹数量（查询字段）
     */
    @TableField(exist = false)
    private Long itemCount;
}
