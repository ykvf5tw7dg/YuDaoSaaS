package cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 推送模板表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_push_template", autoResultMap = true)
@KeySequence("report_go_view_push_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewPushTemplateDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 推送渠道编号
     */
    private Long channelId;
    /**
     * 模板名称
     */
    private String templateName;
    /**
     * 模板编码
     */
    private String templateCode;
    /**
     * 模板参数
     */
    private String templateParam;
    /**
     * 模板描述
     */
    private String templateDesc;
    /**
     * 备注
     */
    private String remark;
}
