package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 海报模板 DO
 * 对应数据库表 recruit_poster_template
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_poster_template")
public class PosterTemplateDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 模板唯一标识
     */
    private String templateId;

    /**
     * 模板名称
     */
    private String name;

    /**
     * 画布宽度（像素）
     */
    private Integer width;

    /**
     * 画布高度（像素）
     */
    private Integer height;

    /**
     * 背景类型：color-纯色，image-图片
     */
    private String backgroundType;

    /**
     * 背景值：颜色值（如#FFFFFF）或图片路径
     */
    private String backgroundValue;

    /**
     * 元素配置JSON（包含文本、图片、二维码等元素的位置和样式）
     */
    private String elementsJson;

    /**
     * 状态：1-启用，0-禁用
     */
    private Boolean status;

    /**
     * 创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private String creator;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField(fill = FieldFill.UPDATE)
    private String updater;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /**
     * 删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Boolean deleted;

    /**
     * 租户ID
     */
    private Long tenantId;
}