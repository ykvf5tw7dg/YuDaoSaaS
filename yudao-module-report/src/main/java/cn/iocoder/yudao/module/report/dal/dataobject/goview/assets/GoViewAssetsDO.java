package cn.iocoder.yudao.module.report.dal.dataobject.goview.assets;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * GoView 资源管理表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_assets", autoResultMap = true)
@KeySequence("report_go_view_assets_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewAssetsDO extends BaseDO {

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
     * 资源名称
     */
    private String assetsName;
    /**
     * 资源 URL
     */
    private String assetsUrl;
    /**
     * 资源类型
     */
    private String assetsType;
    /**
     * 资源模块
     */
    private String assetsModule;
    /**
     * 资源二级分类
     */
    private String assetsCategory;
    /**
     * 缩略图 URL
     */
    private String thumbnailUrl;
    /**
     * 原始资源 URL，迁移到对象存储后仍保留溯源地址
     */
    private String sourceUrl;
    /**
     * 来源侧稳定标识，用于幂等导入
     */
    private String sourceKey;
    /**
     * 对象存储键（预留给 S3）
     */
    private String storageKey;
    /**
     * 来源提供方
     */
    private String sourceProvider;
    /**
     * 模块/组合资源的原始组件配置
     */
    private String componentConfig;
    /**
     * 资源时间
     */
    private LocalDateTime assetsTime;
    /**
     * 资源大小
     */
    private String assetsSize;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
