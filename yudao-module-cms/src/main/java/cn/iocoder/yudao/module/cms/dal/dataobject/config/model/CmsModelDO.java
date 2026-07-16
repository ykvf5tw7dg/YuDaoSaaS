package cn.iocoder.yudao.module.cms.dal.dataobject.config.model;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import cn.iocoder.yudao.module.cms.enums.CmsShareScopeEnum;
import cn.iocoder.yudao.module.cms.enums.config.model.CmsModelTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 内容模型 DO
 *
 * @author 芋道源码
 */
@TableName("cms_model")
@KeySequence("cms_model_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsModelDO extends TenantBaseDO {

    /**
     * 模型编号
     */
    @TableId
    private Long id;
    /**
     * 站点编号。全局共享模型为空。
     *
     * 关联 {@link CmsSiteDO#getId()}
     */
    private Long siteId;
    /**
     * 模型名称
     */
    private String name;
    /**
     * 模型类型
     *
     * 枚举 {@link CmsModelTypeEnum}
     */
    private Integer type;
    /**
     * 共享范围
     *
     * 枚举 {@link CmsShareScopeEnum}
     */
    private Integer scope;
    /**
     * 排序
     */
    private Integer sort;
    // TODO @芋艿：需要进一步优化（目前先不管）
    /**
     * 主编辑区字段配置 JSON
     *
     * 例如 {@code [{"code":"title","show":true,"required":true,"label":"文章标题"}]}。
     */
    private String mainFieldSettings;
    // TODO @芋艿：需要进一步优化（目前先不管）
    /**
     * 右侧栏字段配置 JSON
     *
     * 例如 {@code [{"code":"channel","show":true,"required":true,"label":"所属栏目"}]}。
     */
    private String sidebarFieldSettings;

}
