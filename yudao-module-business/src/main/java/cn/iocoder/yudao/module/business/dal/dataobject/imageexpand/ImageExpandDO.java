package cn.iocoder.yudao.module.business.dal.dataobject.imageexpand;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
/**
 * 图片扩展 DO
 *
 * @author 大红薯
 */
@TableName(value = "business_image_expand", autoResultMap = true)
@KeySequence("business_image_expand_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageExpandDO extends BaseDO {

    /**
     * 分类ID
     */
    @TableId
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 输入图片列表
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> inputs;
    /**
     * 提示词
     */
    private String prompt;
    /**
     * 图片大小
     */
    private String size;
    /**
     * 输出图片列表
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> outputs;
    
    /**
     * 状态
     */
    private Integer status;

    /**
     * 错误信息
     */
    private String err;

    /**
     * 完成时间
     */
    private LocalDateTime finishTime;

}