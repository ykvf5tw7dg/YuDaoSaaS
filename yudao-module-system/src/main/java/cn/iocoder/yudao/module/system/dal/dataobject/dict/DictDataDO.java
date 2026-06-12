package cn.iocoder.yudao.module.system.dal.dataobject.dict;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 字典数据表
 *
 * @author ruoyi
 */
@TableName("sys_dictionary")
@Data
@TenantIgnore
public class DictDataDO {

    /**
     * 字典数据编号
     */
    @TableId("dict_id")
    private Long id;
    /**
     * 字典排序
     */
    private Integer sort;
    /**
     * 字典标签
     */
    @TableField("dict_name")
    private String label;
    /**
     * 字典值
     */
    @TableField("dict_code")
    private String value;
    /**
     * 字典类型
     *
     * 冗余 {@link DictDataDO#getDictType()}
     */
    @TableField("dict_type")
    private String dictType;
    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 父级字典编号
     */
    @TableField("parent_id")
    private Long parentId;
    /**
     * 字典层级
     */
    private Integer level;
    /**
     * 颜色类型
     *
     * 对应到 element-ui 为 default、primary、success、info、warning、danger
     */
    @TableField(exist = false)
    private String colorType;
    /**
     * css 样式
     */
    @TableField(exist = false, updateStrategy = FieldStrategy.ALWAYS)
    private String cssClass;
    /**
     * 备注
     */
    private String remark;

    /**
     * 扩展 JSON，用于保存芋道字典数据额外字段，例如 colorType、cssClass
     */
    @TableField("ext_json")
    private String extJson;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @TableLogic(value = "0", delval = "1")
    @TableField("is_deleted")
    private Boolean deleted;

}
