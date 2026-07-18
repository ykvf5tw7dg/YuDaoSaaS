package cn.iocoder.yudao.module.report.dal.dataobject.goview.fill;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/** GoView 数据填报明细表。 */
@TableName(value = "report_go_view_fill_data", autoResultMap = true)
@KeySequence("report_go_view_fill_data_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFillDataDO extends BaseDO {

    @TableId
    private Long id;
    private Long fillId;
    /** 动态表单提交内容 JSON。 */
    private String dataJson;
    private Long submitterId;
    private String submitterName;
    /** 0-草稿，1-已提交。 */
    private Integer status;
    private Integer version;
    private String remark;
}
