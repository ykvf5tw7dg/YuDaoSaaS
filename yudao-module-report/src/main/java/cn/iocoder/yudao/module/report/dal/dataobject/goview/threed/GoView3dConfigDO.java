package cn.iocoder.yudao.module.report.dal.dataobject.goview.threed;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 3D配置表
 *
 * 用于存储 3D 大屏的场景配置信息，以 JSON 格式保存
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_3d_config", autoResultMap = true)
@KeySequence("report_go_view_3d_config_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoView3dConfigDO extends BaseDO {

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
     * 配置选项（JSON 格式）
     */
    private String options;
    /**
     * 备注
     */
    private String remark;
}
