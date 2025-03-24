package cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 图片信息 DO
 *
 * @author AN
 */
@TableName("map_pois_photos")
@KeySequence("map_pois_photos_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoisPhotosDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 搜索记录ID
     */
    private Long keySearchId;
    /**
     * 图片介绍
     */
    private String title;
    /**
     * 图片链接
     */
    private String url;

}