package cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 高德关键字搜索记录 DO
 *
 * @author AN
 */
@TableName("map_keyword_search")
@KeySequence("map_keyword_search_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KeywordSearchDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 描述
     */
    private String description;
    /**
     * 状态（1成功，0失败）
     */
    private String status;
    /**
     * 状态描述
     */
    private String info;
    /**
     * 错误码
     */
    private String infocode;
    /**
     * 返回POI数量
     */
    private Integer count;
    /**
     * 搜索关键字
     */
    private String keywords;
    /**
     * 地点类型
     */
    private String types;
    /**
     * 搜索区域
     */
    private String region;
    /**
     * 城市限制（0否，1是）
     */
    private Boolean cityLimit;
    /**
     * 每页大小
     */
    private Integer pageSize;
    /**
     * 页码
     */
    private Integer pageNum;

}