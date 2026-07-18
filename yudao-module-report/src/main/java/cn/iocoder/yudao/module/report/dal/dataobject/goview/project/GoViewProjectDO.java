package cn.iocoder.yudao.module.report.dal.dataobject.goview.project;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * GoView 项目表
 *
 * 每个大屏图标，对应一个项目
 *
 * @author 芋道源码
 */
@TableName(value = "report_go_view_project", autoResultMap = true)
@KeySequence("report_go_view_project_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewProjectDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 项目名称
     */
    private String name;
    /**
     * 预览图片 URL
     */
    private String picUrl;
    /**
     * 报表内容
     *
     * JSON 配置，使用字符串存储
     */
    private String content;
    /**
     * 发布状态
     *
     * 0 - 已发布
     * 1 - 未发布
     *
     * 枚举 {@link cn.iocoder.yudao.framework.common.enums.CommonStatusEnum}
     */
    private Integer status;
    /**
     * 项目备注
     */
    private String remark;
    /**
     * 公开预览短码
     */
    private String code;
    /**
     * 工作空间编号
     */
    private Long workspaceId;
    /**
     * 文件夹编号（0 表示根目录）
     */
    private Long folderId;
    /**
     * 画布宽度
     */
    private Integer width;
    /**
     * 画布高度
     */
    private Integer height;
    /**
     * 预览密码（加密存储）
     */
    private String previewPassword;
    /**
     * 发布时间
     */
    private LocalDateTime publishedAt;
    /**
     * 来源类型：created-创建 imported-导入 copied-复制 figma-Figma导入
     *
     * 枚举 {@link cn.iocoder.yudao.module.report.enums.goview.GoViewProjectSourceTypeEnum}
     */
    private String sourceType;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 分类 ID
     */
    private Long categoryId;
    /**
     * 发布密码（老字段）
     */
    private String password;
    /**
     * 大屏背景图 URL
     */
    private String backgroundUrl;
    /**
     * 查看次数
     */
    private Integer viewCount;
    /**
     * 编辑次数
     */
    private Integer editCount;
}
