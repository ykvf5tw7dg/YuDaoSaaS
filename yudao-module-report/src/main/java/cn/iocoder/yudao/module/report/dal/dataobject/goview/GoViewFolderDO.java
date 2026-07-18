package cn.iocoder.yudao.module.report.dal.dataobject.goview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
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
     * 排序
     */
    private Integer sort;
}
