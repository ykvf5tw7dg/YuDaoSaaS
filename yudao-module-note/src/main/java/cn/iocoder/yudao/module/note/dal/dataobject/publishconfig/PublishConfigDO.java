package cn.iocoder.yudao.module.note.dal.dataobject.publishconfig;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 发布配置 DO
 *
 * @author 大红薯
 */
@TableName("note_publish_config")
@KeySequence("note_publish_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PublishConfigDO extends BaseDO {

    /**
     * 产品ID
     */
    @TableId
    private Long id;
    /**
     * 配置名称
     */
    private String name;
    /**
     * 关联店铺id
     */
    private Long shopId;
    /**
     * 笔记场景
     */
    private String scene;
    /**
     * 发布模式(1.智能，2.手动)
     */
    private Integer publishMode;
    /**
     * 自定义提示词
     */
    private String prompt;


}