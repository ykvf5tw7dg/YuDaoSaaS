package cn.iocoder.yudao.module.report.dal.dataobject.goview.threed;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 3D大屏表
 *
 * 用于管理 3D 大屏的基本信息，包括图标、分类、密码保护等
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_3d", autoResultMap = true)
@KeySequence("report_go_view_3d_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoView3dDO extends BaseDO {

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
     * 文件夹编号
     */
    private Long folderId;
    /**
     * 3D大屏名称
     */
    private String name;
    /**
     * 图标
     */
    private String icon;
    /**
     * 模型文件 URL
     */
    private String modelUrl;
    /**
     * 模型文件大小
     */
    private Long fileSize;
    /**
     * 分类
     */
    private Integer category;
    /**
     * 访问密码
     */
    private String password;
    /**
     * 版本号
     */
    private String version;
    /**
     * 状态
     *
     * 0 - 未发布
     * 1 - 已发布
     */
    private Integer status;
    /**
     * 来源类型
     */
    private String sourceType;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 发布时间
     */
    private java.time.LocalDateTime publishedAt;
    /**
     * 备注
     */
    private String remark;
}
