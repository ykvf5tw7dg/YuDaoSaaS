package cn.iocoder.yudao.module.report.dal.dataobject.goview.banner;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 轮播配置表
 *
 * 用于管理大屏首页的轮播展示，支持多个大屏按配置自动切换
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_banner", autoResultMap = true)
@KeySequence("report_go_view_banner_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewBannerDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 使用场景
     */
    private String scene;
    /**
     * 轮播名称
     */
    private String name;
    /**
     * 标题
     */
    private String title;
    /**
     * 图片 URL
     */
    private String imageUrl;
    /**
     * 跳转 URL
     */
    private String linkUrl;
    /**
     * 跳转方式
     */
    private String targetType;
    /**
     * 展示模式（如 fullscreen/carousel 等）
     */
    private String displayMode;
    /**
     * 是否自动播放
     *
     * 0 - 手动
     * 1 - 自动
     */
    private Boolean autoPlay;
    /**
     * 每屏播放时长（秒）
     */
    private Integer duration;
    /**
     * 切换效果（如 fade/slide 等）
     */
    private String effect;
    /**
     * 是否显示控制器（上一页/下一页按钮）
     *
     * 0 - 隐藏
     * 1 - 显示
     */
    private Boolean showControl;
    /**
     * 大屏 ID 集合（JSON 数组，按顺序播放）
     */
    private String screens;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 开始时间
     */
    private java.time.LocalDateTime startTime;
    /**
     * 结束时间
     */
    private java.time.LocalDateTime endTime;
    /**
     * 备注
     */
    private String remark;
}
