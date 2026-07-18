package cn.iocoder.yudao.module.report.dal.dataobject.goview.fun;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 函数库表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_fun", autoResultMap = true)
@KeySequence("report_go_view_fun_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFunDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /** 工作空间编号 */
    private Long workspaceId;
    /**
     * 函数名称
     */
    private String name;
    /**
     * 函数类型
     */
    private String funType;
    /**
     * 函数内容
     */
    private String content;
    /**
     * 参数
     */
    private String params;
    /**
     * 返回类型
     */
    private String returnType;
    /**
     * 备注
     */
    private String remark;
}
