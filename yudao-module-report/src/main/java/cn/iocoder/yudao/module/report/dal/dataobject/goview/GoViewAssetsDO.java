package cn.iocoder.yudao.module.report.dal.dataobject.goview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * GoView 资源管理表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_assets", autoResultMap = true)
@KeySequence("report_go_view_assets_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewAssetsDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 资源名称
     */
    private String assetsName;
    /**
     * 资源 URL
     */
    private String assetsUrl;
    /**
     * 资源类型
     */
    private String assetsType;
    /**
     * 资源模块
     */
    private String assetsModule;
    /**
     * 资源时间
     */
    private LocalDateTime assetsTime;
    /**
     * 资源大小
     */
    private String assetsSize;
    /**
     * 备注
     */
    private String remark;
}
