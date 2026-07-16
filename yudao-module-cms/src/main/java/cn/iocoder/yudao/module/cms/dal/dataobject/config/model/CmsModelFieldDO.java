package cn.iocoder.yudao.module.cms.dal.dataobject.config.model;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.dict.CmsDictTypeDO;
import cn.iocoder.yudao.module.cms.enums.config.model.CmsModelFieldDataTypeEnum;
import cn.iocoder.yudao.module.cms.enums.config.model.CmsModelFieldTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 内容模型字段 DO
 *
 * 定义模型的自定义字段，是动态录入、后端校验、内容存储、检索和列表展示的唯一数据源。
 *
 * @author 芋道源码
 */
@TableName("cms_model_field")
@KeySequence("cms_model_field_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsModelFieldDO extends TenantBaseDO {

    /**
     * 字段编号
     */
    @TableId
    private Long id;
    /**
     * 模型编号
     *
     * 关联 {@link CmsModelDO#getId()}
     */
    private Long modelId;
    /**
     * 字段编码
     *
     * 作为模型字段值 Map 的键，同一模型内唯一。字段投入使用后不应随意修改，避免已有内容无法读取。
     */
    private String code;
    /**
     * 字段名称
     *
     * 用于管理后台表单标签和列表表头，可独立于 {@link #code} 修改。
     */
    private String name;
    /**
     * 字段类型
     *
     * 枚举 {@link CmsModelFieldTypeEnum}，描述文本、数字、选择、上传和编辑器等 CMS 字段语义。
     */
    private String type;
    /**
     * 数据类型
     *
     * 枚举 {@link CmsModelFieldDataTypeEnum}，用于后端转换、校验和序列化字段值。
     */
    private String dataType;
    /**
     * 是否必填
     *
     * 管理后台据此生成表单校验规则，后端保存内容时仍需执行相同的必填校验。
     */
    private Boolean required;
    /**
     * 默认值
     *
     * 使用 JSON 表示，以支持字符串、数字、布尔值和数组。例如 {@code "advanced"}、
     * {@code 12}、{@code true}、{@code ["java","vue"]}；选择类字段保存字典值而非显示名称，
     * 为空表示没有默认值。
     */
    private String defaultValue;
    /**
     * 搜索索引字段
     *
     * 将字段值写入搜索文档的指定扩展槽位。例如 {@code k1} 表示第一个关键字槽位，
     * {@code i1} 表示第一个整数槽位；为空表示该字段不单独建立搜索索引。
     */
    private String searchField;
    /**
     * 是否作为内容字段存储
     *
     * {@code true} 表示字段值存入模型内容字段值，{@code false} 表示存入模型普通字段值。
     */
    private Boolean contentEnabled;
    /**
     * 是否在列表中可见
     *
     * 用于决定文章等内容列表是否追加展示该自定义字段，不影响门户模板主动读取字段值。
     */
    private Boolean listVisible;
    /**
     * 小数位数
     *
     * 仅数字类型使用，用于数值转换和输入精度控制。
     */
    private Integer decimalPlaces;
    /**
     * 字典类型编号
     *
     * 关联 {@link CmsDictTypeDO#getId()}，为单选、多选和下拉字段提供候选项；其他字段为空。
     */
    private Long dictTypeId;
    /**
     * 排序
     *
     * 数值越小越靠前，用于字段设计表格、动态录入表单和内容列表。
     */
    private Integer sort;
    /**
     * 扩展设置
     *
     * 保存不适合独立建列的类型特有参数。例如：
     * {@code {"placeholder":"请选择难度","clearable":true,"min":0,"max":100,"rows":4}}。
     * 公共业务属性使用独立字段，不在此处重复保存；管理端根据 {@link #type} 解释其中的设置。
     */
    private String settings;

}
