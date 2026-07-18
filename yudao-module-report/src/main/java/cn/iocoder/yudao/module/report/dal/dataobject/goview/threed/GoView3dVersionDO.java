package cn.iocoder.yudao.module.report.dal.dataobject.goview.threed;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 3D版本表
 *
 * 用于存储 3D 大屏的版本历史数据，支持版本追踪和回滚
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_3d_version", autoResultMap = true)
@KeySequence("report_go_view_3d_version_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoView3dVersionDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 3D大屏编号
     */
    private Long visual3dId;
    /**
     * 版本数据（JSON 格式）
     */
    private String data;
    /**
     * 版本号
     */
    private String versionNo;
    /**
     * 备注
     */
    private String remark;
}
