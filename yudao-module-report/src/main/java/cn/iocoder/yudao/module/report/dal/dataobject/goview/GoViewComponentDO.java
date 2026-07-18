package cn.iocoder.yudao.module.report.dal.dataobject.goview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 自定义组件表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_component", autoResultMap = true)
@KeySequence("report_go_view_component_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewComponentDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 组件名称
     */
    private String name;
    /**
     * 组件内容
     */
    private String content;
    /**
     * 组件图片
     */
    private String img;
    /**
     * 组件类型
     */
    private Integer type;
    /**
     * 是否公开
     */
    private Boolean isPublic;
    /**
     * 备注
     */
    private String remark;
}
