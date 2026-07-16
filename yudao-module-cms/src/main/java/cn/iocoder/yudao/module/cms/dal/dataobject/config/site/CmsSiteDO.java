package cn.iocoder.yudao.module.cms.dal.dataobject.config.site;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.model.CmsModelDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * CMS 站点 DO
 *
 * @author 芋道源码
 */
@TableName("cms_site")
@KeySequence("cms_site_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsSiteDO extends TenantBaseDO {

    public static final Long PARENT_ID_ROOT = 0L;

    // ========== 标识与树结构 ==========

    /**
     * 站点编号
     */
    @TableId
    private Long id;
    /**
     * 父站点编号
     *
     * 关联 {@link CmsSiteDO#getId()}，根站点使用 {@link #PARENT_ID_ROOT}
     */
    private Long parentId;
    /**
     * 排序
     */
    private Integer sort;

    // ========== 归属与模型 ==========

    /**
     * 归属部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long deptId;
    /**
     * 站点设置模型编号
     *
     * 关联 {@link CmsModelDO#getId()}，用于定义站点自定义字段的结构
     */
    private Long modelId;

    // ========== 基本信息与访问地址 ==========

    /**
     * 站点名称
     */
    private String name;
    /**
     * 站点描述
     */
    private String description;
    /**
     * 协议，例如 https://
     */
    private String protocol;
    /**
     * 域名
     */
    private String domain;
    /**
     * 站点访问子目录
     *
     * 与 {@link #domain} 共同定位站点；空字符串表示域名根目录。
     * 例如 {@code /docs} 表示站点挂载在域名的 docs 路径下。
     */
    private String subDirectory;
    /**
     * 每页条数
     */
    private Integer pageSize;

    // ========== 主题与 SEO ==========

    /**
     * PC 主题
     */
    private String theme;
    /**
     * 移动端主题
     */
    private String mobileTheme;
    /**
     * Logo 地址
     */
    private String logoUrl;
    /**
     * SEO 标题
     */
    private String seoTitle;
    /**
     * SEO 关键字
     */
    private String seoKeywords;
    /**
     * SEO 描述
     */
    private String seoDescription;

    // ========== 静态化 ==========

    /**
     * PC 静态文件路径
     */
    private String staticFilePath;
    /**
     * 移动端静态文件路径
     */
    private String mobileStaticFilePath;

    // ========== 状态与访问统计 ==========

    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 总访问量
     */
    private Long viewCount;
    /**
     * 站点自身访问量
     */
    private Long selfViewCount;
    /**
     * 今日访问量
     */
    private Long todayViewCount;
    /**
     * 昨日访问量
     */
    private Long yesterdayViewCount;
    /**
     * 单日最高访问量
     */
    private Long maxViewCount;
    /**
     * 单日最高访问量日期
     */
    private LocalDateTime maxViewTime;

}
