package cn.iocoder.yudao.module.cms.dal.dataobject.content.dict;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import cn.iocoder.yudao.module.cms.enums.content.dict.CmsDictDataTypeEnum;
import cn.iocoder.yudao.module.cms.enums.content.dict.CmsDictScopeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

// DONE @AI：这个要不要拿到 cn.iocoder.yudao.module.cms.dal.dataobject.content.dict 里？这样整体更统一？还是拿到把对方拿到 config？不然一半一半，有点奇怪？
// 处理：字典类型和字典项属于同一业务聚合，统一放到 content.dict；管理后台菜单分组不作为后端包边界。
/**
 * CMS 字典类型 DO
 *
 * @author 芋道源码
 */
@TableName("cms_dict_type")
@KeySequence("cms_dict_type_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsDictTypeDO extends TenantBaseDO {

    // DONE @AI：缺少注释噢。
    // 处理：补齐主键、业务属性、枚举、排序和系统预置标识的字段注释。

    /**
     * 字典类型编号
     */
    @TableId
    private Long id;
    /**
     * 站点编号
     *
     * 关联 {@link CmsSiteDO#getId()}。全局共享字典类型不归属具体站点，因此为空。
     */
    private Long siteId;
    /**
     * 字典类型名称
     */
    private String name;
    /**
     * 字典类型别名
     *
     * 供 API 和 FreeMarker 模板按稳定标识查询字典项，例如 {@code article_source}。
     */
    private String alias;
    /**
     * 备注
     */
    private String remark;
    // DONE @AI：需要一个枚举哇？
    // 处理：新增 CmsDictScopeEnum，统一定义本站私有、子站点共享和全局共享三种范围。
    /**
     * 共享范围
     *
     * 枚举 {@link CmsDictScopeEnum}
     */
    private Integer scope;
    // DONE @AI：需要一个枚举哇？
    // 处理：新增 CmsDictDataTypeEnum，统一定义字符串和整数两种字典值类型。
    /**
     * 字典值的数据类型
     *
     * 枚举 {@link CmsDictDataTypeEnum}
     */
    private Integer dataType;
    /**
     * 排序值
     *
     * 数值越小越靠前。
     */
    private Integer sort;
    // DONE @AI：有没更合适的单词？
    // 处理：sys 改为 systemDefined，明确表示该记录由系统预置并受删除保护。
    /**
     * 是否由系统预置
     *
     * 系统预置的字典类型不允许删除，其稳定别名也不允许修改。
     */
    private Boolean systemDefined;

}
