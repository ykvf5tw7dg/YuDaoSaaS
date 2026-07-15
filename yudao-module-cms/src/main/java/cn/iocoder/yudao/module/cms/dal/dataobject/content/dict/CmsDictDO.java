package cn.iocoder.yudao.module.cms.dal.dataobject.content.dict;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 字典项 DO
 *
 * @author 芋道源码
 */
@TableName("cms_dict")
@KeySequence("cms_dict_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsDictDO extends TenantBaseDO {

    /**
     * 字典项编号
     */
    @TableId
    private Long id;
    /**
     * 字典类型编号
     *
     * 关联 {@link CmsDictTypeDO#getId()}
     */
    private Long typeId;
    /**
     * 上级字典项编号
     *
     * 关联 {@link CmsDictDO#getId()}。顶级字典项为空；父子项必须属于同一字典类型。
     */
    private Long parentId;
    /**
     * 字典项名称
     */
    private String name;
    /**
     * 字典项值
     *
     * 实际格式由所属字典类型的 {@link CmsDictTypeDO#getDataType()} 决定。
     */
    private String value;
    /**
     * 备注
     */
    private String remark;
    /**
     * 排序值
     *
     * 数值越小越靠前。
     */
    private Integer sort;
    /**
     * 是否由系统预置
     *
     * 系统预置的字典项不允许删除，其稳定值也不允许修改。
     */
    private Boolean systemDefined;
    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;

}
